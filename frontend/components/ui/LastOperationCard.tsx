import { Badge } from "./badge"

export function LastOperationCard({ operation }: any) {
  if (!operation) {
    return null
  }
  return (
    <div className="bg-white rounded-2xl border shadow-sm p-6">
      <div className="flex items-center justify-between">
        <div>
          <h2 className="font-bold text-lg">Last Operation</h2>
          <p className="text-slate-500">{operation.operation}</p>
        </div>
        <Badge>{operation.status}</Badge>
      </div>
    </div>
  )
}
