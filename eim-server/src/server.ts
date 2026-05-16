import express from "express"
import cors from "cors"
import operationsRoute from "./routes/operations"
import pendingOperationRoute from "./routes/pendingOperations"
import operationResultRoute from "./routes/operationResult"
import activationCodesRoutes from "./routes/activationCodes"
import heartbeatRoute from "./routes/heartbeat"
import profilesRoute from "./routes/profiles"
import euiccRoute from "./routes/euicc"
import http from "http"
import { euicc } from "./data/euicc"
import { initWebSocketServer } from "./websocket"

const app = express()

app.use(cors({
origin: "*"}))
app.use(express.json())

const server = http.createServer(app)
initWebSocketServer(server)

app.use((req, res, next) => {

  console.log("REQ:", req.method, req.url)

  next()
})
app.use("/operations", operationsRoute)
app.use("/pendingOperation", pendingOperationRoute)
app.use("/operationResult", operationResultRoute)
app.use("/heartbeat", heartbeatRoute)
app.use("/profiles", profilesRoute)
app.use("/euicc", euiccRoute)
app.use(activationCodesRoutes)

setInterval(() => {
 const now = Date.now()
 const diff = now - euicc.lastSeen

 euicc.online = diff < 30000
}, 5000)

server.listen(3000, () => {
    console.log("eIM running on port 3000")
})
