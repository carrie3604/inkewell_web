<script setup>
import Header from "./Header.vue";
import * as tjc from "../tjc.js";
import { setPageMeta } from "../seo.js";
import axios from "axios";
import { useRoute, useRouter } from "vue-router";
import { ref, onMounted } from "vue";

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

const props = defineProps({
  amount: Number,
});

const emit = defineEmits(["close", "updateAmount"]);
</script>

<template>
  <main>
    <Header></Header>

    <div class="cart-container">
      <div>
        <h2>Shopping Cart</h2>

        <div class="text-center">
          <img class="cart-img" :src="product.imageUrl" alt="Product image" />
        </div>

        <div class="product-info row mt-3">
          <div class="col-8">
            <div class="row">
              <span class="product-title">
                {{ product.name }}
              </span>
              <span class="product-desc">
                {{ product.description }}
              </span>
            </div>
          </div>

          <div class="col-4">
            <div class="row">
              <span class="price-tag col-12 text-end">
                $ {{ tjc.formatPrice(product.price) }}
              </span>

              <div class="col-12">
                <select
                  class="amount-select w-100"
                  :value="amount"
                  @change="$emit('updateAmount', Number($event.target.value))"
                >
                  <option v-for="n in 5" :key="n" :value="n">
                    Quantity: {{ n }}
                  </option>
                </select>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="row mt-3">
        <div class="col-6">
          <button
            class="btn btn-outline-warning w-100 text-uppercase tracking-wide btn-sm py-2"
            @click="$emit('close')"
          >
            Continue Shopping
          </button>
        </div>

        <div class="col-6">
          <button
            class="btn btn-outline-warning w-100 text-uppercase tracking-wide btn-sm py-2"
            @click="goToCheckout()"
          >
            Proceed to Checkout
          </button>
        </div>
      </div>
    </div>
  </main>
</template>

<style lang="scss">
.cart-container {
  background: #121212;
  color: white;
  padding: 20px;
  border: 1px solid #d4af37;
  z-index: 1000;

  .cart-img {
    width: 100%;
    max-width: 350px;
    aspect-ratio: 1 / 1;
    height: auto;
  }

  .product-info {
    .product-title {
      font-size: 1rem;
      margin: 0 0 8px 0;
    }
  }

  .product-desc {
    font-size: 0.9rem;
    color: #aaa;
    margin: 0 0 12px 0;
    line-height: 1.4;
  }

  .price-tag {
    font-size: 1.3rem;
    font-weight: bold;
    color: #d4af37;
    margin-bottom: 16px;
  }
}

select.amount-select {
  cursor: pointer;
  border-radius: 6px;
}
</style>
