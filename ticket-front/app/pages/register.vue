<script setup>
import { reactive, ref } from "vue"
import { useAuth } from "../../services/useAuth"

const { register } = useAuth()

const showPassword = ref(false)

const form = reactive({
  username: "",
  email: "",
  password: ""
})

const handleRegister = async () => {
  try {
    await register({
      username: form.username,
      email: form.email,
      password: form.password
    })
    alert("Inscription réussie")
    navigateTo("/login")
  } catch (err) {
    alert(err.message) 
  }
}
</script>

<template>
  <div class="min-vh-100 bg-dark d-flex align-items-center py-5 text-white">

    <div class="container">
      <div class="row justify-content-center">

        <div class="col-md-5">

          <div class="text-center mb-4">
            <i class="bi bi-headset display-4 text-success"></i>
            <h1 class="fw-bold mt-2">Ticket Support</h1>
            <p class="text-secondary">Créez votre compte</p>
          </div>

          <div class="card shadow-lg">
            <div class="card-body p-5">

              <h4 class="fw-semibold mb-4">Créer un compte</h4>

              <form @submit.prevent="handleRegister">

              <div class="mb-3">
                  <label class="form-label text-muted">
                    Nom d'utilisateur
                  </label>

                  <div class="input-group">

                    <span class="input-group-text">
                      <i class="bi bi-person"></i>
                    </span>

                    <input
                      v-model="form.username"
                      type="text"
                      class="form-control"
                      placeholder="johndoe"
                    />

                  </div>
                </div>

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

                  <button type="submit" class="btn btn-success btn-lg">

                    <i class="bi bi-person-plus-fill me-2"></i>
                    Créer mon compte

                  </button>

                </div>

                <p class="text-center text-muted mb-0 small">

                  Déjà un compte ?

                  <NuxtLink
                    to="/login"
                    class="text-success text-decoration-none fw-medium"
                  >
                    Se connecter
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