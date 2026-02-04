import { Link, NavLink, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import './Navbar.css'

const Navbar = () => {
  const { user, isAuthenticated, logout } = useAuth()
  const navigate = useNavigate()

  const handleLogout = () => {
    logout()
    navigate('/login')
  }

  return (
    <nav className="navbar">
      <div className="navbar-container">
        <Link to="/" className="navbar-brand">
          <span className="brand-icon">🎯</span>
          <span className="brand-text">Trivuna</span>
        </Link>

        {isAuthenticated ? (
          <>
            <div className="navbar-links">
              <NavLink to="/" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>
                <span className="nav-icon">🏠</span>
                Inicio
              </NavLink>
              <NavLink to="/ranking" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>
                <span className="nav-icon">🏆</span>
                Ranking
              </NavLink>
              <NavLink to="/question/1" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>
                <span className="nav-icon">❓</span>
                Jugar
              </NavLink>
            </div>

            <div className="navbar-user">
              <NavLink to="/my-profile" className="user-profile">
                <img 
                  src={user?.avatarUrl || `https://ui-avatars.com/api/?name=${encodeURIComponent(user?.username || 'U')}&background=6366f1&color=fff`} 
                  alt={user?.username} 
                  className="user-avatar"
                />
                <div className="user-info">
                  <span className="user-name">{user?.username}</span>
                  <span className="user-score">⭐ {user?.score || 0} pts</span>
                </div>
              </NavLink>
              <button onClick={handleLogout} className="btn-logout">
                Salir
              </button>
            </div>
          </>
        ) : (
          <div className="navbar-auth">
            <Link to="/login" className="btn-secondary">
              Iniciar Sesión
            </Link>
            <Link to="/register" className="btn-primary">
              Registrarse
            </Link>
          </div>
        )}
      </div>
    </nav>
  )
}

export default Navbar
