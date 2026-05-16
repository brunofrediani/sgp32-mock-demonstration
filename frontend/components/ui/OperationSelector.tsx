import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from "./select"

interface Props {
  value: string
  onChange: (value: string) => void
}

export function OperationSelector({ value, onChange }: Props) {
  return (
    <Select value={value} onValueChange={onChange}>
      <SelectTrigger>
        <SelectValue placeholder="Operation" />
      </SelectTrigger>

      <SelectContent>
        <SelectItem value="DOWNLOAD">DOWNLOAD </SelectItem>
        <SelectItem value="SWITCH">SWITCH </SelectItem>
        <SelectItem value="DELETE">DELETE </SelectItem>
      </SelectContent>
    </Select>
  )
}
