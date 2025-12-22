import { useEffect, useState } from 'react'
import api from '../api/api'
import WorkflowCard from '../Components/WorkflowCard'
import CreateWorkflowModal from '../Components/CreateWorkflowModal'

export default function Dashboard(){
  const [workflows,setWorkflows] = useState([])
  const [open,setOpen] = useState(false)

  const load = async ()=>{
    try{
      const res = await api.get('/workflows')
      setWorkflows(res.data)
    }catch(e){console.error('Failed to load workflows',e)}
  }

  useEffect(()=>{load()},[])

  return (
    <div>
      <div style={{display:'flex',justifyContent:'space-between',alignItems:'center',marginBottom:14}}>
        <h2 style={{margin:0}}>Workflows</h2>
        <button className="btn btn-primary" onClick={()=>setOpen(true)}>+ New Workflow</button>
      </div>

      {workflows.length===0 ? (
        <div className="muted">No workflows yet</div>
      ) : (
        <div className="grid">
          {workflows.map(w=> <WorkflowCard key={w.id} workflow={w} refresh={load} />)}
        </div>
      )}

      {open && <CreateWorkflowModal close={()=>setOpen(false)} refresh={load} />}
    </div>
  )
}
