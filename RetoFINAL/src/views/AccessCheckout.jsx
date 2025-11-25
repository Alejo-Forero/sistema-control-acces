import React, { useState } from 'react'
import api from '../api'
import toast from 'react-hot-toast'
import { LogOut, FileText, CheckCircle } from 'lucide-react'

export default function AccessCheckout() {
    const [doc, setDoc] = useState('')
    const [loading, setLoading] = useState(false)

    async function submit(e) {
        e.preventDefault()
        setLoading(true)

        try {
            await api.post('/access/usercheckout', { employeeId: doc })
            setDoc('')
        } catch (err) {
            const errorMsg = err?.response?.data?.message || 'Error al registrar salida'
            toast.error(errorMsg)
        } finally {
            setLoading(false)
        }
    }

    return (
        <div className="card" style={{ maxWidth: 520, margin: '0 auto' }}>
            <div className="card-header">
                <h2 className="card-title">
                    <LogOut size={32} />
                    Registrar Salida
                </h2>
            </div>

            <div className="alert alert-info">
                <CheckCircle size={20} />
                Ingrese el documento del empleado para registrar su salida
            </div>

            <form onSubmit={submit}>
                <div className="form-row">
                    <label className="form-label">
                        <FileText size={16} style={{ display: 'inline', marginRight: 6 }} />
                        Documento de Identidad
                    </label>
                    <input
                        className="input"
                        value={doc}
                        onChange={e => {
                            const value = e.target.value.replace(/[^0-9]/g, '');
                            setDoc(value);
                        }}
                        placeholder="Ingrese el número de documento"
                        required
                        disabled={loading}
                        autoFocus
                        maxLength="15"
                        minLength="6"
                        pattern="\d{6,15}"
                        title="Documento debe contener solo números (6-15 dígitos)"
                        style={{ fontSize: 18, textAlign: 'center', fontWeight: 600 }}
                    />
                </div>

                <button
                    className="button btn-danger"
                    type="submit"
                    style={{ width: '100%', padding: '16px 24px', fontSize: 16 }}
                    disabled={loading}
                >
                    {loading ? (
                        <>
                            <div className="spinner" style={{ width: 16, height: 16, borderWidth: 2, margin: 0 }}></div>
                            Registrando...
                        </>
                    ) : (
                        <>
                            <LogOut size={20} />
                            Registrar Salida
                        </>
                    )}
                </button>
            </form>
        </div>
    )
}