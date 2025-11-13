const IncomeList = ({ incomes, onDelete }) => {
  const handleDelete = (id) => {
    if (window.confirm('Are you sure you want to delete this income?')) {
      onDelete(id)
    }
  }

  if (incomes.length === 0) {
    return <p>No incomes recorded yet.</p>
  }

  return (
    <div className="expense-list">
      {incomes.map(income => (
        <div key={income.id} className="income-item">
          <div>
            <strong>{income.source}</strong>
            <div><small>{income.date}</small></div>
          </div>
          <div style={{ textAlign: 'right' }}>
            <div>${income.amount.toFixed(2)}</div>
            <button 
              onClick={() => handleDelete(income.id)} 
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

export default IncomeList