import { Profile } from "./profile"

export interface Operation {
    id: string

    operation:
    | "DOWNLOAD"
    | "SWITCH"
    | "DELETE"

    activationCode?: string

    iccid?: string

    profile?: Profile

    status:
    | "PENDING"
    | "RUNNING"
    | "DONE"
    | "ERROR"

    createdAt: number
    updatedAt: number
    error?:string
}