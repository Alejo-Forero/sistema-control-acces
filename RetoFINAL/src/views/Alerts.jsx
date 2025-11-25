import React, { useEffect, useState } from 'react'
import api from '../api'
import toast from 'react-hot-toast'
import { AlertTriangle, Clock, FileText, Hash, RefreshCw } from 'lucide-react'

export default function Alerts() {
    const [alerts, setAlerts] = useState([])
    const [loading, setLoading] = useState(true)

    useEffect(() => { load() }, [])

    async function load() {
        setLoading(true)
        try {
            const res = await api.get('/alert')
            console.log('Alerts response:', res.data)

            let alertsData = []
            if (res.data.data && Array.isArray(res.data.data)) {
                alertsData = res.data.data
            } else if (Array.isArray(res.data)) {
                alertsData = res.data
            }

            setAlerts(alertsData)
            toast.success(`${alertsData.length} alertas cargadas`)
        } catch (e) {
            console.error('Error loading alerts:', e)
            toast.error('Error al cargar alertas')
            setAlerts([])
        } finally {
            setLoading(false)
        }
    }

    function getAlertColor(code) {
        const codeNum = parseInt(code)
        if (codeNum >= 400 && codeNum < 500) return '#f59e0b'
        if (codeNum >= 500) return '#ef4444'
        return '#2563eb'
    }

    return (
        <div className="card">
            <div className="card-header">
                <h2 className="card-title">
                    <AlertTriangle size={32} />
                    Alertas del Sistema
                </h2>
                <button className="button btn-secondary" onClick={load} disabled={loading}>
                    <RefreshCw size={18} />
                    Actualizar
                </button>
            </div>

            {loading ? (
                <div className="loading">
                    <div className="spinner"></div>
                    <p>Cargando alertas...</p>
                </div>
            ) : alerts.length === 0 ? (
                <div className="empty-state">
                    <div className="empty-state-icon">
                        <AlertTriangle size={36} color="#9ca3af" />
                    </div>
                    <h3 className="empty-state-title">No hay alertas registradas</h3>
                    <p>El sistema está funcionando correctamente</p>
                </div>
            ) : (
                <div className="table-container">
                    <table>
                        <thead>
                        <tr>
                            <th><Hash size={14} style={{ display: 'inline', marginRight: 6 }} />ID</th>
                            <th><Clock size={14} style={{ display: 'inline', marginRight: 6 }} />Fecha y Hora</th>
                            <th><FileText size={14} style={{ display: 'inline', marginRight: 6 }} />Descripción</th>
                            <th>Código</th>
                        </tr>
                        </thead>
                        <tbody>
                        {alerts.map(a => {
                            const alertId = a.ID || a.id
                            const timestamp = a.Timestamp || a.timestamp
                            const description = a.Description || a.description
                            const code = a.Code || a.code

                            return (
                                <tr key={alertId}>
                                    <td><strong>#{alertId}</strong></td>
                                    <td>{timestamp}</td>
                                    <td>{description}</td>
                                    <td>
                      <span
                          style={{
                              padding: '6px 12px',
                              borderRadius: '8px',
                              fontWeight: 600,
                              fontSize: 13,
                              background: getAlertColor(code) + '20',
                              color: getAlertColor(code),
                              display: 'inline-block'
                          }}
                      >
                        {code}
                      </span>
                                    </td>
                                </tr>
                            )
                        })}
                        </tbody>
                    </table>
                </div>
            )}
        </div>
    )
}
