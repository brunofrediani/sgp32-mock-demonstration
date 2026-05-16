import { Router } from "express";
import { operations } from "../data/operations";
import { broadcast } from "../websocket";


const router = Router()

router.post("/", (req, res) => {
    try {

        const { operationId, success, message } = req.body
      
        const operation = operations.find(op => op.id == operationId)

        if (!operation) {
            return res.status(404).json({
                error: "operation not found"
            })
        }

        operation.status = success ? "DONE" : "ERROR"

        operation.updatedAt = Date.now()

        operation.error = message

        broadcast({
            type: "OPERATION_RESULT",
            operation
        })
        console.log("broadcast from operations.ts ", operation)

        res.json({ success: true})
    } catch{
        res.status(500).json({
            error: "internal error"
        })
    }
})

export default router