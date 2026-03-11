<script setup>
import { reactive, ref } from "vue"
import { useAuth } from "../../services/useAuth"

const { login } = useAuth()

const showPassword = ref(false)

const form = reactive({
  email: "",
  password: ""
})


const handleLogin = async () => {
  try {
    await login({ email: form.email, password: form.password })
    navigateTo("/tickets")
  } catch(error) {
    alert(error.message) 
  }
}


</script>

<template>
  <div class="min-vh-100 bg-dark d-flex align-items-center py-5 text-white">

    <div class="container">
      <div class="row justify-content-center">

        <div class="col-md-5">

          <div class="text-center mb-4">
            <i class="bi bi-headset display-4 text-primary"></i>
            <h1 class="fw-bold mt-2">Ticket Support</h1>
            <p class="text-secondary">Connectez-vous</p>
          </div>

          <div class="card shadow-lg">
            <div class="card-body p-5">

              <h4 class="fw-semibold mb-4">Se connecter</h4>

              <form @submit.prevent="handleLogin">

                <div class="mb-3">
                  <label class="form-label text-muted">
                    Adresse email
                  </label>

                  <div class="input-group">

                    <span class="input-group-text">
                      <i class="bi bi-envelope"></i>
                    </span>

                    <input
                      v-model="form.email"
                      type="email"
                      class="form-control"
                      placeholder="john@example.com"
                      required
                    />

                  </div>
                </div>

                <div class="mb-4">
                  <label class="form-label text-muted">
                    Mot de passe
                  </label>

                  <div class="input-group">

                    <span class="input-group-text">
                      <i class="bi bi-lock"></i>
                    </span>

                    <input
                      v-model="form.password"
                      :type="showPassword ? 'text' : 'password'"
                      class="form-control"
                      placeholder="••••••••"
                      required
                    />

                    <button
                      type="button"
                      class="input-group-text"
                      @click="showPassword = !showPassword"
                    >
                      <i :class="showPassword ? 'bi bi-eye-slash' : 'bi bi-eye'"></i>
                    </button>

                  </div>
                </div>

                <div class="d-grid mb-3">
                  <button type="submit" class="btn btn-primary btn-lg">

                    <i class="bi bi-box-arrow-in-right me-2"></i>
                    Connexion

                  </button>
                </div>

                <p class="text-center text-muted mb-0 small">

                  Pas encore de compte ?

                  <NuxtLink
                    to="/register"
                    class="text-primary text-decoration-none fw-medium"
                  >
                    Créer un compte
                  </NuxtLink>

                </p>

              </form>

            </div>
          </div>

          <div class="text-center mt-3">

            <NuxtLink
              to="/"
              class="text-secondary text-decoration-none small"
            >

              <i class="bi bi-arrow-left me-1"></i>
              Retour à l'accueil

            </NuxtLink>

          </div>

        </div>

      </div>
    </div>

  </div>
</template>