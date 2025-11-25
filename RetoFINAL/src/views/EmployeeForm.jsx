import React, { useEffect, useState } from 'react'
import api from '../api'
import { useNavigate, useParams } from 'react-router-dom'
import toast from 'react-hot-toast'
import { UserPlus, UserCog, Save, ArrowLeft, FileText, User, Mail, Phone, CheckCircle } from 'lucide-react'

export default function EmployeeForm({ editMode }) {
    const { id } = useParams()
    const nav = useNavigate()
    const [form, setForm] = useState({
        document: '',
        firstname: '',
        lastname: '',
        email: '',
        phone: '',
        status: true
    })
    const [loading, setLoading] = useState(false)
    const [initialLoading, setInitialLoading] = useState(editMode)

    useEffect(() => {
        if (editMode && id) {
            load()
        }
    }, [editMode, id])

    async function load() {
        setInitialLoading(true)
        setLoading(true)
        try {
            const res = await api.get('/employee/findallemployees')
            console.log('Response from API:', res.data)

            let employees = []
            if (res.data.data && Array.isArray(res.data.data)) {
                employees = res.data.data
            } else if (Array.isArray(res.data)) {
                employees = res.data
            }

            const emp = employees.find(x => String(x.document) === String(id))

            if (emp) {
                console.log('Employee found:', emp)
                setForm({
                    document: emp.document || '',
                    firstname: emp.firstname || '',
                    lastname: emp.lastname || '',
                    email: emp.email || '',
                    phone: emp.phone || '',
                    status: emp.status !== undefined ? emp.status : true
                })
            } else {
                console.error('Employee not found with document:', id)
                toast.error('Empleado no encontrado')
                nav('/empleados')
            }
        } catch (e) {
            console.error('Error loading employee:', e)
            toast.error('Error al cargar empleado')
        } finally {
            setLoading(false)
            setInitialLoading(false)
        }
    }

    async function submit(e) {
        e.preventDefault()
        setLoading(true)

        try {
            if (editMode) {
                await api.put('/employee/updateemployee', form)
                toast.success('Empleado actualizado correctamente')
            } else {
                await api.post('/employee/createemployee', form)
                toast.success('Empleado creado correctamente')
            }
            nav('/empleados')
        } catch (err) {
            const errorMsg = err?.response?.data?.message || 'Error al guardar empleado'
            toast.error(errorMsg)
        } finally {
            setLoading(false)
        }
    }

    return (
        <div className="card" style={{ maxWidth: 800, margin: '0 auto' }}>
            <div className="card-header">
                <h2 className="card-title">
                    {editMode ? <UserCog size={32} /> : <UserPlus size={32} />}
                    {editMode ? 'Editar Empleado' : 'Crear Nuevo Empleado'}
                </h2>
                <button className="button btn-secondary" onClick={() => nav('/empleados')}>
                    <ArrowLeft size={18} />
                    Volver
                </button>
            </div>

            {initialLoading ? (
                <div className="loading" style={{ padding: 40 }}>
                    <div className="spinner"></div>
                    <p>Cargando datos del empleado...</p>
                </div>
            ) : (
                <form onSubmit={submit}>
                    <div className="form-grid form-grid-2">
                        <div className="form-row">
                            <label className="form-label">
                                <FileText size={16} style={{ display: 'inline', marginRight: 6 }} />
                                Documento de Identidad
                            </label>
                            <input
                                className="input"
                                value={form.document}
                                onChange={e => {
                                    const value = e.target.value.replace(/[^0-9]/g, '');
                                    setForm({ ...form, document: value });
                                }}
                                placeholder="Ej: 1234567890"
                                required
                                disabled={editMode || loading}
                                maxLength="15"
                                minLength="6"
                                pattern="\d{6,15}"
                                title="Documento debe contener solo números (6-15 dígitos)"
                            />
                        </div>

                        <div className="form-row">
                            <label className="form-label">
                                <User size={16} style={{ display: 'inline', marginRight: 6 }} />
                                Nombre
                            </label>
                            <input
                                className="input"
                                value={form.firstname}
                                onChange={e => setForm({ ...form, firstname: e.target.value })}
                                placeholder="Ej: Juan"
                                required
                                disabled={loading}
                            />
                        </div>

                        <div className="form-row">
                            <label className="form-label">
                                <User size={16} style={{ display: 'inline', marginRight: 6 }} />
                                Apellidos
                            </label>
                            <input
                                className="input"
                                value={form.lastname}
                                onChange={e => setForm({ ...form, lastname: e.target.value })}
                                placeholder="Ej: Pérez García"
                                required
                                disabled={loading}
                            />
                        </div>

                        <div className="form-row">
                            <label className="form-label">
                                <Mail size={16} style={{ display: 'inline', marginRight: 6 }} />
                                Correo Electrónico
                            </label>
                            <input
                                className="input"
                                type="email"
                                value={form.email}
                                onChange={e => setForm({ ...form, email: e.target.value })}
                                placeholder="ejemplo@empresa.com"
                                required
                                disabled={loading}
                            />
                        </div>

                        <div className="form-row">
                            <label className="form-label">
                                <Phone size={16} style={{ display: 'inline', marginRight: 6 }} />
                                Teléfono
                            </label>
                            <input
                                className="input"
                                value={form.phone}
                                onChange={e => setForm({ ...form, phone: e.target.value })}
                                placeholder="Ej: +57 300 123 4567"
                                disabled={loading}
                            />
                        </div>

                        <div className="form-row">
                            <label className="form-label">
                                <CheckCircle size={16} style={{ display: 'inline', marginRight: 6 }} />
                                Estado
                            </label>
                            <div className="checkbox-wrapper">
                                <input
                                    type="checkbox"
                                    className="checkbox"
                                    checked={form.status}
                                    onChange={e => setForm({ ...form, status: e.target.checked })}
                                    disabled={loading}
                                />
                                <span>{form.status ? 'Activo' : 'Inactivo'}</span>
                            </div>
                        </div>
                    </div>

                    <div className="btn-group" style={{ marginTop: 24 }}>
                        <button
                            className="button btn-primary"
                            type="submit"
                            disabled={loading}
                        >
                            {loading ? (
                                <>
                                    <div className="spinner" style={{ width: 16, height: 16, borderWidth: 2, margin: 0 }}></div>
                                    Guardando...
                                </>
                            ) : (
                                <>
                                    <Save size={18} />
                                    {editMode ? 'Actualizar Empleado' : 'Crear Empleado'}
                                </>
                            )}
                        </button>
                        <button
                            type="button"
                            className="button btn-secondary"
                            onClick={() => nav('/empleados')}
                            disabled={loading}
                        >
                            Cancelar
                        </button>
                    </div>
                </form>
            )}
        </div>
    )
}