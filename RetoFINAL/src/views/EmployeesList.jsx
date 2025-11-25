import React, { useEffect, useState } from 'react'
import api from '../api'
import { Link } from 'react-router-dom'
import toast from 'react-hot-toast'
import { Users, UserPlus, Edit, UserX, Mail, Phone, FileText } from 'lucide-react'

export default function EmployeesList() {
    const [emps, setEmps] = useState([])
    const [loading, setLoading] = useState(true)
    const [showConfirmModal, setShowConfirmModal] = useState(false)
    const [employeeToDisable, setEmployeeToDisable] = useState(null)

    useEffect(() => { load() }, [])

    async function load() {
        setLoading(true)
        try {
            const res = await api.get('/employee/findallemployees')
            console.log('Employee response:', res.data)

            let employees = []
            if (res.data.data && Array.isArray(res.data.data)) {
                employees = res.data.data
            } else if (Array.isArray(res.data)) {
                employees = res.data
            }

            setEmps(employees)
            toast.success(`${employees.length} empleados cargados`)
        } catch (err) {
            console.error('Error loading employees:', err)
            toast.error('No se pudieron cargar los empleados')
            setEmps([])
        } finally {
            setLoading(false)
        }
    }

    function openConfirmModal(doc, name) {
        setEmployeeToDisable({ document: doc, name })
        setShowConfirmModal(true)
    }

    function closeConfirmModal() {
        setShowConfirmModal(false)
        setEmployeeToDisable(null)
    }

    async function confirmDisable() {
        if (!employeeToDisable) return

        try {
            await api.put('/employee/disableemployee', { document: employeeToDisable.document })
            toast.success('Empleado inactivado correctamente')
            closeConfirmModal()
            load()
        } catch (e) {
            console.error('Error disabling employee:', e)
            toast.error('Error al inactivar empleado')
        }
    }

    return (
        <div className="card">
            <div className="card-header">
                <h2 className="card-title">
                    <Users size={32} />
                    Gestión de Empleados
                </h2>
                <Link to="/empleados/crear" className="button btn-primary">
                    <UserPlus size={18} />
                    Nuevo Empleado
                </Link>
            </div>

            {loading ? (
                <div className="loading">
                    <div className="spinner"></div>
                    <p>Cargando empleados...</p>
                </div>
            ) : emps.length === 0 ? (
                <div className="empty-state">
                    <div className="empty-state-icon">
                        <Users size={36} color="#9ca3af" />
                    </div>
                    <h3 className="empty-state-title">No hay empleados registrados</h3>
                    <p>Comienza agregando tu primer empleado</p>
                </div>
            ) : (
                <div className="table-container">
                    <table>
                        <thead>
                        <tr>
                            <th><FileText size={14} style={{ display: 'inline', marginRight: 6 }} />Documento</th>
                            <th>Nombre Completo</th>
                            <th><Mail size={14} style={{ display: 'inline', marginRight: 6 }} />Email</th>
                            <th><Phone size={14} style={{ display: 'inline', marginRight: 6 }} />Teléfono</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                        </thead>
                        <tbody>
                        {emps.map(e => (
                            <tr key={e.document}>
                                <td><strong>{e.document}</strong></td>
                                <td>{e.firstname} {e.lastname}</td>
                                <td>{e.email}</td>
                                <td>{e.phone || 'N/A'}</td>
                                <td>
                    <span className={`status-badge ${e.status ? 'status-active' : 'status-inactive'}`}>
                      {e.status ? 'Activo' : 'Inactivo'}
                    </span>
                                </td>
                                <td>
                                    <div className="table-actions">
                                        <Link to={"/empleados/editar/" + e.document} className="button btn-secondary">
                                            <Edit size={16} />
                                            Editar
                                        </Link>
                                        {e.status && (
                                            <button
                                                className="button btn-danger"
                                                onClick={() => openConfirmModal(e.document, `${e.firstname} ${e.lastname}`)}
                                            >
                                                <UserX size={16} />
                                                Inactivar
                                            </button>
                                        )}
                                    </div>
                                </td>
                            </tr>
                        ))}
                        </tbody>
                    </table>
                </div>
            )}

            {showConfirmModal && (
                <div className="modal-overlay" onClick={closeConfirmModal}>
                    <div className="modal-content" onClick={e => e.stopPropagation()}>
                        <div className="modal-header">
                            <UserX size={24} color="#ef4444" />
                            <h3>Confirmar Inactivación</h3>
                        </div>
                        <div className="modal-body">
                            <p>¿Está seguro de inactivar este empleado?</p>
                            {employeeToDisable && (
                                <div className="employee-info">
                                    <strong>{employeeToDisable.name}</strong>
                                    <span>Documento: {employeeToDisable.document}</span>
                                </div>
                            )}
                        </div>
                        <div className="modal-footer">
                            <button
                                className="button btn-danger"
                                onClick={confirmDisable}
                            >
                                Sí, Inactivar
                            </button>
                            <button
                                className="button btn-secondary"
                                onClick={closeConfirmModal}
                            >
                                Cancelar
                            </button>
                        </div>
                    </div>
                </div>
            )}
        </div>
    )
}