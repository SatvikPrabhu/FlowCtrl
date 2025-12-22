import { useState } from 'react'
import { Link } from 'react-router-dom'
import api from '../api/api'
import TaskList from './TaskList'
import CreateTaskModal from './CreateTaskModal'

export default function WorkflowCard({workflow,refresh}){
  const [open,setOpen] = useState(false)

  const execute = async ()=>{try{await api.post(`/workflows/${workflow.id}/execute`);if(refresh)refresh()}catch(e){console.error(e)}}
  const remove = async ()=>{if(!confirm('Delete workflow?'))return;try{await api.delete(`/workflows/${workflow.id}`);if(refresh)refresh()}catch(e){console.error(e)}}

  return (
    <div className="card">
      <div style={{display:'flex',justifyContent:'space-between',alignItems:'start'}}>
        <div>
          <h3 style={{margin:0}}><Link to={`/workflows/${workflow.id}`} style={{textDecoration:'none',color:'inherit'}}>{workflow.title}</Link></h3>
          <div className="muted small">{workflow.description}</div>
          <div className="small" style={{marginTop:8}}>Status: <b>{workflow.workflowStatus}</b></div>
        </div>
        <div style={{display:'flex',flexDirection:'column',gap:8}}>
          <button className="btn btn-success" onClick={()=>setOpen(true)}>+ Task</button>
          <button className="btn btn-primary" onClick={execute}>Execute</button>
          <button className="btn btn-danger" onClick={remove}>Delete</button>
        </div>
      </div>
      <div style={{marginTop:12}}>
        <TaskList tasks={workflow.tasks} workflowId={workflow.id} refresh={refresh} />
      </div>

      {open && <CreateTaskModal workflowId={workflow.id} close={()=>setOpen(false)} refresh={refresh} />}
    </div>
  )
}
import api from "../api/api";
import TaskList from "./TaskList";
import CreateTaskModal from "./CreateTaskModal";
import { useState } from "react";
import { Link } from "react-router-dom";

export default function WorkflowCard({ workflow, refresh }) {
  const [open, setOpen] = useState(false);

  const execute = async () => {
    try {
      await api.post(`/workflows/${workflow.id}/execute`);
      if (refresh) refresh();
    } catch (e) {
      console.error('Failed to execute workflow', e);
    }
  };

  const remove = async () => {
    if (!confirm(`Delete workflow "${workflow.title}"?`)) return;
    try {
      await api.delete(`/workflows/${workflow.id}`);
      if (refresh) refresh();
    } catch (e) {
      console.error('Failed to delete workflow', e);
    }
  };

  return (
    <div className="bg-white p-5 rounded-xl border shadow-sm">

      <div className="flex justify-between">
        <div>
          <h2 className="text-xl font-semibold text-gray-900">{" "}
            <Link to={`/workflows/${workflow.id}`} className="hover:underline">{workflow.title}</Link>
          </h2>
          <p className="text-sm text-gray-600">{workflow.description}</p>
          <p className="text-xs mt-2 text-gray-700">
            Status: <b>{workflow.workflowStatus}</b>
          </p>
        </div>

        <div className="space-x-2">
          <button onClick={() => setOpen(true)} className="bg-green-600 text-white px-3 py-1 rounded">+ Task</button>
          <button onClick={execute} className="bg-blue-600 text-white px-3 py-1 rounded">Execute</button>
          <button onClick={remove} className="bg-red-600 text-white px-3 py-1 rounded">Delete</button>
        </div>
      </div>

      <div className="mt-4">
        <TaskList tasks={workflow.tasks} workflowId={workflow.id} refresh={refresh} />
      </div>

      {open && (
        <CreateTaskModal workflowId={workflow.id} close={() => setOpen(false)} refresh={refresh} />
      )}
    </div>
  );
}
