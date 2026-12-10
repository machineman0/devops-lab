import { useState } from 'react'

export default function App() {
  const [result, setResult] = useState('No request sent yet')

  async function callBackend() {
    try {
      const res = await fetch('/api/hello')
      if (!res.ok) {
        setResult(`Error: HTTP ${res.status}`)
        return
      }
      const data = await res.json()
      setResult(`${data.message} (host: ${data.host})`)
    } catch (err) {
      setResult(`Connection error: ${err.message}`)
    }
  }

  return (
    <main style={{ fontFamily: 'sans-serif', padding: '2rem' }}>
      <h1>devops-lab frontend</h1>
      <button onClick={callBackend}>Call backend</button>
      <p>{result}</p>
    </main>
  )
}
