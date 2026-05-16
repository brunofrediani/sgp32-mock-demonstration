import { Badge } from "./badge"
interface Props {
  online: boolean
}

export function DeviceStatus({ online }: Props) {
  return (
    <div className="flex items-center gap-2">
      <div
        className={`h-3 w-3 rounded-full 
          ${online ? "bg-green-500" : "bg-gray-400"}`}
      />
      <Badge>{online ? "ONLINE" : "OFFLINE"}</Badge>
    </div>
  )
}
