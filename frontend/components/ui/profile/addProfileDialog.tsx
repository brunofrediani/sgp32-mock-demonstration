import { useState } from "react"
import {
  Dialog,
  DialogContent,
  DialogHeader,
  DialogTitle,
  DialogTrigger,
} from "../dialog"

import { Button } from "../button"

interface Props {
  activationCodes: any[]
  onDownload: (activationCode: string) => Promise<void>
}

export function AddProfileDialog({ activationCodes, onDownload }: Props) {
  const [open, setOpen] = useState(false)
  const [selectedActivationCode, setSelectedActivationCode] = useState("")

  async function handleDownload() {
    if (!selectedActivationCode) {
      return
    }

    try {
      await onDownload(selectedActivationCode)

      setOpen(false)

      setSelectedActivationCode("")
    } catch (e) {
      console.error(e)
    }
  }

  return (
    <Dialog open={open} onOpenChange={setOpen}>
      <DialogTrigger asChild>
        <Button>+ Profile</Button>
      </DialogTrigger>

      <DialogContent>
        <DialogHeader>
          <DialogTitle>Add Profile</DialogTitle>
        </DialogHeader>

        <div className="space-y-2">
          {activationCodes.map((item: any) => (
            <button
              key={item.activationCode}
              onClick={() => setSelectedActivationCode(item.activationCode)}
              className={`w-full rounded-xl border p-3 text-left ${
                selectedActivationCode === item.activationCode
                  ? "border-blue-500"
                  : "border-slate-200"
              }`}
            >
              <div className="font-semibold">{item.name}</div>

              <div className="text-sm text-slate-500">
                {item.activationCode}
              </div>
            </button>
          ))}
        </div>

        <Button className="w-full" onClick={handleDownload}>
          Download
        </Button>
      </DialogContent>
    </Dialog>
  )
}
