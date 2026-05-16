// src/pages/Dashboard.tsx

import { useEffect, useState } from "react"
import {
  getActivationCodes,
  getOperations,
  getProfiles,
  sendOperation,
} from "../api/eimApi"

import { connectWebSocket, subscribeRealtime } from "../api/ws"

import { toast } from "sonner"

import { AppSidebar } from "../../components/ui/AppSidebar"
import { LastOperationCard } from "../../components/ui/LastOperationCard"
import { Topbar } from "../../components/ui/Topbar"
import { ProfilesTable } from "../../components/ui/profile/ProfilesTable"

import { SidebarInset, SidebarProvider } from "../../components/ui/sidebar"

type Page = "profiles" | "operations"

export default function Dashboard() {
  const [page, setPage] = useState<Page>("profiles")

  const [profiles, setProfiles] = useState<any[]>([])
  const [operations, setOperations] = useState<any[]>([])
  const [activationCodes, setActivationCodes] = useState<any[]>([])

  const [selectedOperation, setSelectedOperation] = useState("SWITCH")

  const [loading, setLoading] = useState(true)
  const [deviceOnline, setDeviceOnline] = useState(false)

  useEffect(() => {
    loadAll()

    connectWebSocket()

    subscribeRealtime((data) => {
      console.log("Realtime update:", data)
      if (data.type === "HEARTBEAT") {
        setDeviceOnline(data.euicc?.online ?? false)

        return
      }
      if (data.type === "NEW_OPERATION" || data.type === "OPERATION_RESULT") {
        loadAll()
      }
    })
  }, [])

  async function loadAll() {
    try {
      setLoading(true)

      const [profilesResponse, operationsResponse, activationCodesResponse] =
        await Promise.all([
          getProfiles(),
          getOperations(),
          getActivationCodes(),
        ])

      setProfiles(profilesResponse || [])
      setOperations(operationsResponse || [])
      setActivationCodes(activationCodesResponse || [])
    } catch (e) {
      console.error(e)
      toast.error("Failed loading dashboard")
    } finally {
      setLoading(false)
    }
  }

  async function handleExecute(profile: any, operation: string) {
    try {
      await sendOperation({
        operation,
        iccid: profile.iccid,
      })

      toast.success(`${operation} sent`)

      await loadAll()
    } catch (e) {
      console.error(e)
      toast.error("Operation failed")
    }
  }

  async function handleDownload(activationCode: string) {
    try {
      await sendOperation({
        operation: "DOWNLOAD",
        activationCode,
      })

      toast.success("DOWNLOAD sent")

      await loadAll()
    } catch (e) {
      console.error(e)
      toast.error("Download failed")
    }
  }

  const lastOperation =
    operations.length > 0 ? operations[operations.length - 1] : null

  return (
    <SidebarProvider>
      <div className="flex h-screen w-screen overflow-hidden bg-slate-100">
        <AppSidebar currentPage={page} onChangePage={setPage} />

        <SidebarInset>
          <div className="flex flex-col h-screen">
            <Topbar
              online={deviceOnline}
              activationCodes={activationCodes}
              onDownload={handleDownload}
            />
            <main className="flex-1 overflow-auto p-6">
              {loading && (
                <div className="text-sm text-slate-500">
                  Loading dashboard...
                </div>
              )}

              {!loading && page === "profiles" && (
                <div className="space-y-6">
                  <ProfilesTable
                    profiles={profiles}
                    selectedOperation={selectedOperation}
                    onOperationChange={setSelectedOperation}
                    onExecute={handleExecute}
                  />

                  <LastOperationCard operation={lastOperation} />
                </div>
              )}

              {!loading && page === "operations" && (
                <div className="space-y-4">
                  <div>
                    <h1 className="text-2xl font-bold text-slate-800">
                      Operations
                    </h1>

                    <p className="text-slate-500">Latest operations queue</p>
                  </div>

                  <div className="space-y-3">
                    {operations
                      .slice()
                      .reverse()
                      .map((operation: any) => (
                        <LastOperationCard
                          key={operation.id}
                          operation={operation}
                        />
                      ))}
                  </div>
                </div>
              )}
            </main>
          </div>
        </SidebarInset>
      </div>
    </SidebarProvider>
  )
}
