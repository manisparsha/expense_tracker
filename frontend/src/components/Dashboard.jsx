import { useState, useEffect } from 'react'
import ExpenseForm from './ExpenseForm'
import IncomeForm from './IncomeForm'
import ExpenseList from './ExpenseList'
import IncomeList from './IncomeList'
import SummaryChart from './SummaryChart'
import MonthlyReport from './MonthlyReport'

const Dashboard = ({ user, onLogout }) => {
  const [expenses, setExpenses] = useState([])
  const [incomes, setIncomes] = useState([])
  const [showExpenseForm, setShowExpenseForm] = useState(false)
  const [showIncomeForm, setShowIncomeForm] = useState(false)

  // Mock data for demonstration
  useEffect(() => {
    // In a real app, you would fetch this data from the backend
    const mockExpenses = [
      { id: 1, description: 'Groceries', amount: 50.00, category: 'Food', date: '2023-06-15' },
      { id: 2, description: 'Gas', amount: 40.00, category: 'Transportation', date: '2023-06-10' },
      { id: 3, description: 'Movie', amount: 25.00, category: 'Entertainment', date: '2023-06-05' }
    ]
    
    const mockIncomes = [
      { id: 1, source: 'Salary', amount: 3000.00, date: '2023-06-01' },
      { id: 2, source: 'Freelance', amount: 500.00, date: '2023-06-15' }
    ]
    
    setExpenses(mockExpenses)
    setIncomes(mockIncomes)
  }, [])

  const handleAddExpense = (expense) => {
    const newExpense = { ...expense, id: Date.now() }
    setExpenses([...expenses, newExpense])
    setShowExpenseForm(false)
  }

  const handleAddIncome = (income) => {
    const newIncome = { ...income, id: Date.now() }
    setIncomes([...incomes, newIncome])
    setShowIncomeForm(false)
  }

  const handleDeleteExpense = (id) => {
    setExpenses(expenses.filter(expense => expense.id !== id))
  }

  const handleDeleteIncome = (id) => {
    setIncomes(incomes.filter(income => income.id !== id))
  }

  return (
    <div className="container">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '20px' }}>
        <h2>Welcome, {user?.username}!</h2>
        <button onClick={onLogout} className="btn btn-secondary">
          Logout
        </button>
      </div>
      
      <div className="summary-card">
        <h3>Financial Summary</h3>
        <SummaryChart expenses={expenses} incomes={incomes} />
      </div>
      
      <div style={{ marginBottom: '20px', textAlign: 'center' }}>
        <button 
          onClick={() => setShowExpenseForm(true)} 
          className="btn btn-primary"
          style={{ marginRight: '10px' }}
        >
          Add Expense
        </button>
        <button 
          onClick={() => setShowIncomeForm(true)} 
          className="btn btn-success"
        >
          Add Income
        </button>
      </div>
      
      {showExpenseForm && (
        <div className="form-container">
          <h3>Add Expense</h3>
          <ExpenseForm 
            onSubmit={handleAddExpense} 
            onCancel={() => setShowExpenseForm(false)} 
          />
        </div>
      )}
      
      {showIncomeForm && (
        <div className="form-container">
          <h3>Add Income</h3>
          <IncomeForm 
            onSubmit={handleAddIncome} 
            onCancel={() => setShowIncomeForm(false)} 
          />
        </div>
      )}
      
      <div className="dashboard-container">
        <div>
          <h3>Expenses</h3>
          <ExpenseList expenses={expenses} onDelete={handleDeleteExpense} />
        </div>
        <div>
          <h3>Incomes</h3>
          <IncomeList incomes={incomes} onDelete={handleDeleteIncome} />
        </div>
      </div>
      
      <MonthlyReport expenses={expenses} incomes={incomes} />
    </div>
  )
}

export default Dashboard