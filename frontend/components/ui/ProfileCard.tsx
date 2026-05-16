import type { Profile } from "../../src/types/Profile"
import { Card } from "./card"

interface Props {
  profile: Profile
}

export function ProfileCard({ profile }: Props) {
  return (
    <Card className="p-4 space-y-2">
      <div className="flex items-center justify-between">
        <h2 className="font-bold text-lg">{profile.name}</h2>
        {profile.active && (
          <span className="text-green-500 font-bold">ACTIVE</span>
        )}
      </div>
      <div>ICCID:{profile.iccid}</div>
      <div>Operator:{profile.operator}</div>
      <div>
        MCC/MNC:{profile.mcc}/{profile.mnc}
      </div>
    </Card>
  )
}
