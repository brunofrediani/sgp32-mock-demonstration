import { ReactNode } from "react"

interface Props {
  children: ReactNode
}

export function ThemeProvider({ children }: Props) {
  return (
    <div className="min-h-screen bg-slate-100 text-slate-900">{children}</div>
  )
}
