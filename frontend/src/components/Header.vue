<script setup></script>

<template>
  <nav class="navbar navbar-expand-lg sticky-top site-navbar">
    <div class="container py-3">
      <RouterLink class="navbar-brand d-flex align-items-center" to="/">
        <span class="brand-mark-frame flex-shrink-0">
          <img
            src="/images/IKW_logo.png"
            alt="IKW Jewelry Logo"
            class="brand-mark"
          />
        </span>

        <span class="brand-wordmark d-flex flex-column">
          <span class="brand-name">Inkwell Jewelry</span>
          <span class="brand-tagline">IKW JEWELRY | GERMANY</span>
        </span>
      </RouterLink>

      <button
        class="navbar-toggler"
        type="button"
        data-bs-toggle="collapse"
        data-bs-target="#mainNav"
        aria-controls="mainNav"
        aria-expanded="false"
        aria-label="Toggle navigation"
      >
        <span class="navbar-toggler-icon"></span>
      </button>

      <div class="collapse navbar-collapse" id="mainNav">
        <ul class="navbar-nav ms-auto align-items-lg-center gap-lg-2">
          <li class="nav-item">
            <RouterLink class="nav-link" to="/about"> About Us </RouterLink>
          </li>

          <li class="nav-item">
            <RouterLink class="nav-link" to="/services"> Services </RouterLink>
          </li>

          <li class="nav-item dropdown">
            <a
              class="nav-link dropdown-toggle"
              href="#"
              role="button"
              data-bs-toggle="dropdown"
              aria-expanded="false"
            >
              Collections
            </a>

            <ul class="dropdown-menu products-dropdown">
              <li>
                <RouterLink class="dropdown-item" to="/category/1">
                  Gold Necklace
                </RouterLink>
              </li>

              <li>
                <RouterLink class="dropdown-item" to="/category/2">
                  Gold Bracelets
                </RouterLink>
              </li>

              <li>
                <RouterLink class="dropdown-item" to="/category/3">
                  Gold Pendants
                </RouterLink>
              </li>

              <li>
                <RouterLink class="dropdown-item" to="/category/4">
                  Gold Rings
                </RouterLink>
              </li>
            </ul>
          </li>

          <li class="nav-item">
            <RouterLink class="nav-link" to="/contact"> Contact </RouterLink>
          </li>
        </ul>
      </div>
    </div>
  </nav>
</template>

<style scoped>
.site-navbar {
  background-color: #fdfcfa;
  border-bottom: 1px solid rgba(212, 175, 55, 0.35);
}

.navbar-brand {
  line-height: 1.2;
  gap: 2.5rem;
}

.brand-mark-frame {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 64px;
  height: 64px;
}

.brand-wordmark {
  min-width: 0;
  margin-top: 10px;
  margin-left: 3px;
}

.brand-mark {
  width: 163px;
  height: auto;
}

.brand-name {
  color: #5b2c6f;
  font-weight: 600;
  font-size: 1.85rem;
}

.brand-tagline {
  color: #b8860b;
  font-weight: 400;
  letter-spacing: 0.2em;
  font-size: 0.8rem;
  text-transform: uppercase;
  padding-left: 0.1rem;
  padding-top: 0.3rem;
}

.nav-link {
  color: #1a052e !important;
  letter-spacing: 0.04em;
  font-weight: 400;
  padding: 0.5rem 1rem !important;
  transition: color 0.2s ease;
}

.nav-link:hover,
.nav-link.router-link-active {
  color: #b8860b !important;
}

.dropdown-toggle::after {
  vertical-align: 0.15em;
}

.products-dropdown {
  border: 1px solid rgba(212, 175, 55, 0.35);
  border-radius: 2px;
}

.products-dropdown .dropdown-item {
  color: #1a052e;
}

.products-dropdown .dropdown-item:hover,
.products-dropdown .dropdown-item:focus {
  background-color: rgba(212, 175, 55, 0.12);
  color: #b8860b;
}
</style>
