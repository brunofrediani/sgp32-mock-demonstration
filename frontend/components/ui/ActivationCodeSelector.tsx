import { Card } from "./card"

interface ActivationCode {
  activationCode: string
  name: string
  operator: string
  mcc: string
  mncc: string
}

interface Props {
  items: ActivationCode[]
  selected: string
  onSelect: (value: string) => void
}

export function ActivationCodeSelector({ items, selected, onSelect }: Props) {
  return (
    <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
      {items.map((item) => {
        const active = selected === item.activationCode
        return (
          <Card
            key={item.activationCode}
            onClick={() => onSelect(item.activationCode)}
            className={`p-4 cursor-pointer transition-all border-2 ${
              active ? "border-blue-500" : "border-transparent"
            }`}
          >
            <div className="space-y-2">
              <div className="font-bold text-lg">{item.name}</div>
              <div>{item.operator}</div>
              <div>
                MCC/MNC: {item.mcc}/{item.mncc}
              </div>
            </div>
          </Card>
        )
      })}
    </div>
  )
}
