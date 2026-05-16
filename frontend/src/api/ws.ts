// src/api/ws.ts

let socket: WebSocket | null = null

type Listener = (data: any) => void

let listeners: Listener[] = []

let reconnectTimeout: number | null = null

export function subscribeRealtime(callback: Listener) {
  listeners.push(callback)

  return () => {
    listeners = listeners.filter((cb) => cb !== callback)
  }
}

export function connectWebSocket() {
  if (
    socket &&
    (socket.readyState === WebSocket.OPEN ||
      socket.readyState === WebSocket.CONNECTING)
  ) {
    return
  }

  socket = new WebSocket("wss://fabric-mousy-grew.ngrok-free.dev/ws")

  socket.onopen = () => {
    console.log("WS connected")
  }

  socket.onmessage = (event) => {
    try {
      const data = JSON.parse(event.data)

      console.log("WS message:", data)

      listeners.forEach((callback) => {
        callback(data)
      })
    } catch (e) {
      console.error("Failed parsing websocket message", e)
    }
  }

  socket.onerror = (event) => {
    console.error("WS error:", event)
  }

  socket.onclose = () => {
    console.log("WS disconnected")

    reconnect()
  }
}

function reconnect() {
  if (reconnectTimeout) {
    window.clearTimeout(reconnectTimeout)
  }

  reconnectTimeout = window.setTimeout(() => {
    console.log("Reconnecting websocket...")

    connectWebSocket()
  }, 3000)
}
