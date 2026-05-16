import "./App.css"
import Dashboard from "./pages/Dashboard"
import { ThemeProvider } from "../components/providers/ThemeProvider"
import { Toaster } from "../components/ui/sonner"
import { SidebarProvider } from "../components/ui/sidebar"

function App() {
  return (
    <ThemeProvider>
      <SidebarProvider>
        <Dashboard />
        <Toaster richColors position="top-right" />
      </SidebarProvider>
    </ThemeProvider>
  )
}

export default App
