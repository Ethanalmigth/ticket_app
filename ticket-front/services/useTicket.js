import api from "./Api"

export const useTickets = () => {

  const getTickets = async () => {
    const res = await api.get("/tickets")
    return res.data
  }

  const createTicket = async (ticket) => {
    return await api.post("/tickets", ticket)
  }

  const updateTicket = async (id, ticket) => {
    return await api.put(`/tickets/${id}`, ticket)
  }

  const deleteTicket = async (id) => {
    return await api.delete(`/tickets/${id}`)
  }

  return { getTickets, createTicket, updateTicket, deleteTicket }
}