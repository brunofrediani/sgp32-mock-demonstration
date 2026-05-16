import { Router } from "express";
import { euicc } from "../data/euicc";

const router = Router()

router.get("/", (_, res ) => {
    res.json(euicc)
})

export default router