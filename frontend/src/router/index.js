import { createWebHistory, createRouter } from "vue-router";

import Home from "../components/Home.vue";
import Category from "../components/Category.vue";
import ProductDetail from "@/components/ProductDetail.vue";
import Checkout from "@/components/Checkout.vue";
import AboutUs from "@/components/AboutUs.vue";
import Services from "@/components/Services.vue";
import Contact from "@/components/Contact.vue";
import { setPageMeta } from "@/seo.js";

const BRAND = "INKWELL Fine Jewelry";

const routes = [
  {
    path: "/",
    name: "home",
    component: Home,
    meta: {
      title: "Inkwell Jewelry | Gold & Luxury Jewelry",
      description:
        "Discover INKWELL Fine Jewelry in Taoyuan, Taiwan. Explore fine gold jewelry, diamonds, platinum jewelry, custom designs, and professional gold buyback services. Expertise, transparency, and trust in every detail.",
    },
  },
  {
    path: "/product/:id",
    name: "product",
    component: ProductDetail,
    meta: {
      title: `Jewelry Details | ${BRAND}`,
      description:
        "Explore detailed information about our fine gold and jewelry collections. Discover craftsmanship, quality, and timeless designs at INKWELL Fine Jewelry.",
    },
  },
  {
    path: "/category/:id",
    name: "category",
    component: Category,
    meta: {
      title: `Jewelry Collections | ${BRAND}`,
      description:
        "Discover our jewelry collections, featuring gold jewelry, bangles, bracelets, chains, pendants, and rings. Find timeless pieces crafted to be treasured.",
    },
  },
  {
    path: "/checkout",
    name: "checkout",
    component: Checkout,
    meta: {
      title: `Checkout | ${BRAND}`,
      description:
        "Review your order details and complete your purchase securely with INKWELL Fine Jewelry.",
    },
  },
  {
    path: "/about",
    name: "about",
    component: AboutUs,
    meta: {
      title: `About Us | ${BRAND}`,
      description:
        "Discover the story behind INKWELL Fine Jewelry. Built on expertise, transparency, and trust, we are committed to providing quality jewelry and a lasting relationship with every customer.",
    },
  },
  {
    path: "/services",
    name: "services",
    component: Services,
    meta: {
      title: `Our Services | ${BRAND}`,
      description:
        "Explore our professional jewelry services, including gold buyback, custom jewelry design, jewelry consultation, appraisal, repairs, and aftercare.",
    },
  },
  {
    path: "/contact",
    name: "contact",
    component: Contact,
    meta: {
      title: `Contact Us | ${BRAND}`,
      description:
        "Visit INKWELL Fine Jewelry at No. 48, Zhongshan North Road, Dayuan District, Taoyuan City, Taiwan. Call +886-3-386-7921. Open daily from 10:00 AM to 9:00 PM. We look forward to welcoming you.",
    },
  },
];

export const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,

  scrollBehavior(to, from, savedPosition) {
    // Always scroll to top
    return { top: 0 };
  },
});

router.afterEach((to) => {
  setPageMeta(to.meta.title, to.meta.description);
});
