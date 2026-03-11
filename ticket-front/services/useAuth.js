import api from "./Api"

export const useAuth = () => {

  const login = async ({ email, password }) => {
    try {
      const res = await api.post("/auth/login", { email, password })
      // Stockage du token
      localStorage.setItem("token", res.data.token)
      return res.data
    } catch(err) {
      if (err.response && err.response.data && err.response.data.error) {
        throw new Error(err.response.data.error)
      }
      throw err
    }
  }

  const register = async (data) => {
    try {
      const res = await api.post("/auth/register", data)
      return res.data
    } catch(err) {
      if (err.response && err.response.data && err.response.data.error) {
        throw new Error(err.response.data.error)
      }
      throw err
    }
  }

  const logout = () => {
    localStorage.removeItem("token")
  }

  return { login, register, logout }
}