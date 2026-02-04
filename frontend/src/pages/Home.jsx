import { useState, useEffect } from 'react'
import { answerService } from '../services/apiServices'
import AnswerCard from '../components/AnswerCard'
import './Home.css'

const Home = () => {
  const [answers, setAnswers] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [page, setPage] = useState(0)
  const [totalPages, setTotalPages] = useState(0)

  useEffect(() => {
    fetchAnswers()
  }, [page])

  const fetchAnswers = async () => {
    setLoading(true)
    try {
      const response = await answerService.getAll(null, page, 12)
      setAnswers(response.data.content || response.data)
      setTotalPages(response.data.totalPages || 1)
    } catch (err) {
      setError('Error al cargar las respuestas')
      console.error(err)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="home-page">
      <div className="page-header">
        <h1>📊 Todas las Respuestas</h1>
        <p>Revisa el historial de respuestas de todos los usuarios</p>
      </div>

      {error && (
        <div className="alert alert-error">
          {error}
        </div>
      )}

      {loading ? (
        <div className="loading-container">
          <div className="spinner"></div>
          <p>Cargando respuestas...</p>
        </div>
      ) : answers.length === 0 ? (
        <div className="empty-state">
          <div className="empty-icon">📭</div>
          <h3>No hay respuestas aún</h3>
          <p>Sé el primero en responder preguntas y aparecer aquí</p>
        </div>
      ) : (
        <>
          <div className="card-grid">
            {answers.map((answer) => (
              <AnswerCard key={answer.id} answer={answer} showUser={true} />
            ))}
          </div>

          {totalPages > 1 && (
            <div className="pagination">
              <button 
                onClick={() => setPage(p => Math.max(0, p - 1))}
                disabled={page === 0}
              >
                ← Anterior
              </button>
              <span>Página {page + 1} de {totalPages}</span>
              <button 
                onClick={() => setPage(p => Math.min(totalPages - 1, p + 1))}
                disabled={page >= totalPages - 1}
              >
                Siguiente →
              </button>
            </div>
          )}
        </>
      )}
    </div>
  )
}

export default Home
