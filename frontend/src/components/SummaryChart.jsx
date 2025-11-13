import { useEffect, useRef } from 'react'
import Chart from 'chart.js/auto'

const SummaryChart = ({ expenses, incomes }) => {
  const chartRef = useRef(null)
  const chartInstance = useRef(null)

  // Calculate totals
  const totalExpenses = expenses.reduce((sum, expense) => sum + expense.amount, 0)
  const totalIncomes = incomes.reduce((sum, income) => sum + income.amount, 0)
  const netBalance = totalIncomes - totalExpenses

  useEffect(() => {
    if (chartRef.current) {
      // Destroy previous chart instance if it exists
      if (chartInstance.current) {
        chartInstance.current.destroy()
      }

      // Create new chart
      const ctx = chartRef.current.getContext('2d')
      chartInstance.current = new Chart(ctx, {
        type: 'doughnut',
        data: {
          labels: ['Expenses', 'Incomes'],
          datasets: [{
            data: [totalExpenses, totalIncomes],
            backgroundColor: [
              'rgba(255, 99, 132, 0.8)',
              'rgba(54, 162, 235, 0.8)'
            ],
            borderColor: [
              'rgba(255, 99, 132, 1)',
              'rgba(54, 162, 235, 1)'
            ],
            borderWidth: 1
          }]
        },
        options: {
          responsive: true,
          plugins: {
            legend: {
              position: 'top',
            },
            title: {
              display: true,
              text: 'Expenses vs Incomes'
            }
          }
        }
      })
    }

    // Cleanup function
    return () => {
      if (chartInstance.current) {
        chartInstance.current.destroy()
      }
    }
  }, [expenses, incomes, totalExpenses, totalIncomes])

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-around', marginBottom: '20px' }}>
        <div>
          <h4>Total Incomes</h4>
          <p style={{ color: 'green', fontSize: '24px' }}>${totalIncomes.toFixed(2)}</p>
        </div>
        <div>
          <h4>Total Expenses</h4>
          <p style={{ color: 'red', fontSize: '24px' }}>${totalExpenses.toFixed(2)}</p>
        </div>
        <div>
          <h4>Net Balance</h4>
          <p style={{ color: netBalance >= 0 ? 'green' : 'red', fontSize: '24px' }}>
            ${netBalance.toFixed(2)}
          </p>
        </div>
      </div>
      <div className="chart-container">
        <canvas ref={chartRef}></canvas>
      </div>
    </div>
  )
}

export default SummaryChart