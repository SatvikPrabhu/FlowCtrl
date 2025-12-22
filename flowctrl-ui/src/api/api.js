import axios from 'axios'

// Use relative base so Vite dev proxy forwards to backend
export default axios.create({
  baseURL: '',
  headers: { 'Content-Type': 'application/json' }
})
