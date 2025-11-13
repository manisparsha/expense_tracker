import { useState } from 'react'

const MonthlyReport = ({ expenses, incomes }) => {
  const [selectedMonth, setSelectedMonth] = useState(new Date().getMonth() + 1)
  const [selectedYear, setSelectedYear] = useState(new Date().getFullYear())

  // Filter data by selected month and year
  const filteredExpenses = expenses.filter(expense => {
    const expenseDate = new Date(expense.date)
    return expenseDate.getMonth() + 1 === selectedMonth && expenseDate.getFullYear() === selectedYear
  })

  const filteredIncomes = incomes.filter(income => {
    const incomeDate = new Date(income.date)
    return incomeDate.getMonth() + 1 === selectedMonth && incomeDate.getFullYear() === selectedYear
  })

  // Calculate totals
  const totalExpenses = filteredExpenses.reduce((sum, expense) => sum + expense.amount, 0)
  const totalIncomes = filteredIncomes.reduce((sum, income) => sum + income.amount, 0)
  const netBalance = totalIncomes - totalExpenses

  // Group expenses by category
  const expensesByCategory = filteredExpenses.reduce((acc, expense) => {
    if (!acc[expense.category]) {
      acc[expense.category] = 0
    }
    acc[expense.category] += expense.amount
    return acc
  }, {})

  // Generate month options
  const monthOptions = [
    { value: 1, label: 'January' },
    { value: 2, label: 'February' },
    { value: 3, label: 'March' },
    { value: 4, label: 'April' },
    { value: 5, label: 'May' },
    { value: 6, label: 'June' },
    { value: 7, label: 'July' },
    { value: 8, label: 'August' },
    { value: 9, label: 'September' },
    { value: 10, label: 'October' },
    { value: 11, label: 'November' },
    { value: 12, label: 'December' }
  ]

  // Generate year options (last 5 years)
  const currentYear = new Date().getFullYear()
  const yearOptions = Array.from({ length: 5 }, (_, i) => currentYear - i)

  return (
    <div className="summary-card">
      <h3>Monthly Report</h3>
      <div style={{ marginBottom: '20px' }}>
        <label style={{ marginRight: '10px' }}>Month: </label>
        <select 
          value={selectedMonth} 
          onChange={(e) => setSelectedMonth(parseInt(e.target.value))}
          style={{ marginRight: '20px' }}
        >
          {monthOptions.map(month => (
            <option key={month.value} value={month.value}>{month.label}</option>
          ))}
        </select>
        
        <label style={{ marginRight: '10px' }}>Year: </label>
        <select 
          value={selectedYear} 
          onChange={(e) => setSelectedYear(parseInt(e.target.value))}
        >
          {yearOptions.map(year => (
            <option key={year} value={year}>{year}</option>
          ))}
        </select>
      </div>
      
      <div style={{ display: 'flex', justifyContent: 'space-around', marginBottom: '20px' }}>
        <div>
          <h4>Total Incomes</h4>
          <p style={{ color: 'green', fontSize: '20px' }}>${totalIncomes.toFixed(2)}</p>
        </div>
        <div>
          <h4>Total Expenses</h4>
          <p style={{ color: 'red', fontSize: '20px' }}>${totalExpenses.toFixed(2)}</p>
        </div>
        <div>
          <h4>Net Balance</h4>
          <p style={{ color: netBalance >= 0 ? 'green' : 'red', fontSize: '20px' }}>
            ${netBalance.toFixed(2)}
          </p>
        </div>
      </div>
      
      <h4>Expenses by Category</h4>
      <div>
        {Object.keys(expensesByCategory).length > 0 ? (
          <ul>
            {Object.entries(expensesByCategory).map(([category, amount]) => (
              <li key={category}>
                {category}: <strong>${amount.toFixed(2)}</strong>
              </li>
            ))}
          </ul>
        ) : (
          <p>No expenses for the selected period.</p>
        )}
      </div>
    </div>
  )
}

export default MonthlyReport