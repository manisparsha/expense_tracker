import { useState } from 'react'
import axios from 'axios'

const Login = ({ onLogin, onSwitchToRegister }) => {
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState('')

  const handleSubmit = async (e) => {
    e.preventDefault()
    setError('')
    
    try {
      // In a real app, you would authenticate with the backend
      // For now, we'll simulate a successful login
      const user = { id: 1, username, email: `${username}@example.com` }
      onLogin(user)
    } catch (err) {
      setError('Invalid username or password')
    }
  }

  return (
    <div className="form-container">
      <h2>Login</h2>
      {error && <div style={{color: 'red', marginBottom: '10px'}}>{error}</div>}
      <form onSubmit={handleSubmit}>
        <div className="form-group">
          <label htmlFor="username">Username</label>
          <input
            type="text"
            id="username"
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            required
          />
        </div>
        <div className="form-group">
          <label htmlFor="password">Password</label>
          <input
            type="password"
            id="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />
        </div>
        <button type="submit" className="btn btn-primary btn-block">
          Login
        </button>
      </form>
      <button onClick={onSwitchToRegister} className="link-button">
        Don't have an account? Register here
      </button>
    </div>
  )
}

export default Login