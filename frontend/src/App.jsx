import { useState } from 'react'
import './App.css'
import Dashboard from './components/Dashboard'
import Login from './components/Login'
import Register from './components/Register'

function App() {
  const [currentUser, setCurrentUser] = useState(null)
  const [view, setView] = useState('login') // 'login', 'register', 'dashboard'

  const handleLogin = (user) => {
    setCurrentUser(user)
    setView('dashboard')
  }

  const handleLogout = () => {
    setCurrentUser(null)
    setView('login')
  }

  const renderView = () => {
    switch (view) {
      case 'login':
        return <Login onLogin={handleLogin} onSwitchToRegister={() => setView('register')} />
      case 'register':
        return <Register onRegister={handleLogin} onSwitchToLogin={() => setView('login')} />
      case 'dashboard':
        return <Dashboard user={currentUser} onLogout={handleLogout} />
      default:
        return <Login onLogin={handleLogin} onSwitchToRegister={() => setView('register')} />
    }
  }

  return (
    <div className="App">
      <header className="App-header">
        <h1>Expense Tracker</h1>
      </header>
      <main>
        {renderView()}
      </main>
    </div>
  )
}

export default App