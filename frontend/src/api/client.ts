import axios from "axios"

export const api = axios.create({
  baseURL: "https://fabric-mousy-grew.ngrok-free.dev",
  headers: {
    "ngrok-skip-browser-warning": "true",
  },
})
