import type { Profile } from "./Profile"

export interface Devicestate {
  eid: string
  state: string
  online: boolean
  profiles: Profile[]
}
