import { useState } from 'react'
import { Link } from 'react-router-dom'
import api from '../api/api'

export default function Header(){
  const [hello, setHello] = useState(null)

  const check = async ()=>{
    try{
      const res = await api.get('/hello')
      setHello(res.data)
    }catch(e){
      setHello('API unreachable')
    }
  }

  return (
    <header className="header">
      <Link to="/" style={{textDecoration:'none',color:'inherit'}}>
        <h1>FlowCtrl</h1>
      </Link>
      <div style={{display:'flex',gap:10,alignItems:'center'}}>
        <button className="btn btn-primary" onClick={check}>Check API</button>
        {hello && <span className="muted small">{hello}</span>}
      </div>
    </header>
  )
}
