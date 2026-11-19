<script setup>
import Header from "./Header.vue";
import Footer from "./Footer.vue";

const services = [
  {
    title: "Gold Buyback",
    subtitle: "TRANSPARENT VALUATION",
    text: "We offer fair and transparent gold buyback valuations, with regularly updated market prices, so you can sell with confidence.",
  },
  {
    title: "999.9 Fine Gold",
    subtitle: "OUR PURITY GUARANTEE",
    text: "We carefully select 999.9 (24K) fine gold and prioritize meticulous craftsmanship. Every gold piece undergoes strict quality checks to ensure lasting quality and purity.",
  },
  {
    title: "Jewelry Appraisal",
    subtitle: "EXPERT EVALUATION",
    text: "Our professional team provides trusted appraisal and valuation services for gold, diamonds, and jade, helping you understand the value of your treasured pieces.",
  },
  {
    title: "Warranty & Repair",
    subtitle: "CARE THAT LASTS",
    text: "From after-sales warranty support to professional cleaning and repairs, we help preserve the beauty and brilliance of your jewelry for years to come.",
  },
];
</script>

<template>
  <div>
    <Header></Header>

    <main class="bg-royal-purple text-white py-5 min-vh-100">
      <div class="container">
        <div class="text-center mb-5">
          <p class="section-eyebrow">OUR SERVICES</p>

          <h2 class="fw-light" style="letter-spacing: 2px">Our Services</h2>

          <div class="gold-divider mx-auto my-3"></div>

          <p class="small text-muted">
            Dedicated jewelry care and expertise, from your first selection to
            lasting after-sales support.
          </p>
        </div>

        <div class="row g-4">
          <div
            v-for="service in services"
            :key="service.title"
            class="col-12 col-md-6 col-lg-3"
          >
            <div class="service-card h-100 text-center p-4">
              <h3 class="service-title">{{ service.title }}</h3>
              <p class="service-subtitle">{{ service.subtitle }}</p>
              <p class="service-text">{{ service.text }}</p>
            </div>
          </div>
        </div>
      </div>
    </main>

    <Footer></Footer>
  </div>
</template>

<style scoped>
.bg-royal-purple {
  background-color: #1a052e;
}

.gold-divider {
  width: 50px;
  height: 1px;
  background-color: #d4af37;
}

.section-eyebrow {
  color: #d4af37;
  letter-spacing: 3px;
  font-size: 0.8rem;
  text-transform: uppercase;
  margin-bottom: 0.5rem;
}

.service-card {
  border: 1px solid rgba(212, 175, 55, 0.25);
  border-radius: 4px;
  transition:
    border-color 0.3s ease,
    transform 0.3s ease;
}

.service-card:hover {
  border-color: #d4af37;
  transform: translateY(-5px);
}

.service-title {
  color: #ffffff;
  font-weight: 400;
  letter-spacing: 1px;
}

.service-subtitle {
  color: #d4af37;
  font-size: 0.75rem;
  letter-spacing: 2px;
  text-transform: uppercase;
  margin-bottom: 1rem;
}

.service-text {
  color: #cfc7d9;
  line-height: 1.8;
  font-size: 0.9rem;
}
</style>
