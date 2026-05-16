import { useEffect, useState } from "react"

import { connectWebSocket, subscribeRealtime } from "../api/ws"

export function useHeartbeat() {
  const [online, setOnline] = useState(false)

  useEffect(() => {
    connectWebSocket()

    const unsubscribe = subscribeRealtime((data) => {
      if (data.type === "HEARTBEAT") {
        setOnline(data.euicc?.online ?? false)
      }
    })

    return () => {
      unsubscribe()
    }
  }, [])

  return online
}
