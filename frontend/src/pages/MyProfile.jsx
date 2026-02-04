import { useState, useEffect } from 'react'
import axios from 'axios'
import { useAuth } from '../context/AuthContext'
import AnswerCard from '../components/AnswerCard'
import './Profile.css'
import './MyProfile.css'

const MyProfile = () => {
  const { user, updateUser } = useAuth()
  const [answers, setAnswers] = useState([])
  const [loading, setLoading] = useState(true)
  const [editing, setEditing] = useState(false)
  const [saving, setSaving] = useState(false)
  const [uploading, setUploading] = useState(false)
  const [message, setMessage] = useState({ type: '', text: '' })
  const [formData, setFormData] = useState({
    username: '',
    name: '',
    surname1: '',
    surname2: '',
    avatar: '',
  })

  // CLOUDINARY CONFIGURATION - REPLACE WITH YOUR VALUES
  const CLOUNDINARY_URL = 'https://api.cloudinary.com/v1_1/YOUR_CLOUD_NAME/image/upload'
  const UPLOAD_PRESET = 'YOUR_UPLOAD_PRESET'

  useEffect(() => {
    if (user) {
      setFormData({
        username: user.username || '',
        name: user.name || '',
        surname1: user.surname1 || '',
        surname2: user.surname2 || '',
        avatar: user.avatar || '',
      })
      fetchAnswers()
    }
  }, [user])

  const fetchAnswers = async () => {
    setLoading(true)
    try {
      const response = await answerService.getAll(user.id, 0, 50)
      setAnswers(response.data.content || response.data || [])
    } catch (err) {
      console.error('Error fetching answers:', err)
    } finally {
      setLoading(false)
    }
  }

  const handleChange = (e) => {
    const { name, value } = e.target
    setFormData(prev => ({ ...prev, [name]: value }))
  }

  const handleFileChange = async (e) => {
    const file = e.target.files[0]
    if (!file) return

    if (CLOUNDINARY_URL.includes('YOUR_CLOUD_NAME')) {
      setMessage({ type: 'error', text: 'Configura las credenciales de Cloudinary en el código' })
      return
    }

    setUploading(true)
    const data = new FormData()
    data.append('file', file)
    data.append('upload_preset', UPLOAD_PRESET)

    try {
      const response = await axios.post(CLOUNDINARY_URL, data)
      setFormData(prev => ({ ...prev, avatar: response.data.secure_url }))
      setMessage({ type: 'success', text: 'Imagen subida correctamente' })
    } catch (err) {
      console.error('Error uploading image:', err)
      setMessage({ type: 'error', text: 'Error al subir la imagen' })
    } finally {
      setUploading(false)
    }
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setSaving(true)
    setMessage({ type: '', text: '' })

    try {
      await updateUser(formData)
      setMessage({ type: 'success', text: 'Perfil actualizado correctamente' })
      setEditing(false)
    } catch (err) {
      setMessage({ 
        type: 'error', 
        text: err.response?.data?.message || 'Error al actualizar el perfil' 
      })
    } finally {
      setSaving(false)
    }
  }

  const correctAnswers = answers.filter(a => a.selectedAnswer === a.question?.correctAnswer).length
  const accuracy = answers.length > 0 ? Math.round((correctAnswers / answers.length) * 100) : 0

  return (
    <div className="profile-page my-profile-page">
      <div className="profile-header animate-fadeIn">
        <div className="profile-avatar-container">
          <img 
            src={formData.avatar || user?.avatar || `https://ui-avatars.com/api/?name=${encodeURIComponent(user?.username || 'U')}&background=6366f1&color=fff&size=128`}
            alt={user?.username}
            className="profile-avatar"
          />
          {editing && (
            <div className="avatar-upload-overlay">
              <label htmlFor="avatar-upload" className="upload-label">
                {uploading ? '...' : '📷'}
              </label>
              <input 
                id="avatar-upload" 
                type="file" 
                accept="image/*" 
                onChange={handleFileChange}
                disabled={uploading}
                style={{ display: 'none' }}
              />
            </div>
          )}
        </div>
        
        {!editing ? (
          <>
            <div className="profile-info">
              <h1>{user?.username}</h1>
              {user?.name && (
                <p className="profile-fullname">{user.name} {user.surname1} {user.surname2}</p>
              )}
              <p className="profile-email">{user?.email}</p>
              {user?.course && (
                <span className="profile-course">{user.course.name}</span>
              )}
            </div>

            <button onClick={() => setEditing(true)} className="btn-secondary edit-btn">
              ✏️ Editar Perfil
            </button>
          </>
        ) : (
          <form onSubmit={handleSubmit} className="edit-form">
            {message.text && (
              <div className={`alert alert-${message.type}`}>
                {message.text}
              </div>
            )}

            <div className="form-group">
              <label htmlFor="username">Nombre de usuario</label>
              <input
                id="username"
                name="username"
                type="text"
                value={formData.username}
                onChange={handleChange}
                required
              />
            </div>

            <div className="form-row">
              <div className="form-group">
                <label htmlFor="name">Nombre</label>
                <input
                  id="name"
                  name="name"
                  type="text"
                  value={formData.name}
                  onChange={handleChange}
                />
              </div>

              <div className="form-group">
                <label htmlFor="surname1">Primer Apellido</label>
                <input
                  id="surname1"
                  name="surname1"
                  type="text"
                  value={formData.surname1}
                  onChange={handleChange}
                />
              </div>

              <div className="form-group">
                <label htmlFor="surname2">Segundo Apellido</label>
                <input
                  id="surname2"
                  name="surname2"
                  type="text"
                  value={formData.surname2}
                  onChange={handleChange}
                />
              </div>
            </div>

            <div className="form-group">
              <label htmlFor="avatar">URL del Avatar (o sube una imagen arriba)</label>
              <input
                id="avatar"
                name="avatar"
                type="url"
                value={formData.avatar}
                onChange={handleChange}
                placeholder="https://ejemplo.com/avatar.jpg"
                disabled={uploading}
              />
            </div>

            <div className="form-actions">
              <button type="button" onClick={() => setEditing(false)} className="btn-secondary">
                Cancelar
              </button>
              <button type="submit" className="btn-primary" disabled={saving || uploading}>
                {saving ? 'Guardando...' : 'Guardar Cambios'}
              </button>
            </div>
          </form>
        )}

        <div className="profile-stats">
          <div className="stat-card">
            <span className="stat-value">{user?.score || 0}</span>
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
        <h2>📝 Mi Historial de Respuestas</h2>
        
        {loading ? (
          <div className="loading-container">
            <div className="spinner"></div>
          </div>
        ) : answers.length === 0 ? (
          <div className="empty-state">
            <div className="empty-icon">📭</div>
            <h3>Sin respuestas aún</h3>
            <p>¡Empieza a responder preguntas para ver tu historial!</p>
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

export default MyProfile
