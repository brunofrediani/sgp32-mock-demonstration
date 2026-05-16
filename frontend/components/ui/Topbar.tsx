import { DeviceStatus } from "./DeviceStatus"
import { AddProfileDialog } from "./profile/addProfileDialog"

interface Props {
  online: boolean
  activationCodes: any[]

  onDownload: (activationCode: string) => Promise<void>
}
export function Topbar({ activationCodes, onDownload, online }: Props) {
  return (
    <div className="h-16 border-b bg-white px-6 flex items-center justify-between">
      <div>
        <h1 className="text-2xl font-bold">eUICC Profiles</h1>
        <p className="text-sm text-slate-500">Device management dashboard</p>
      </div>
      <div className="flex items-center gap-4">
        <DeviceStatus online={online} />
        <AddProfileDialog
          activationCodes={activationCodes}
          onDownload={onDownload}
        />
      </div>
    </div>
  )
}
