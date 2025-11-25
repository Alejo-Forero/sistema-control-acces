import React, { useState } from 'react'
import api from '../api'
import toast from 'react-hot-toast'
import { FileText, Calendar, User, Search, Clock, LogIn, LogOut } from 'lucide-react'

export default function Reports() {
    const [date, setDate] = useState('')
    const [doc, setDoc] = useState('')
    const [start, setStart] = useState('')
    const [end, setEnd] = useState('')
    const [results, setResults] = useState([])
    const [loading, setLoading] = useState(false)
    const [reportType, setReportType] = useState('')

    async function byDate(e) {
        e.preventDefault()
        setLoading(true)
        setReportType('date')

        try {
            const res = await api.get('/access/allemployeesbydate', { params: { date } })
            console.log('Report by date response:', res.data)

            let reportData = []
            if (res.data.data && Array.isArray(res.data.data)) {
                reportData = res.data.data
            } else if (Array.isArray(res.data)) {
                reportData = res.data
            }

            setResults(reportData)
            toast.success(`Reporte generado: ${reportData.length} registros encontrados`)
        } catch (err) {
            console.error('Error generating report:', err)
            toast.error('Error al generar reporte por fecha')
            setResults([])
        } finally {
            setLoading(false)
        }
    }

    async function byEmployee(e) {
        e.preventDefault()
        setLoading(true)
        setReportType('employee')

        try {
            const res = await api.get('/access/employeebydates', {
                params: { document: doc, startDate: start, endDate: end }
            })
            console.log('Report by employee response:', res.data)

            let reportData = []
            if (res.data.data) {
                const summary = res.data.data
                reportData = summary.accessReports || []
            } else if (res.data.accessReports) {
                reportData = res.data.accessReports
            } else if (Array.isArray(res.data)) {
                reportData = res.data
            }

            setResults(reportData)
            toast.success(`Reporte generado: ${reportData.length} registros encontrados`)
        } catch (err) {
            console.error('Error generating report:', err)
            toast.error('Error al generar reporte por empleado')
            setResults([])
        } finally {
            setLoading(false)
        }
    }

    return (
        <div className="card">
            <div className="card-header">
                <h2 className="card-title">
                    <FileText size={32} />
                    Reportes de Acceso
                </h2>
            </div>

            <div className="reports-grid">
                <div className="report-card">
                    <h4>
                        <Calendar size={20} />
                        Reporte por Fecha
                    </h4>
                    <form onSubmit={byDate}>
                        <div className="form-row">
                            <label className="form-label">Seleccione la fecha</label>
                            <input
                                className="input"
                                type="date"
                                value={date}
                                onChange={e => setDate(e.target.value)}
                                required
                                disabled={loading}
                            />
                        </div>
                        <button className="button btn-primary" type="submit" disabled={loading} style={{ width: '100%' }}>
                            <Search size={18} />
                            Generar Reporte
                        </button>
                    </form>
                </div>

                <div className="report-card">
                    <h4>
                        <User size={20} />
                        Reporte por Empleado
                    </h4>
                    <form onSubmit={byEmployee}>
                        <div className="form-row">
                            <label className="form-label">Documento del empleado</label>
                            <input
                                className="input"
                                value={doc}
                                onChange={e => setDoc(e.target.value)}
                                placeholder="Número de documento"
                                required
                                disabled={loading}
                            />
                        </div>
                        <div className="form-row">
                            <label className="form-label">Fecha de inicio</label>
                            <input
                                className="input"
                                type="date"
                                value={start}
                                onChange={e => setStart(e.target.value)}
                                required
                                disabled={loading}
                            />
                        </div>
                        <div className="form-row">
                            <label className="form-label">Fecha de fin</label>
                            <input
                                className="input"
                                type="date"
                                value={end}
                                onChange={e => setEnd(e.target.value)}
                                required
                                disabled={loading}
                            />
                        </div>
                        <button className="button btn-primary" type="submit" disabled={loading} style={{ width: '100%' }}>
                            <Search size={18} />
                            Generar Reporte
                        </button>
                    </form>
                </div>
            </div>

            {loading ? (
                <div className="loading">
                    <div className="spinner"></div>
                    <p>Generando reporte...</p>
                </div>
            ) : results.length > 0 ? (
                <div style={{ marginTop: 32 }}>
                    <div style={{ marginBottom: 16, padding: 16, background: '#f9fafb', borderRadius: 12 }}>
                        <strong>Resultados: </strong>{results.length} registro(s) encontrado(s)
                    </div>
                    <div className="table-container">
                        <table>
                            <thead>
                            <tr>
                                <th><User size={14} style={{ display: 'inline', marginRight: 6 }} />Documento</th>
                                <th><LogIn size={14} style={{ display: 'inline', marginRight: 6 }} />Entrada</th>
                                <th><LogOut size={14} style={{ display: 'inline', marginRight: 6 }} />Salida</th>
                                <th><Clock size={14} style={{ display: 'inline', marginRight: 6 }} />Duración</th>
                            </tr>
                            </thead>
                            <tbody>
                            {results.map((r, i) => (
                                <tr key={i}>
                                    <td><strong>{r.employeeId || r.document}</strong></td>
                                    <td>{r.checkInTime || r.entry || r.accessdatetime || 'N/A'}</td>
                                    <td>
                                        {r.checkOutTime || r.exit || r.exitdatetime ||
                                            <span style={{ color: '#f59e0b' }}>Pendiente</span>}
                                    </td>
                                    <td>{r.duration || 'N/A'}</td>
                                </tr>
                            ))}
                            </tbody>
                        </table>
                    </div>
                </div>
            ) : reportType && (
                <div className="empty-state">
                    <div className="empty-state-icon">
                        <FileText size={36} color="#9ca3af" />
                    </div>
                    <h3 className="empty-state-title">No se encontraron registros</h3>
                    <p>Intenta con otros criterios de búsqueda</p>
                </div>
            )}
        </div>
    )
}