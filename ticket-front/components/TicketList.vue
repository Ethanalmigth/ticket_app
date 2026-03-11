<script setup>
defineProps({ tickets: Array })
defineEmits(["delete", "edit"])

const getStatusClass = (status) => {
  switch (status?.toUpperCase()) {
    case "EN_COURS":
      return "bg-warning text-dark"
    case "TRAITER":
      return "bg-success"
    case "REJETER":
      return "bg-danger"
    default:
      return "bg-secondary"
  }
}
</script>

<template>
  <div>
    <div v-if="!tickets?.length" class="text-center text-secondary py-5">
      <i class="bi bi-inbox display-4 d-block mb-3"></i>
      Aucun ticket pour le moment
    </div>

    <div class="row g-3">
      <div v-for="ticket in tickets" :key="ticket.id" class="col-md-6">
        <div class="card h-100 shadow-sm">
          <div class="card-body">
            <div class="d-flex justify-content-between align-items-start">
              <h5 class="card-title mb-1">{{ticket.title}}</h5>
              <span :class="['badge', getStatusClass(ticket.status)]">{{ ticket.status }}</span>
            </div>
            <p class="card-text text-truncate">{{ ticket.description }}</p>
          </div>
          <div class="card-footer d-flex justify-content-end gap-2">
            <button class="btn btn-sm btn-outline-primary" @click="$emit('edit', ticket)">
              <i class="bi bi-pencil me-1"></i> Modifier
            </button>
            <button class="btn btn-sm btn-outline-danger" @click="$emit('delete', ticket.id)">
              <i class="bi bi-trash me-1"></i> Supprimer
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>