export interface Euicc {
    eid: string
    status:string
    online: boolean
    lastSeen: number
    profiles: InstalledProfile[]
}
export interface InstalledProfile {
  iccid: string
  name: string
  operator: string
  mcc: string
  mnc: string
  active: boolean
}