<script setup>
import Header from "./Header.vue";
import * as ikw from "../ikw.js";
import { setPageMeta } from "../seo.js";
import axios from "axios";
import { useRoute, useRouter } from "vue-router";
import { ref, onMounted } from "vue";
import Footer from "./Footer.vue";

const route = useRoute();
const router = useRouter();

const loading = ref(true);
const error = ref(null);

const product = ref({});

onMounted(async () => {
  try {
    const response = await axios.get("/api/product", {
      params: {
        id: route.params.id,
      },
    });

    product.value = response.data;

    if (product.value.name) {
      setPageMeta(
        `${product.value.name} | INKWELL Fine Jewelry`,
        product.value.description ||
          `Discover ${product.value.name} at INKWELL Fine Jewelry.`,
      );
    }
  } catch (err) {
    console.error("Unable to retrieve product information:", err);
    error.value =
      "Unable to connect to the server. Please check that the backend is running.";
  } finally {
    loading.value = false;
  }
});

const goToCheckout = () => {
  router.push({ name: "home" });
};

const amount = ref(1);
</script>

<template>
  <main>
    <Header></Header>
    <div class="bg-royal-purple text-white py-5 min-vh-100">
      <div class="container">
        <a
          href="#"
          class="btn btn-outline-warning text-decoration-none small"
          @click.prevent="router.back()"
        >
          &larr; Continue Shopping
        </a>

        <div v-if="loading" class="text-center my-5 py-5">
          <div class="spinner-border text-warning" role="status">
            <span class="visually-hidden">Loading...</span>
          </div>
        </div>

        <div
          v-else-if="error"
          class="alert bg-dark border-danger text-danger text-center my-4"
          role="alert"
        >
          {{ error }}
        </div>

        <div v-else class="row g-5 mt-3 align-items-start">
          <!-- Image -->
          <div class="col-12 col-md-6 text-center">
            <div class="image-wrap">
              <img
                class="product-img"
                :src="product.imageUrl"
                :alt="product.name"
              />
              <span
                v-if="product.material"
                class="position-absolute top-0 start-0 m-3 badge bg-black border border-warning text-uppercase"
                style="
                  color: #d4af37;
                  border-color: #d4af37 !important;
                  font-size: 0.75rem;
                "
              >
                {{ product.material }}
              </span>
            </div>
          </div>

          <!-- Details -->
          <div class="col-12 col-md-6">
            <h2 class="product-title fw-light">{{ product.name }}</h2>

            <div class="gold-line my-3"></div>

            <p class="product-price">$ {{ ikw.formatPrice(product.price) }}</p>

            <p class="product-desc">{{ product.description }}</p>

            <label for="qty" class="small text-uppercase mb-1">Quantity</label>
            <select
              id="qty"
              class="amount-select form-select w-auto mb-4"
              v-model.number="amount"
              disabled
            >
              <option v-for="n in 5" :key="n" :value="n">
                {{ n }}
              </option>
            </select>

            <div class="w-50">
              <div class="not-allowed">
                <button
                  class="w-100 btn btn-outline-warning text-uppercase btn-sm py-2 px-4"
                  disabled
                >
                  Proceed to Checkout
                </button>
              </div>
              <div class="small text-center mt-2" style="color: #d4af37">
                Back in stock soon...
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    <Footer></Footer>
  </main>
</template>

<style scoped lang="scss">
.bg-royal-purple {
  background-color: #1a052e;
}

.image-wrap {
  position: relative;
  display: inline-block;
  width: 100%;
  max-width: 450px;
}

.product-img {
  width: 100%;
  object-fit: contain;
  display: block;
}

.product-title {
  color: #ebbf3a;
  font-size: 1.75rem;
}

.gold-line {
  width: 50px;
  height: 1px;
  background-color: #d4af37;
}

.product-price {
  font-size: 1.5rem;
  font-weight: bold;
  color: #d4af37;
}

.product-desc {
  color: #bbb;
  line-height: 1.6;
}

.amount-select {
  cursor: pointer;
  border-radius: 6px;
  min-width: 90px;
  background-color: #dfdad4;
}

.amount-select:disabled {
  background-color: #8c8395;
  color: #3b3640;
  border-color: #6f6a75;
  cursor: not-allowed;
  opacity: 1;
}

.not-allowed {
  cursor: not-allowed;
}
</style>
