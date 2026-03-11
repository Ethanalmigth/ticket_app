<template>
  <div class="min-vh-100 bg-dark d-flex align-items-center py-5 text-white">
    <div class="container">

      <div class="text-center mb-5">
        <h1 class="display-3 fw-bold">Ticket Support</h1>
        <p class="lead">
          Gérez vos demandes de support en toute simplicité
        </p>
      </div>

      <div class="row justify-content-center g-4">

        <div class="col-md-5">
          <NuxtLink to="/login" class="text-decoration-none">

            <div class="card shadow-lg h-100">

              <div class="card-body text-center p-5">

                <i class="bi bi-box-arrow-in-right display-3 text-primary"></i>

                <h3 class="mt-4">Se connecter</h3>
                <p class="text-muted">
                  Accédez à vos tickets existants
                </p>

                <button class="btn btn-primary w-100">
                  Connexion
                </button>

              </div>

            </div>

          </NuxtLink>
        </div>

        <div class="col-md-5">
          <NuxtLink to="/register" class="text-decoration-none">

            <div class="card shadow-lg h-100">

              <div class="card-body text-center p-5">

                <i class="bi bi-person-plus-fill display-3 text-success"></i>

                <h3 class="mt-4">Créer un compte</h3>
                <p class="text-muted">
                  Commencez à créer vos tickets
                </p>

                <button class="btn btn-success w-100">
                  Inscription
                </button>

              </div>

            </div>

          </NuxtLink>
        </div>

      </div>

    </div>
  </div>
</template>