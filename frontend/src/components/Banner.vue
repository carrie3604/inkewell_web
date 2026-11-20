<script setup></script>

<template>
  <div
    class="banner-container d-flex flex-column justify-content-center align-items-center text-center"
  >
    <p class="banner-eyebrow">INKWELL FINE JEWELRY</p>

    <h1 class="banner-title">Expertise · Transparency · Trust</h1>

    <div class="gold-divider my-3"></div>

    <p class="banner-subtitle">
      Rooted in our community and guided by integrity, INKWELL is your trusted
      partner for every precious moment.
    </p>

    <RouterLink to="/about" class="btn btn-outline-warning banner-btn mt-4">
      Discover Our Story
    </RouterLink>
  </div>
</template>

<style scoped>
.banner-container {
  position: relative;
  height: 70vh;
  min-height: 460px;
  overflow: hidden;
  padding: 0 1.5rem;
  background-image:
    linear-gradient(
      180deg,
      rgba(26, 5, 46, 0.5) 0%,
      rgba(26, 5, 46, 0.75) 100%
    ),
    url("/aboutUs/purple.jpg");
  background-repeat: no-repeat;
  background-position: center 50%;
  background-size: cover;
}

.banner-eyebrow {
  color: #d4af37;
  letter-spacing: 4px;
  font-size: 0.85rem;
  margin-bottom: 0.5rem;
}

.banner-title {
  color: #ffffff;
  font-weight: 300;
  letter-spacing: 3px;
  font-size: 2.75rem;
}

.gold-divider {
  width: 60px;
  height: 1px;
  background-color: #d4af37;
}

.banner-subtitle {
  color: #f0dca0;
  max-width: 560px;
  line-height: 1.9;
}

.banner-btn {
  border-color: #d4af37;
  color: #d4af37;
  letter-spacing: 1px;
  padding: 0.6rem 2.25rem;
}

.banner-btn:hover {
  background-color: #d4af37;
  border-color: #d4af37;
  color: #1a052e;
}
</style>
