<script setup>
import Header from "./Header.vue";
import Footer from "./Footer.vue";
</script>

<template>
  <div>
    <Header></Header>

    <main class="bg-royal-purple text-white py-5 min-vh-100">
      <div class="container">
        <div class="text-center mb-5">
          <p class="section-eyebrow">GET IN TOUCH</p>
          <h2 class="fw-light" style="letter-spacing: 2px">Contact Us</h2>
          <div class="gold-divider mx-auto my-3"></div>
        </div>

        <div class="row justify-content-center g-4">
          <div class="col-12 col-md-3 text-center">
            <h3 class="contact-title">Visit Our Boutique</h3>
            <p class="contact-text">Markt 11-15, 17268 Templin, Brandenburg</p>
          </div>

          <div class="col-12 col-md-3 text-center">
            <h3 class="contact-title">Telephone</h3>
            <p class="contact-text">
              <a href="tel:033867921" class="contact-link"> 09-583-7321 </a>
            </p>
          </div>

          <div class="col-12 col-md-3 text-center">
            <h3 class="contact-title">Opening Hours</h3>
            <p class="contact-text">
              Daily: 9:00 AM – 9:00 PM <br />
              Closed on the 1st of each month
            </p>
          </div>

          <div class="col-12 col-md-3 text-center">
            <h3 class="contact-title">Follow Us</h3>
            <div class="d-flex justify-content-center gap-3">
              <a
                href="https://www.facebook.com/TJCJEWELLERY/"
                target="_blank"
                rel="noopener"
                class="social-icon"
                aria-label="Facebook"
              >
                <svg
                  viewBox="0 0 24 24"
                  fill="currentColor"
                  width="20"
                  height="20"
                >
                  <path
                    d="M22 12.06C22 6.505 17.523 2 12 2S2 6.505 2 12.06c0 5.02 3.657 9.184 8.438 9.94v-7.03H7.898v-2.91h2.54V9.845c0-2.522 1.492-3.915 3.777-3.915 1.094 0 2.238.196 2.238.196v2.475h-1.26c-1.242 0-1.63.775-1.63 1.57v1.89h2.773l-.443 2.91h-2.33V22c4.78-.756 8.437-4.92 8.437-9.94"
                  />
                </svg>
              </a>

              <a
                href="https://line.me/ti/p/Sr8nfQ3sND"
                target="_blank"
                rel="noopener"
                class="social-icon"
                aria-label="LINE"
              >
                <svg
                  viewBox="0 0 24 24"
                  fill="currentColor"
                  width="20"
                  height="20"
                >
                  <path
                    d="M12 2C6.477 2 2 5.68 2 10.2c0 4.05 3.556 7.44 8.36 8.08.325.07.767.216.879.497.101.255.066.654.032.912l-.142 1.014c-.04.255-.202.998.873.545 1.076-.454 5.803-3.325 7.917-5.693C21.36 13.86 22 12.11 22 10.2 22 5.68 17.523 2 12 2m-4.71 10.6h-1.5a.32.32 0 0 1-.32-.32V8.4a.32.32 0 0 1 .32-.32h.6a.32.32 0 0 1 .32.32v3.24h.58a.32.32 0 0 1 .32.32v.32a.32.32 0 0 1-.32.32m2.24 0h-.6a.32.32 0 0 1-.32-.32V8.4a.32.32 0 0 1 .32-.32h.6a.32.32 0 0 1 .32.32v3.88a.32.32 0 0 1-.32.32m4.29 0h-.58a.33.33 0 0 1-.26-.13l-1.63-2.2v2.01a.32.32 0 0 1-.32.32h-.6a.32.32 0 0 1-.32-.32V8.4a.32.32 0 0 1 .32-.32h.58c.1 0 .2.05.26.13l1.63 2.2V8.4a.32.32 0 0 1 .32-.32h.6a.32.32 0 0 1 .32.32v3.88a.32.32 0 0 1-.32.32m3.6-3.24h-1.34v.62h1.34a.32.32 0 0 1 .32.32v.32a.32.32 0 0 1-.32.32h-1.34v.62h1.34a.32.32 0 0 1 .32.32v.32a.32.32 0 0 1-.32.32h-2.26a.32.32 0 0 1-.32-.32V8.4a.32.32 0 0 1 .32-.32h2.26a.32.32 0 0 1 .32.32v.32a.32.32 0 0 1-.32.32"
                  />
                </svg>
              </a>

              <a
                href="https://www.instagram.com/tjcjewellery"
                target="_blank"
                rel="noopener"
                class="social-icon"
                aria-label="Instagram"
              >
                <svg
                  viewBox="0 0 24 24"
                  fill="currentColor"
                  width="20"
                  height="20"
                >
                  <path
                    d="M12 2c-2.72 0-3.06.01-4.12.06-1.06.05-1.79.22-2.43.47a4.9 4.9 0 0 0-1.77 1.15A4.9 4.9 0 0 0 2.53 5.45c-.25.64-.42 1.37-.47 2.43C2.01 8.94 2 9.28 2 12s.01 3.06.06 4.12c.05 1.06.22 1.79.47 2.43a4.9 4.9 0 0 0 1.15 1.77 4.9 4.9 0 0 0 1.77 1.15c.64.25 1.37.42 2.43.47C8.94 21.99 9.28 22 12 22s3.06-.01 4.12-.06c1.06-.05 1.79-.22 2.43-.47a4.9 4.9 0 0 0 1.77-1.15 4.9 4.9 0 0 0 1.15-1.77c.25-.64.42-1.37.47-2.43.05-1.06.06-1.4.06-4.12s-.01-3.06-.06-4.12c-.05-1.06-.22-1.79-.47-2.43a4.9 4.9 0 0 0-1.15-1.77 4.9 4.9 0 0 0-1.77-1.15c-.64-.25-1.37-.42-2.43-.47C15.06 2.01 14.72 2 12 2m0 1.8c2.67 0 2.99.01 4.04.06.98.04 1.5.2 1.86.34.47.18.8.4 1.15.75.35.35.57.68.75 1.15.14.36.3.88.34 1.86.05 1.05.06 1.37.06 4.04s-.01 2.99-.06 4.04c-.04.98-.2 1.5-.34 1.86-.18.47-.4.8-.75 1.15-.35.35-.68.57-1.15.75-.36.14-.88.3-1.86.34-1.05.05-1.37.06-4.04.06s-2.99-.01-4.04-.06c-.98-.04-1.5-.2-1.86-.34a3.1 3.1 0 0 1-1.15-.75 3.1 3.1 0 0 1-.75-1.15c-.14-.36-.3-.88-.34-1.86-.05-1.05-.06-1.37-.06-4.04s.01-2.99.06-4.04c.04-.98.2-1.5.34-1.86.18-.47.4-.8.75-1.15.35-.35.68-.57 1.15-.75.36-.14.88-.3 1.86-.34C9.01 3.81 9.33 3.8 12 3.8m0 3.05a5.15 5.15 0 1 0 0 10.3 5.15 5.15 0 0 0 0-10.3m0 8.5a3.35 3.35 0 1 1 0-6.7 3.35 3.35 0 0 1 0 6.7m6.56-8.7a1.2 1.2 0 1 1-2.4 0 1.2 1.2 0 0 1 2.4 0"
                  />
                </svg>
              </a>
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

.contact-title {
  color: #d4af37;
  font-weight: 400;
  font-size: 1.1rem;
  letter-spacing: 1px;
  margin-bottom: 0.75rem;
}

.contact-text {
  line-height: 1.8;
}

.contact-link {
  text-decoration: none;
  color: #ffff;
}

.contact-link:hover {
  color: #d4af37;
}

.social-icon {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 40px;
  height: 40px;
  border: 2px solid #ffff;
  border-radius: 50%;
  color: #ffff;
  transition:
    background-color 0.2s ease,
    color 0.2s ease;
}

.social-icon:hover {
  background-color: #d4af37;
  color: #1a052e;
  border: 2px solid #d4af37;
}
</style>
