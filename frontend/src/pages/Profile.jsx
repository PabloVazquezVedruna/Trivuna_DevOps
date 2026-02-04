import { useState, useEffect } from 'react'
import { useParams, Link } from 'react-router-dom'
import { userService, answerService } from '../services/apiServices'
import AnswerCard from '../components/AnswerCard'
import './Profile.css'

const Profile = () => {
  const { userId } = useParams()
  const [user, setUser] = useState(null)
  const [answers, setAnswers] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    fetchUserData()
  }, [userId])

  const fetchUserData = async () => {
    setLoading(true)
    try {
        const userResponse = await userService.getById(userId)
      setUser(userResponse.data)
      
      // Fetch user's answers
      try {
        const answersResponse = await answerService.getAll(userId, 0, 50)
        setAnswers(answersResponse.data.content || answersResponse.data || [])
      } catch (err) {
        console.error('Error fetching user answers:', err)
        setAnswers([])
      }
    } catch (err) {
      setError('Error al cargar el perfil del usuario')
      console.error(err)
    } finally {
      setLoading(false)
    }
  }

  if (loading) {
    return (
      <div className="loading-container">
        <div className="spinner"></div>
        <p>Cargando perfil...</p>
      </div>
    )
  }

  if (error || !user) {
    return (
      <div className="error-container">
        <div className="error-icon">😕</div>
        <h2>Usuario no encontrado</h2>
        <p>{error}</p>
        <Link to="/" className="btn-primary">Volver al inicio</Link>
      </div>
    )
  }

  const correctAnswers = answers.filter(a => a.isCorrect).length
  const accuracy = answers.length > 0 ? Math.round((correctAnswers / answers.length) * 100) : 0

  return (
    <div className="profile-page">
      <div className="profile-header animate-fadeIn">
        <div className="profile-avatar-container">
          <img 
            src={user.avatarUrl || `https://ui-avatars.com/api/?name=${encodeURIComponent(user.username || 'U')}&background=6366f1&color=fff&size=128`}
            alt={user.username}
            className="profile-avatar"
          />
        </div>
        
        <div className="profile-info">
          <h1>{user.username}</h1>
          {(user.name || user.surname1) && (
            <p className="profile-fullname">{user.name} {user.surname1} {user.surname2}</p>
          )}
          {user.courseName && (
            <span className="profile-course">{user.courseName}</span>
          )}
        </div>

        <div className="profile-stats">
          <div className="stat-card">
            <span className="stat-value">{user.score || 0}</span>
            <span className="stat-label">Puntos</span>
          </div>
          <div className="stat-card">
            <span className="stat-value">{answers.length}</span>
            <span className="stat-label">Respuestas</span>
          </div>
          <div className="stat-card">
            <span className="stat-value">{accuracy}%</span>
            <span className="stat-label">Aciertos</span>
          </div>
        </div>
      </div>

      <div className="profile-answers">
        <h2>📝 Historial de Respuestas</h2>
        
        {answers.length === 0 ? (
          <div className="empty-state">
            <div className="empty-icon">📭</div>
            <h3>Sin respuestas aún</h3>
            <p>Este usuario todavía no ha respondido ninguna pregunta</p>
          </div>
        ) : (
          <div className="card-grid">
            {answers.map((answer) => (
              <AnswerCard key={answer.id} answer={answer} showUser={false} />
            ))}
          </div>
        )}
      </div>
    </div>
  )
}

export default Profile
