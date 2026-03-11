<script setup>
import { ref, watch } from "vue"

const emit = defineEmits(["create", "update"])
const props = defineProps({
  ticketToEdit: Object
})

const title = ref("")
const description = ref("")
const isEditing = ref(false)
const editingId = ref(null)
const status = ref("EN_COURS")

// Si un ticket est passé pour édition, remplir le formulaire
watch(
  () => props.ticketToEdit,
  (ticket) => {
    if (ticket) {
      title.value = ticket.title
      description.value = ticket.description
      status.value = ticket.status
      editingId.value = ticket.id
      isEditing.value = true
    } else {
      title.value = ""
      description.value = ""
      editingId.value = null
      status.value = "EN_COURS"
      isEditing.value = false
      
    }
  },
  { immediate: true }
)

const submit = () => {
  if (!title.value.trim()) return

  if (isEditing.value) {
    emit("update", {
      id: editingId.value,
      title: title.value,
      status: status.value,
      description: description.value
    })
  } else {
    emit("create", { title: title.value, status: status.value, description: description.value })
  }

  // Reset form
  title.value = ""
  description.value = ""
  isEditing.value = false
  editingId.value = null
}
</script>

<template>
  <div class="card shadow-lg mb-4">
    <div class="card-body p-4">
      <h5 class="fw-semibold mb-4">
        <i :class="isEditing ? 'bi-pencil text-warning' : 'bi-plus-circle text-primary' " class="me-2"></i>
        {{ isEditing ? "Modifier le ticket" : "Nouveau ticket" }}
      </h5>

      <div class="mb-3">
        <label class="form-label text-muted">Titre</label>
        <div class="input-group">
          <span class="input-group-text"><i class="bi bi-tag"></i></span>
          <input v-model="title" type="text" class="form-control" placeholder="Titre du ticket" required />
        </div>
      </div>

      <div class="mb-4">
        <label class="form-label text-muted">Description</label>
        <textarea v-model="description" class="form-control" rows="3" placeholder="Décrivez votre problème..."></textarea>
      </div>

      <div class="d-grid">
        <button class="btn" 
          :class="isEditing ? 'btn-warning' : 'btn-primary'" 
          :disabled="!title.trim()" 
          @click="submit">
          <i :class="isEditing ? 'bi-pencil me-2' : 'bi-send me-2'"></i>
          {{ isEditing ? "Mettre à jour" : "Créer le ticket" }}
        </button>
      </div>
    </div>
  </div>
</template>