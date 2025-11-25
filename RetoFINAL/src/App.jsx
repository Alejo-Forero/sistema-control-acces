import React from 'react'
import { Routes, Route, Link, Navigate, useLocation } from 'react-router-dom'
import { Toaster } from 'react-hot-toast'
import Login from './views/Login'
import EmployeesList from './views/EmployeesList'
import EmployeeForm from './views/EmployeeForm'
import AccessCheckin from './views/AccessCheckin'
import AccessCheckout from './views/AccessCheckout'
import Reports from './views/Reports'
import Alerts from './views/Alerts'
import { getToken, logout } from './utils/auth'
import { Users, LogIn, LogOut, FileText, AlertTriangle, Shield, DoorOpen } from 'lucide-react'

function PrivateRoute({ children }) {
  return getToken() ? children : <Navigate to="/login" replace />
}

function NavLink({ to, icon: Icon, children, onClick }) {
  const location = useLocation()
  const isActive = location.pathname === to || location.pathname.startsWith(to + '/')

  return (
    <Link 
      to={to} 
      className={isActive ? 'active' : ''}
      onClick={onClick}
      style={isActive ? { background: '#2563eb', color: '#fff' } : {}}
    >
      <Icon size={18} />
      {children}
    </Link>
  )
}

export default function App() {
  const location = useLocation()
  const isLoginPage = location.pathname === '/login'

  function handleLogout() {
    logout()
    window.location.href = '/login'
  }

  return (
    <>
      <Toaster
        position="top-right"
        toastOptions={{
          duration: 3000,
          style: {
            background: '#fff',
            color: '#1f2937',
            borderRadius: '12px',
            padding: '16px',
            boxShadow: '0 10px 40px rgba(0, 0, 0, 0.15)',
            fontSize: '15px',
            fontWeight: 500
          },
          success: {
            iconTheme: {
              primary: '#10b981',
              secondary: '#fff'
            }
          },
          error: {
            iconTheme: {
              primary: '#ef4444',
              secondary: '#fff'
            }
          }
        }}
      />

      {!isLoginPage && (
        <header className="header">
          <div className="header-content">
            <div>
              <div className="header-title">
                <Shield size={28} />
                Control de Acceso Peatonal
              </div>
              <div className="header-subtitle">Sistema de Gestión Administrativa</div>
            </div>
          </div>
        </header>
      )}

      {!isLoginPage && getToken() && (
        <div className="container">
          <nav>
            <NavLink to="/empleados" icon={Users}>
              Empleados
            </NavLink>
            <NavLink to="/accesos/ingreso" icon={LogIn}>
              Registro Ingreso
            </NavLink>
            <NavLink to="/accesos/salida" icon={LogOut}>
              Registro Salida
            </NavLink>
            <NavLink to="/reportes" icon={FileText}>
              Reportes
            </NavLink>
            <NavLink to="/alertas" icon={AlertTriangle}>
              Alertas
            </NavLink>
            <a href="#" onClick={handleLogout} className="nav-logout">
              <DoorOpen size={18} />
              Cerrar Sesión
            </a>
          </nav>
        </div>
      )}

      <div className={!isLoginPage ? 'container' : ''}>
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route path="/empleados" element={<PrivateRoute><EmployeesList /></PrivateRoute>} />
          <Route path="/empleados/crear" element={<PrivateRoute><EmployeeForm /></PrivateRoute>} />
          <Route path="/empleados/editar/:id" element={<PrivateRoute><EmployeeForm editMode /></PrivateRoute>} />
          <Route path="/accesos/ingreso" element={<PrivateRoute><AccessCheckin /></PrivateRoute>} />
          <Route path="/accesos/salida" element={<PrivateRoute><AccessCheckout /></PrivateRoute>} />
          <Route path="/reportes" element={<PrivateRoute><Reports /></PrivateRoute>} />
          <Route path="/alertas" element={<PrivateRoute><Alerts /></PrivateRoute>} />
          <Route path="/" element={<Navigate to="/empleados" replace />} />
        </Routes>
      </div>
    </>
  )
}