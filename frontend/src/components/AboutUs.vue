<script setup>
import Header from "./Header.vue";
import Footer from "./Footer.vue";

const pillars = [
  {
    title: "Expertise",
    subtitle: "GUIDED BY EXPERTISE",
    text: "From gold and diamonds to jewelry appreciation and bespoke design,\nwe draw on our knowledge and experience to guide you through every important choice.",
  },
  {
    title: "Curated Selection",
    subtitle: "SELECTED WITH PURPOSE",
    text: "We select only the pieces we would be proud to recommend to you.",
  },
  {
    title: "A Lasting Commitment",
    subtitle: "BUILT OVER TIME",
    text: "We believe a meaningful relationship goes beyond a single transaction.\nFrom the moment you make your choice to many years down the road, we remain by your side.",
  },
];
</script>

<template>
  <div>
    <Header></Header>

    <main class="about-page">
      <!-- Hero -->
      <section class="about-section">
        <img
          src="/banner_natural.jpg"
          alt="Inkwell Fine Jewelry boutique"
          class="about-img"
        />
        <div
          class="about-overlay d-flex flex-column justify-content-center align-items-center text-center"
        >
          <p class="about-eyebrow">ABOUT INKWELL</p>
          <h1 class="about-title">A Commitment That Endures</h1>
          <div class="gold-divider mx-auto my-3"></div>
          <p class="about-subtitle">The Inkwell Story</p>
        </div>
      </section>

      <!-- Intro -->
      <section class="intro-section container">
        <div class="row align-items-center g-5">
          <div class="col-12 col-lg-6">
            <img
              src="/aboutUs/side.jpeg"
              alt="Inside the Inkwell Jewelry boutique"
              class="img-fluid intro-img"
            />
          </div>

          <div class="col-12 col-lg-6">
            <p class="section-eyebrow">OUR STORY</p>
            <h2 class="section-title">Our Story</h2>
            <div class="gold-divider my-3"></div>

            <p class="intro-text">
              Since 1999, we have believed that the value of fine jewelry lies
              not only in its materials, but also in the trust behind every
              piece.
            </p>

            <div class="intro-vow">
              <p>We never purchase gold whose value we cannot stand behind.</p>
              <p>
                We never offer gold whose quality we cannot personally endorse.
              </p>
              <p>Only what stands the test of time is worth treasuring.</p>
            </div>

            <p class="intro-text">
              Every time you place your trust in us marks the beginning of a
              lasting relationship.
              <br />
              From your first selection to repairs and ongoing care,
              <br />
              we are here for you every step of the way.
            </p>
          </div>
        </div>
      </section>

      <!-- Pillars -->
      <section class="pillars-section">
        <div class="container">
          <div class="text-center mb-5">
            <p class="section-eyebrow">OUR VALUES</p>
            <h2 class="section-title text-white">
              We Believe Every Good Choice Is Worth Treasuring.
            </h2>
            <div class="gold-divider mx-auto my-3"></div>
          </div>

          <div class="row g-4">
            <div
              v-for="pillar in pillars"
              :key="pillar.title"
              class="col-12 col-md-4 text-center"
            >
              <div class="pillar-card">
                <h3 class="pillar-title">{{ pillar.title }}</h3>
                <p class="pillar-subtitle">{{ pillar.subtitle }}</p>
                <p class="pillar-text break-line">{{ pillar.text }}</p>
              </div>
            </div>
          </div>
        </div>
      </section>

      <!-- Closing -->
      <section class="closing-section text-center">
        <p class="closing-text">
          INKWELL Fine Jewelry — Your Trusted Partner in Every Precious Moment.
        </p>

        <a
          href="https://www.facebook.com/IKWJEWELLERY/"
          target="_blank"
          rel="noopener"
          class="btn btn-outline-warning closing-btn"
        >
          Discover More
        </a>
      </section>
    </main>

    <Footer></Footer>
  </div>
</template>

<style scoped>
.about-page {
  background-color: #faf8f5;
}

.break-line {
  white-space: pre-line;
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

.section-title {
  font-weight: 300;
  letter-spacing: 1px;
  color: #1a052e;
}

/* about */
.about-section {
  position: relative;
  height: 60vh;
  min-height: 380px;
  overflow: hidden;
}

.about-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  object-position: center;
}

.about-overlay {
  position: absolute;
  inset: 0;
  height: 100%;
  background: linear-gradient(
    180deg,
    rgba(26, 5, 46, 0.55) 0%,
    rgba(26, 5, 46, 0.75) 100%
  );
  padding: 0 1.5rem;
}

.about-eyebrow {
  color: #d4af37;
  letter-spacing: 4px;
  font-size: 0.85rem;
}

.about-title {
  color: #ffffff;
  font-weight: 300;
  letter-spacing: 2px;
  font-size: 2.25rem;
}

.about-subtitle {
  color: #f0dca0;
  font-size: 1rem;
}

/* Intro */
.intro-section {
  padding: 6rem 1rem;
}

.intro-img {
  border-radius: 4px;
  box-shadow: 0 10px 30px rgba(26, 5, 46, 0.15);
}

div.intro-vow {
  font-weight: 600;
  color: #b8860b !important;
}

.intro-text {
  color: #4a4a4a;
  line-height: 1.9;
  margin-bottom: 1.25rem;
}

/* Pillars */
.pillars-section {
  background-color: #1a052e;
  padding: 5rem 1rem;
}

.pillar-card {
  padding: 2rem 1.5rem;
}

.pillar-title {
  color: #ffffff;
  font-weight: 400;
  letter-spacing: 1px;
}

.pillar-subtitle {
  color: #d4af37;
  font-size: 0.8rem;
  letter-spacing: 2px;
  text-transform: uppercase;
  margin-bottom: 1rem;
}

.pillar-text {
  color: #cfc7d9;
  line-height: 1.8;
  font-size: 0.9rem;
}

/* Closing */
.closing-section {
  padding: 5rem 1.5rem;
}

.closing-text {
  color: #1a052e;
  font-size: 1.4rem;
  font-weight: 300;
  letter-spacing: 1px;
  margin-bottom: 2rem;
}

.closing-btn {
  border-color: #d4af37;
  color: #d4af37;
  letter-spacing: 1px;
  padding: 0.6rem 2.5rem;
}

.closing-btn:hover {
  background-color: #d4af37;
  border-color: #d4af37;
  color: #1a052e;
}
</style>
