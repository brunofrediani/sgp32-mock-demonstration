import {
  Sidebar,
  SidebarContent,
  SidebarGroup,
  SidebarGroupContent,
  SidebarGroupLabel,
  SidebarMenu,
  SidebarMenuButton,
  SidebarMenuItem,
} from "./sidebar"

import { LayoutGrid, Activity } from "lucide-react"

type Page = "profiles" | "operations"

interface Props {
  currentPage: Page
  onChangePage: (page: Page) => void
}

export function AppSidebar({ currentPage, onChangePage }: Props) {
  return (
    <Sidebar className="border-r border-slate-200">
      <SidebarContent>
        <div className="px-4 py-6">
          <h1 className="text-xl font-bold text-slate-800">eIM Dashboard</h1>

          <p className="text-sm text-slate-500">SGP.32 Mock</p>
        </div>

        <SidebarGroup>
          <SidebarGroupLabel>Navigation</SidebarGroupLabel>

          <SidebarGroupContent>
            <SidebarMenu>
              <SidebarMenuItem>
                <SidebarMenuButton
                  isActive={currentPage === "profiles"}
                  onClick={() => onChangePage("profiles")}
                >
                  <LayoutGrid className="w-4 h-4" />

                  <span>Profiles</span>
                </SidebarMenuButton>
              </SidebarMenuItem>

              <SidebarMenuItem>
                <SidebarMenuButton
                  isActive={currentPage === "operations"}
                  onClick={() => onChangePage("operations")}
                >
                  <Activity className="w-4 h-4" />

                  <span>Operations</span>
                </SidebarMenuButton>
              </SidebarMenuItem>
            </SidebarMenu>
          </SidebarGroupContent>
        </SidebarGroup>
      </SidebarContent>
    </Sidebar>
  )
}
