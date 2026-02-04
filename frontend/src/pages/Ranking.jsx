import { useState, useEffect } from 'react'
import { Link } from 'react-router-dom'
import { courseService } from '../services/apiServices'
import './Ranking.css'

const Ranking = () => {
  const [courses, setCourses] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    fetchCourses()
  }, [])

  const fetchCourses = async () => {
    setLoading(true)
    try {
      const response = await courseService.getAll()
      // Sort by score descending
      const sortedCourses = (response.data || []).sort((a, b) => (b.score || 0) - (a.score || 0))
      setCourses(sortedCourses)
    } catch (err) {
      setError('Error al cargar el ranking')
      console.error(err)
    } finally {
      setLoading(false)
    }
  }

  const getMedalEmoji = (position) => {
    switch (position) {
      case 0: return '🥇'
      case 1: return '🥈'
      case 2: return '🥉'
      default: return `#${position + 1}`
    }
  }

  const getPositionClass = (position) => {
    switch (position) {
      case 0: return 'gold'
      case 1: return 'silver'
      case 2: return 'bronze'
      default: return ''
    }
  }

  return (
    <div className="ranking-page">
      <div className="page-header">
        <h1>🏆 Ranking de Cursos</h1>
        <p>Los cursos más exitosos ordenados por puntuación</p>
      </div>

      {error && (
        <div className="alert alert-error">
          {error}
        </div>
      )}

      {loading ? (
        <div className="loading-container">
          <div className="spinner"></div>
          <p>Cargando ranking...</p>
        </div>
      ) : courses.length === 0 ? (
        <div className="empty-state">
          <div className="empty-icon">📊</div>
          <h3>No hay cursos registrados</h3>
          <p>Los cursos aparecerán aquí cuando se registren usuarios</p>
        </div>
      ) : (
        <div className="ranking-list animate-fadeIn">
          {courses.map((course, index) => (
            <div 
              key={course.id} 
              className={`ranking-card ${getPositionClass(index)}`}
              style={{ animationDelay: `${index * 0.1}s` }}
            >
              <div className="ranking-position">
                {getMedalEmoji(index)}
              </div>
              
              <div className="ranking-info">
                <h3>{course.name}</h3>
                <p>{course.userCount || 0} estudiantes</p>
              </div>
              
              <div className="ranking-score">
                <span className="score-value">{course.score || 0}</span>
                <span className="score-label">puntos</span>
              </div>
              
              <Link to={`/question/${course.id}`} className="ranking-play-btn">
                Jugar →
              </Link>
            </div>
          ))}
        </div>
      )}
    </div>
  )
}

export default Ranking
