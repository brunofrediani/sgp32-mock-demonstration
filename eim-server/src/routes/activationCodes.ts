import express from "express";
import path from "path";
import fs from "fs";

const router = express.Router()

router.get(
    "/activationCodes",
    async(_, res) => {
        try {
            const filePath = path.join(
                __dirname,
                "../smdp/profiles.json"
            ) 
const file = fs.readFileSync(filePath, "utf-8")

const profiles = JSON.parse(file)
const response = profiles.map((p: any) => ({
    activationCode: p.activationCode,
    name: p.profile.name,
    operator: p.profile.operator,
    mcc: p.profile.mcc,
    mnc: p.profile.mnc
})
)
    return res.json(response)
        } catch (e) {
            return res.status(500).json({
                error: "Failed to load activation codes"
            })
        }
    }
)

export default router