import { api } from "./client"

export async function getProfiles() {
  const response = await api.get("/profiles")
  return response.data
}

export async function getDeviceState() {
  const response = await api.get("/device")
  return response.data
}

export async function sendOperation(payload: {
  operation: string
  activationCode?: string
  iccid?: string
}) {
  const response = await api.post("/operations", payload)
  return response.data
}

export async function heartbeat() {
  const response = await api.get("/heartbeat")
  return response.data
}

export async function getOperations() {
  const response = await api.get("/operations")
  return response.data
}

export async function getActivationCodes() {
  const response = await api.get("/activationCodes")

  return response.data
}
