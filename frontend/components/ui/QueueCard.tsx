import { Card } from "./card"

interface Props {
  operation: string
  status: string
}

export function QueueCard({ operation, status }: Props) {
  function getColor() {
    switch (status) {
      case "PENDING":
        return "bg-yellow-500"
      case "RUNNING":
        return "bg-blue-500"
      case "DONE":
        return "bg-green-500"
      case "ERROR":
        return "bg-red-500"

      default:
        return "bg-gray-400"
    }
  }
  return (
    <Card className="p-4 flex items-center justify-between">
      <div className="font-semibold">{operation}</div>
      <div className="flex items-center gap-2">
        <div className={`h-3 w-3 rounded-full ${getColor()}`} />
        <span>{status}</span>
      </div>
    </Card>
  )
}
