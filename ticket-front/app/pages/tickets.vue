<script setup>
import { ref, onMounted } from "vue"
import TicketForm from "../../components/TicketForm.vue"
import TicketList from "../../components/TicketList.vue"
import { useTickets } from "../../services/useTicket"

const tickets = ref([])
const ticketToEdit = ref(null) // ✅ Ticket sélectionné pour édition

const { getTickets, createTicket, deleteTicket, updateTicket } = useTickets()

const loadTickets = async () => {
  tickets.value = await getTickets()
}

const handleCreate = async (ticket) => {
  await createTicket(ticket)
  loadTickets()
}

const handleDelete = async (id) => {
  await deleteTicket(id)
  loadTickets()
}

// Nouvelle fonction pour gérer l'édition
const handleEdit = (ticket) => {
  ticketToEdit.value = ticket
}

const handleUpdate = async (ticket) => {
  await updateTicket(ticket.id, ticket)
  ticketToEdit.value = null
  loadTickets()
}

onMounted(loadTickets)
</script>

<template>
  <div class="min-vh-100 bg-dark text-white py-5">
    <div class="container">
      <div class="row justify-content-center">
        <div class="col-md-7">

          <div class="text-center mb-5">
            <i class="bi bi-headset display-4 text-primary"></i>
            <h1 class="fw-bold mt-2">Mes Tickets</h1>
            <p class="text-secondary">Gérez vos demandes de support</p>
          </div>

          <TicketForm :ticketToEdit="ticketToEdit" 
                      @create="handleCreate" 
                      @update="handleUpdate" />
          <TicketList :tickets="tickets" 
                      @delete="handleDelete" 
                      @edit="handleEdit" />
        </div>
      </div>
    </div>
  </div>
</template>