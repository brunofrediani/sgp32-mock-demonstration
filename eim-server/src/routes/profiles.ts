import { Router } from "express";
import { profiles } from "../data/profiles"

const router = Router()

router.get("/", (_, res) => {
    res.json(profiles)
})

router.post("/sync", (req, res) => {

    console.log("profiles sync:", req.body)

    try {

        const data = req.body

        if (!Array.isArray(data)) {
            return res.status(400).json({
                error: "profiles array required"
            })
        }

        profiles.length = 0

        profiles.push(...data)

        res.json({
            success: true
        })

    } catch {

        res.status(500).json({
            error: "internal error"
        })
    }
})

export default router