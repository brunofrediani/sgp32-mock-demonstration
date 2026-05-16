import { WebSocketServer} from "ws"

let wss:WebSocketServer

export function initWebSocketServer(server: any){
    wss = new WebSocketServer({
        server,
        path: "/ws"
    })
    wss.on(
        "connection",
        (ws) => {
            console.log("WS connected")
        }
    )
}

export function broadcast ( data: any) {

    if(!wss) return

    wss.clients.forEach((client: any) => {

        if(client.readyState === 1){
        client.send(JSON.stringify(data))

        }
    })
}