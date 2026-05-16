import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from "../table"

import { Badge } from "../badge"
import { Button } from "../button"
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from "../select"

export function ProfilesTable({
  profiles,
  selectedOperation,
  onOperationChange,
  onExecute,
}: any) {
  return (
    <div className="bg-white rounded-2xl border shadow-sm">
      <Table>
        <TableHeader>
          <TableRow>
            <TableHead>Status</TableHead>
            <TableHead>ICCID</TableHead>
            <TableHead>Profile</TableHead>
            <TableHead>Operator</TableHead>
            <TableHead>MCC/MNC</TableHead>
            <TableHead>Actions</TableHead>
          </TableRow>
        </TableHeader>
        <TableBody>
          {profiles.map((profile: any) => (
            <TableRow key={profile.iccid}>
              <TableCell>
                <Badge className={profile.active ? "bg-green-500" : ""}>
                  {profile.active ? "ACTIVE" : "DOWNLOADED"}
                </Badge>
              </TableCell>
              <TableCell> {profile.iccid} </TableCell>
              <TableCell> {profile.name} </TableCell>
              <TableCell> {profile.operator} </TableCell>
              <TableCell>
                {" "}
                {profile.mcc}/{profile.mnc}{" "}
              </TableCell>
              <TableCell>
                <div className="flex gap-2">
                  <Select
                    value={selectedOperation}
                    onValueChange={onOperationChange}
                  >
                    <SelectTrigger className="w-40">
                      <SelectValue />
                    </SelectTrigger>
                    <SelectContent>
                      <SelectItem value="SWITCH"> SWITCH</SelectItem>
                      <SelectItem value="DELETE"> DELETE</SelectItem>
                    </SelectContent>
                  </Select>
                  <Button onClick={() => onExecute(profile, selectedOperation)}>
                    Execute
                  </Button>
                </div>
              </TableCell>
            </TableRow>
          ))}
        </TableBody>
      </Table>
    </div>
  )
}
