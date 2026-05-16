import { Router } from "express"
import { operations } from "../data/operations"
import { broadcast } from "../websocket"
import crypto from "crypto"
import fs from "fs"
import { Operation } from "../models/operation"
import path from "path"

const router = Router()

router.post("/", (req,res) => {

    try {
        const{ operation, activationCode, iccid} = req.body

        if (!operation) {
            return res.status(400).json({
                error: "operation required"
            })
        }

        let resolvedProfile = undefined

        if(operation === "DOWNLOAD") {
           if(!activationCode){
            return res.status(400).json({
                error: "activationCode required"
            })
           }     
        

        const jsonPath = path.join( __dirname, "../smdp/profiles.json")

        const raw = fs.readFileSync(jsonPath, "utf-8")

        const profiles = JSON.parse(raw)

        const match = profiles.find( (p: any) => 
            p.activationCode === activationCode
        )
        
        console.log("match recebido:", match)


        if(!match?.profile){
          return res.status(404).json({
                error: "activation code not found"
            })
        }
        resolvedProfile = match.profile

    }
        const newOperation: Operation = {
            id: crypto.randomUUID(),
            operation: operation as |"DOWNLOAD"|"SWITCH"|"DELETE",
            activationCode,
            iccid,
            profile: resolvedProfile,
            status: "PENDING",
            createdAt: Date.now(),
            updatedAt: Date.now()
        }
        operations.push(newOperation)

        broadcast({
            type: "NEW_OPERATION",
            operation: newOperation
        })
        console.log("broadcast from operations.ts ",newOperation)
        res.json(newOperation)
    } catch(e){
        console.error(e)
        res.status(500).json({
            error: "internal error"
        })
    }
 })

 router.get("/", (_, res) => {
    res.json(operations)
 })

 export default router
