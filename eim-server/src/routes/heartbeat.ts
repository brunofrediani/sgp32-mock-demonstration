import { Router } from "express";
import { euicc } from "../data/euicc";
import { broadcast } from "../websocket";


const router = Router()

router.post("/", (req, res ) => {

    try {
        
        euicc.online = true
        euicc.lastSeen = Date.now()

        euicc.status = req.body.status

        broadcast({
            type: "HEARTBEAT", 
            euicc
        })
        res.json({
            success: true
        })
    } catch {
         res.status(500).json({
            error: "internal error"
        })
    }
})

router.get("/",(req, res)=>{
    res.json({
        online: euicc.online,
        lastSeen: euicc.lastSeen
    })
})

export default router