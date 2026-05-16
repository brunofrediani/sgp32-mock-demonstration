import { Router } from "express";
import { operations } from "../data/operations";


const router = Router()

router.get("/", (req, res) => {
    try {
        const operation = operations.find( op => op.status == "PENDING")
        if (!operation) {
            return res.json(null)
        }
        
        operation.status = "RUNNING"
        operation.updatedAt = Date.now()
        res.json(operation)
        
    } catch  {
        res.status(500).json({
            error: "internal error"
        })
    }
})
export default router