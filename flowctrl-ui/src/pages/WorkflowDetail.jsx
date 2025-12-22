import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import api from '../api/api'
import TaskList from '../components/TaskList'
import CreateTaskModal from '../components/CreateTaskModal'

export default function WorkflowDetail(){
  const {id} = useParams()
  const navigate = useNavigate()
  const [workflow,setWorkflow] = useState(null)
  const [open,setOpen] = useState(false)

  const load = async ()=>{
    try{const res = await api.get(`/workflows/${id}`);setWorkflow(res.data)}catch(e){console.error(e)}
  }

  useEffect(()=>{load()},[id])

  const execute = async ()=>{try{await api.post(`/workflows/${id}/execute`);load()}catch(e){console.error(e)}}
  const remove = async ()=>{if(!confirm('Delete workflow?'))return;try{await api.delete(`/workflows/${id}`);navigate('/')}catch(e){console.error(e)}}

  if(!workflow) return <div className="muted">Loading...</div>

  return (
    <div>
      <div style={{display:'flex',justifyContent:'space-between',alignItems:'start',marginBottom:12}}>
        <div>
          <h2 style={{margin:0}}>{workflow.title}</h2>
          <div className="muted small">{workflow.description}</div>
        </div>
        <div style={{display:'flex',gap:8}}>
          <button className="btn btn-success" onClick={()=>setOpen(true)}>+ Task</button>
          <button className="btn btn-primary" onClick={execute}>Execute</button>
          <button className="btn btn-danger" onClick={remove}>Delete</button>
        </div>
      </div>

      <div className="card">
        <h3>Tasks</h3>
        <TaskList tasks={workflow.tasks} workflowId={workflow.id} refresh={load} />
      </div>

      {open && <CreateTaskModal workflowId={workflow.id} close={()=>setOpen(false)} refresh={load} />}
    </div>
  )
}
