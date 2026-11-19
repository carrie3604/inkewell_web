<script setup>
import { ref, onMounted, onUnmounted } from "vue";
import axios from "axios";

const products = ref([]);
const loading = ref(true);
const error = ref(null);

const lightboxItem = ref(null);

const openLightbox = (item) => {
  lightboxItem.value = item;
};

const closeLightbox = () => {
  lightboxItem.value = null;
};

const handleKeydown = (e) => {
  if (e.key === "Escape") closeLightbox();
};

onMounted(() => {
  window.addEventListener("keydown", handleKeydown);
});

onUnmounted(() => {
  window.removeEventListener("keydown", handleKeydown);
});

onMounted(async () => {
  try {
    const response = await axios.get("/api/products");
    products.value = response.data;
  } catch (err) {
    console.error("Unable to fetch jewelry data:", err);
    error.value =
      "Unable to connect to the server. Please check that the backend is running.";
  } finally {
    loading.value = false;
  }
});
</script>

<template>
  <div class="bg-royal-purple text-white py-5 min-vh-100">
    <div class="container">
      <!-- Collection Header -->
      <div class="text-center mb-5">
        <p class="section-eyebrow">INKWELL FINE JEWELRY</p>

        <h2
          class="fw-light tracking-wide text-uppercase"
          style="letter-spacing: 2px"
        >
          Discover Our
          <span style="color: #d4af37">Collections</span>
        </h2>

        <div
          class="mx-auto my-3"
          style="width: 50px; height: 1px; background-color: #d4af37"
        ></div>

        <p class="small">
          Timeless craftsmanship meets contemporary elegance. Discover jewelry
          made to be treasured.
        </p>
      </div>

      <!-- Loading Spinner -->
      <div v-if="loading" class="text-center my-5 py-5">
        <div
          class="spinner-border text-warning"
          role="status"
          style="color: #d4af37 !important"
        >
          <span class="visually-hidden">Loading...</span>
        </div>

        <p class="text-muted mt-2">Curating your jewelry collection...</p>
      </div>

      <!-- Error Message -->
      <div
        v-else-if="error"
        class="alert alert-outline-danger text-center bg-dark border-danger text-danger my-4"
        role="alert"
      >
        {{ error }}
      </div>

      <!-- Product Grid -->
      <div v-else class="row g-4">
        <div
          v-for="item in products"
          :key="item.id"
          class="col-12 col-sm-6 col-md-4 col-lg-3"
        >
          <div
            class="card bg-dark text-white border-secondary h-100 shadow-sm transition-hover"
          >
            <!-- Product Image -->
            <div
              class="position-relative p-3 text-center zoomable-image"
              style="height: 220px"
              @click="openLightbox(item)"
            >
              <img
                :src="item.imageUrl"
                class="card-img-top w-100 h-100"
                :alt="item.name || 'Jewelry item'"
                style="object-fit: contain"
              />

              <span class="zoom-hint"> 🔍 Click to Enlarge </span>

              <!-- Material Badge -->
              <span
                v-if="item.material"
                class="position-absolute top-0 start-0 m-3 badge bg-black border border-warning text-uppercase"
                style="
                  color: #d4af37;
                  border-color: #d4af37 !important;
                  font-size: 0.75rem;
                "
              >
                {{ item.material }}
              </span>
            </div>

            <!-- Product Information -->
            <div
              class="card-body d-flex flex-column justify-content-between p-4"
            >
              <div>
                <h6 class="card-title fw-normal mb-2">
                  {{ item.name }}
                </h6>

                <p class="card-text small mb-3 text-truncate-2">
                  <span v-if="item.caratWeight" class="me-2">
                    {{ item.caratWeight }} ct
                  </span>

                  <span
                    v-if="item.isWithStone"
                    class="badge bg-secondary"
                    style="font-size: 0.65rem"
                  >
                    Gemstone Accents
                  </span>

                  <br />

                  {{ item.description || "No product description available." }}
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <!-- Image Lightbox -->
  <Teleport to="body">
    <div
      v-if="lightboxItem"
      class="lightbox-overlay"
      @click.self="closeLightbox"
    >
      <button
        class="lightbox-close"
        aria-label="Close image viewer"
        @click="closeLightbox"
      >
        &times;
      </button>

      <img
        :src="lightboxItem.imageUrl"
        :alt="lightboxItem.name || 'Jewelry item'"
        class="lightbox-image"
      />

      <p class="lightbox-caption">
        {{ lightboxItem.name }}
      </p>
    </div>
  </Teleport>
</template>

<style scoped lang="scss">
.transition-hover {
  transition:
    transform 0.3s ease,
    box-shadow 0.3s ease;
}

.transition-hover:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(212, 175, 55, 0.1) !important;
}

.btn-outline-warning:hover {
  background-color: #d4af37 !important;
  border-color: #d4af37 !important;
  color: #000 !important;
}

.bg-royal-purple {
  background-color: #1a052e;
}

.card-title {
  color: #ebbf3a;
}

.zoomable-image {
  cursor: zoom-in;
  overflow: hidden;
}

.zoom-hint {
  position: absolute;
  bottom: 0.5rem;
  left: 50%;
  transform: translateX(-50%);
  background: rgba(0, 0, 0, 0.6);
  color: #f0dca0;
  font-size: 0.7rem;
  padding: 0.2rem 0.6rem;
  border-radius: 12px;
  opacity: 0;
  transition: opacity 0.2s ease;
  white-space: nowrap;
}

.zoomable-image:hover .zoom-hint {
  opacity: 1;
}

.lightbox-overlay {
  position: fixed;
  inset: 0;
  z-index: 1050;
  background: rgba(10, 2, 20, 0.92);
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 2rem;
  cursor: zoom-out;
}

.lightbox-image {
  max-width: 90vw;
  max-height: 82vh;
  object-fit: contain;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.5);
}

.lightbox-caption {
  color: #f0dca0;
  margin-top: 1rem;
  letter-spacing: 0.05em;
}

.lightbox-close {
  position: absolute;
  top: 1.25rem;
  right: 1.5rem;
  background: transparent;
  border: 1px solid rgba(212, 175, 55, 0.5);
  color: #f0dca0;
  width: 44px;
  height: 44px;
  border-radius: 50%;
  font-size: 1.75rem;
  line-height: 1;
  cursor: pointer;
}

.lightbox-close:hover {
  background: rgba(212, 175, 55, 0.15);
}
</style>
