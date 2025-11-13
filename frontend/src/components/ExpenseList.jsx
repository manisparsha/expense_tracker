const ExpenseList = ({ expenses, onDelete }) => {
  const handleDelete = (id) => {
    if (window.confirm('Are you sure you want to delete this expense?')) {
      onDelete(id)
    }
  }

  if (expenses.length === 0) {
    return <p>No expenses recorded yet.</p>
  }

  return (
    <div className="expense-list">
      {expenses.map(expense => (
        <div key={expense.id} className="expense-item">
          <div>
            <strong>{expense.description}</strong>
            <div><small>{expense.category}</small></div>
            <div><small>{expense.date}</small></div>
          </div>
          <div style={{ textAlign: 'right' }}>
            <div>${expense.amount.toFixed(2)}</div>
            <button 
              onClick={() => handleDelete(expense.id)} 
              className="btn btn-danger"
              style={{ marginTop: '5px', padding: '2px 8px', fontSize: '12px' }}
            >
              Delete
            </button>
          </div>
        </div>
      ))}
    </div>
  )
}

export default ExpenseList