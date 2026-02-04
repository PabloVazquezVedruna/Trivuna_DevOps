import { useState, useEffect } from 'react'
import { useParams, Link } from 'react-router-dom'
import { questionService, answerService, categoryService } from '../services/apiServices'
import './Question.css'

const Question = () => {
  const { categoryId } = useParams()
  const [question, setQuestion] = useState(null)
  const [categories, setCategories] = useState([])
  const [loading, setLoading] = useState(true)
  const [submitting, setSubmitting] = useState(false)
  const [selectedAnswer, setSelectedAnswer] = useState('')
  const [result, setResult] = useState(null)
  const [error, setError] = useState('')
  const [shuffledAnswers, setShuffledAnswers] = useState([])

  useEffect(() => {
    fetchCategories()
    fetchRandomQuestion()
  }, [categoryId])

  useEffect(() => {
    if (question) {
      const answers = [
        question.correctAnswer,
        question.incorrectAnswer1,
        question.incorrectAnswer2,
        question.incorrectAnswer3,
      ].filter(Boolean)
      
      // Shuffle using Fisher-Yates
      for (let i = answers.length - 1; i > 0; i--) {
        const j = Math.floor(Math.random() * (i + 1));
        [answers[i], answers[j]] = [answers[j], answers[i]]
      }
      setShuffledAnswers(answers)
    }
  }, [question])

  const fetchCategories = async () => {
    try {
      const response = await categoryService.getAll()
      setCategories(response.data || [])
    } catch (err) {
      console.error('Error fetching categories:', err)
    }
  }

  const fetchRandomQuestion = async () => {
    setLoading(true)
    setResult(null)
    setSelectedAnswer('')
    setError('')
    
    try {
      let response;
      if (categoryId && categoryId !== 'all') {
        response = await questionService.getByCategory(categoryId, 0, 100)
      } else {
        response = await questionService.getAll(0, 100)
      }
      
      const questions = response.data.content || response.data || []
      
      if (questions.length === 0) {
        setQuestion(null)
        setError('No hay preguntas disponibles en esta categoría')
      } else {
        // Select random question
        const randomIndex = Math.floor(Math.random() * questions.length)
        setQuestion(questions[randomIndex])
      }
    } catch (err) {
      setError('Error al cargar la pregunta')
      console.error(err)
    } finally {
      setLoading(false)
    }
  }

  const handleSubmit = async () => {
    if (!selectedAnswer || !question) return
    
    setSubmitting(true)
    try {
      await answerService.submit(question.id, selectedAnswer)
      const isCorrect = selectedAnswer === question.correctAnswer
      setResult({
        isCorrect,
        correctAnswer: question.correctAnswer,
        message: isCorrect ? '¡Correcto! +1 punto' : 'Incorrecto. La respuesta correcta era:',
      })
    } catch (err) {
      setError(err.response?.data?.message || 'Error al enviar la respuesta')
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <div className="question-page">
      <div className="question-sidebar">
        <h3>📚 Categorías</h3>
        <div className="category-list">
          <Link 
            to="/question/all" 
            className={`category-item ${!categoryId || categoryId === 'all' ? 'active' : ''}`}
          >
            Todas
          </Link>
          {categories.map(cat => (
            <Link 
              key={cat.id}
              to={`/question/${cat.id}`}
              className={`category-item ${categoryId == cat.id ? 'active' : ''}`}
            >
              {cat.name}
            </Link>
          ))}
        </div>
      </div>

      <div className="question-main">
        {loading ? (
          <div className="loading-container">
            <div className="spinner"></div>
            <p>Cargando pregunta...</p>
          </div>
        ) : error && !question ? (
          <div className="empty-state">
            <div className="empty-icon">🎉</div>
            <h3>¡Sin más preguntas!</h3>
            <p>{error}</p>
            <Link to="/ranking" className="btn-primary">
              Ver Ranking
            </Link>
          </div>
        ) : question ? (
          <div className="question-card animate-fadeIn">
            <div className="question-meta">
              <span className="question-category">
                {question.categoryName || 'General'}
              </span>
              {question.difficulty && (
                <span className={`question-difficulty ${question.difficulty.toLowerCase()}`}>
                  {question.difficulty}
                </span>
              )}
            </div>

            <h2 className="question-text">{question.questionText}</h2>

            {!result ? (
              <>
                <div className="answer-options">
                  {shuffledAnswers.map((answer, index) => (
                    <button
                      key={index}
                      className={`answer-option ${selectedAnswer === answer ? 'selected' : ''}`}
                      onClick={() => setSelectedAnswer(answer)}
                      disabled={submitting}
                    >
                      <span className="option-letter">
                        {String.fromCharCode(65 + index)}
                      </span>
                      <span className="option-text">{answer}</span>
                    </button>
                  ))}
                </div>

                <button
                  onClick={handleSubmit}
                  className="btn-primary submit-btn"
                  disabled={!selectedAnswer || submitting}
                >
                  {submitting ? 'Enviando...' : 'Enviar Respuesta'}
                </button>
              </>
            ) : (
              <div className={`result-card ${result.isCorrect ? 'success' : 'error'}`}>
                <div className="result-icon">
                  {result.isCorrect ? '🎉' : '😔'}
                </div>
                <h3>{result.message}</h3>
                {!result.isCorrect && (
                  <p className="correct-answer">{result.correctAnswer}</p>
                )}
                <button 
                  onClick={fetchRandomQuestion}
                  className="btn-primary next-btn"
                >
                  Siguiente Pregunta →
                </button>
              </div>
            )}
          </div>
        ) : null}
      </div>
    </div>
  )
}

export default Question
