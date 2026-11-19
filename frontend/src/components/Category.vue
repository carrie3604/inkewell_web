<script setup>
import axios from "axios";
import { useRoute, useRouter } from "vue-router";
import { ref, onMounted, onUnmounted, watch } from "vue";
import Header from "./Header.vue";
import * as tjc from "../tjc.js";
import { setPageMeta } from "../seo.js";

const route = useRoute();
const router = useRouter();

const loading = ref(true);
const error = ref(null);

const category = ref({});
const products = ref([]);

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
onMounted(() => window.addEventListener("keydown", handleKeydown));
onUnmounted(() => window.removeEventListener("keydown", handleKeydown));

const fetchCategory = async (categoryId) => {
  loading.value = true;
  error.value = null;
  try {
    const [categoryResponse, productsResponse] = await Promise.all([
      axios.get("/api/category", {
        params: { categoryId },
      }),
      axios.get("/api/category/products", {
        params: { categoryId },
      }),
    ]);
    category.value = categoryResponse.data;
    products.value = productsResponse.data;
    if (category.value.name) {
      setPageMeta(
        `${category.value.name}｜紫京城銀樓`,
        `瀏覽紫京城銀樓「${category.value.name}」系列，${products.value.length} 款黃金珠寶任您挑選，專業、透明、安心。`,
      );
    }
  } catch (err) {
    console.error("無法取得產品總類資料:", err);
    error.value = "無法連線至伺服器，請確認後端是否已啟動。";
  } finally {
    loading.value = false;
  }
};

onMounted(() => fetchCategory(route.params.id));
watch(
  () => route.params.id,
  (newId) => fetchCategory(newId),
);
</script>
<template>
  <div>
    <main>
      <Header></Header>
      <div class="bg-royal-purple text-white py-5 min-vh-100">
        <div class="container">
          <div class="text-center mb-5">
            <h2 class="fw-light tracking-wide text-uppercase" style="letter-spacing: 2px">
              {{ category.name || "商品分類" }}
            </h2>
            <div class="mx-auto my-3" style="width: 50px; height: 1px; background-color: #d4af37"></div>
          </div>

          <div v-if="loading" class="text-center my-5 py-5">
            <div class="spinner-border text-warning" role="status" style="color: #d4af37 !important">
              <span class="visually-hidden">Loading...</span>
            </div>
            <p class="text-muted mt-2">正在為您開啟珍藏庫...</p>
          </div>

          <div v-else-if="error" class="alert alert-outline-danger text-center bg-dark border-danger text-danger my-4" role="alert">
            {{ error }}
          </div>

          <div v-else-if="products.length === 0" class="text-center text-muted my-5 py-5">
            此分類目前暫無商品。
          </div>

          <div v-else class="row g-4">
            <div v-for="item in products" :key="item.id" class="col-12 col-sm-6 col-md-4 col-lg-3">
              <div class="card bg-dark text-white border-secondary h-100 shadow-sm">
                <div class="position-relative p-3 text-center zoomable-image" style="height: 220px" @click="openLightbox(item)">
                  <img :src="item.imageUrl" class="card-img-top w-100 h-100" :alt="item.name" style="object-fit: contain" />
                  <span class="zoom-hint">🔍 放大檢視</span>
                </div>
                <div class="card-body d-flex flex-column justify-content-between p-4">
                  <div>
                    <h6 class="card-title fw-normal mb-2">{{ item.name }}</h6>
                    <p class="card-text small mb-3 text-truncate-2">{{ item.description || "暫無商品描述。" }}</p>
                  </div>
                
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <Teleport to="body">
      <div v-if="lightboxItem" class="lightbox-overlay" @click.self="closeLightbox">
        <button class="lightbox-close" aria-label="關閉" @click="closeLightbox">&times;</button>
        <img :src="lightboxItem.imageUrl" :alt="lightboxItem.name" class="lightbox-image" />
        <p class="lightbox-caption">{{ lightboxItem.name }}</p>
      </div>
    </Teleport>
  </div>
</template>
<style scoped>
.bg-royal-purple {
  background-color: #1a052e;
}

.card-title{
  color: #ebbf3a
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
