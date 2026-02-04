import './AnswerCard.css'

const AnswerCard = ({ answer, showUser = true }) => {
  const isCorrect = answer.selectedAnswer === answer.question?.correctAnswer

  return (
    <div className={`answer-card ${isCorrect ? 'correct' : 'incorrect'}`}>
      <div className="answer-header">
        <span className={`answer-badge ${isCorrect ? 'success' : 'error'}`}>
          {isCorrect ? '✅ Correcta' : '❌ Incorrecta'}
        </span>
        <span className="answer-date">
          {new Date(answer.createDate).toLocaleDateString('es-ES', {
            day: 'numeric',
            month: 'short',
            year: 'numeric'
          })}
        </span>
      </div>

      {showUser && answer.user && (
        <div className="answer-user">
          <img 
            src={answer.user.avatarUrl || `https://ui-avatars.com/api/?name=${encodeURIComponent(answer.user.username || 'U')}&background=6366f1&color=fff`} 
            alt={answer.user.username}
            className="answer-user-avatar"
          />
          <span className="answer-user-name">{answer.user.username}</span>
        </div>
      )}

      <div className="answer-question">
        <h4>{answer.question?.questionText}</h4>
        <p className="answer-category">{answer.question?.categoryName}</p>
      </div>

      <div className="answer-details">
        <div className="answer-selected">
          <span className="detail-label">Tu respuesta:</span>
          <span className={`detail-value ${isCorrect ? 'text-success' : 'text-error'}`}>
            {answer.selectedAnswer}
          </span>
        </div>
        {!isCorrect && (
          <div className="answer-correct">
            <span className="detail-label">Respuesta correcta:</span>
            <span className="detail-value text-success">{answer.question?.correctAnswer}</span>
          </div>
        )}
      </div>
    </div>
  )
}

export default AnswerCard
