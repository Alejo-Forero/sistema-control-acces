import React, { useState } from 'react'
import api from '../api'
import { saveToken } from '../utils/auth'
import { useNavigate } from 'react-router-dom'
import toast from 'react-hot-toast'
import { Lock, User, LogIn, Shield } from 'lucide-react'

export default function Login() {
    const [user, setUser] = useState('')
    const [password, setPassword] = useState('')
    const [loading, setLoading] = useState(false)
    const nav = useNavigate()

    async function submit(e) {
        e.preventDefault()
        setLoading(true)

        console.log('Attempting login with:', { userId: user })

        try {
            const res = await api.post('/login/authuser', {
                userId: parseInt(user),
                password
            })

            console.log('Login response:', res.data)

            let token = null

            if (res.data.data && res.data.data.token) {
                token = res.data.data.token
            } else if (res.data.token) {
                token = res.data.token
            }

            if (!token) {
                console.error('No token found in response:', res.data)
                throw new Error('Token no recibido del servidor')
            }

            console.log('Token received:', token.substring(0, 20) + '...')

            saveToken(token)
            toast.success('¡Bienvenido! Inicio de sesión exitoso')
            nav('/empleados')

        } catch (err) {
            console.error('Login error:', err)

            const errorMsg = err?.response?.data?.message
                || err?.response?.data?.error
                || err.message
                || 'Error en autenticación'

            toast.error(errorMsg)
        } finally {
            setLoading(false)
        }
    }

    return (
        <div className="login-container">
            <div className="login-card">
                <div className="login-header">
                    <div className="login-icon">
                        <Shield size={40} color="white" />
                    </div>
                    <h2 className="login-title">Control de Acceso</h2>
                    <p className="login-subtitle">Ingresa tus credenciales para continuar</p>
                </div>

                <form onSubmit={submit}>
                    <div className="form-row">
                        <label className="form-label">
                            <User size={16} style={{ display: 'inline', marginRight: 6 }} />
                            Usuario (ID)
                        </label>
                        <input
                            className="input"
                            type="number"
                            value={user}
                            onChange={e => setUser(e.target.value)}
                            placeholder="Ingresa tu ID"
                            required
                            disabled={loading}
                        />
                    </div>

                    <div className="form-row">
                        <label className="form-label">
                            <Lock size={16} style={{ display: 'inline', marginRight: 6 }} />
                            Contraseña
                        </label>
                        <input
                            className="input"
                            type="password"
                            value={password}
                            onChange={e => setPassword(e.target.value)}
                            placeholder="Ingresa tu contraseña"
                            required
                            disabled={loading}
                        />
                    </div>

                    <button
                        className="button btn-primary"
                        type="submit"
                        style={{ width: '100%', marginTop: 8 }}
                        disabled={loading}
                    >
                        {loading ? (
                            <>
                                <div className="spinner" style={{ width: 16, height: 16, borderWidth: 2, margin: 0 }}></div>
                                Iniciando sesión...
                            </>
                        ) : (
                            <>
                                <LogIn size={18} />
                                Iniciar sesión
                            </>
                        )}
                    </button>
                </form>
            </div>
        </div>
    )
}