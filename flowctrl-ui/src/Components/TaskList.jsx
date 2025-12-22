import api from '../api/api'

export default function TaskList({tasks,workflowId,refresh}){
  const del = async (taskId)=>{
    try{await api.delete(`/workflows/${workflowId}/tasks/${taskId}`);if(refresh)refresh()}catch(e){console.error(e)}
  }

  const downloadCSV = (task)=>{
    if(!task.payload) return
    const blob = new Blob([task.payload],{type:'text/csv'})
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = `${(task.title||'export')}.csv`
    a.click()
    URL.revokeObjectURL(url)
  }

  return (
    <div style={{display:'flex',flexDirection:'column',gap:8}}>
      {(tasks||[]).map(t=> (
        <div key={t.id} className="card" style={{display:'flex',justifyContent:'space-between',alignItems:'center'}}>
          <div>
            <div style={{fontWeight:600}}>{t.title}</div>
            <div className="muted small">{t.taskType} · Order {t.taskOrder}</div>
          </div>
          <div style={{display:'flex',gap:8,alignItems:'center'}}>
            <div className="small" style={{padding:'6px 8px',borderRadius:6,background:t.taskStatus==='COMPLETED'?'#059669':t.taskStatus==='RUNNING'?'#f59e0b':'#ef4444',color:'white'}}>{t.taskStatus}</div>
            <button className="btn" onClick={()=>downloadCSV(t)}>Download</button>
            <button className="btn btn-danger" onClick={()=>del(t.id)}>Delete</button>
          </div>
        </div>
      ))}
    </div>
  )
}
import api from "../api/api";

export default function TaskList({ tasks, workflowId, refresh }) {
  const handleDelete = async (taskId) => {
    try {
      await api.delete(`/workflows/${workflowId}/tasks/${taskId}`);
      if (refresh) refresh();
    } catch (e) {
      console.error('Failed to delete task', e);
    }
  };

  return (
    <div className="mt-4 space-y-2">
      {tasks?.map((task) => (
        <div key={task.id} className="flex justify-between items-center p-3 bg-white border rounded">
          <div>
            <p className="font-medium text-gray-900">{task.title}</p>
            <p className="text-xs text-gray-500">{task.taskType} | Order {task.taskOrder}</p>
          </div>
          <div className="flex items-center space-x-3">
            <span className={`text-sm px-2 py-1 rounded text-white ${task.taskStatus === 'COMPLETED' ? 'bg-green-600' : task.taskStatus === 'RUNNING' ? 'bg-yellow-500 text-black' : 'bg-red-600'}`}>
              {task.taskStatus}
            </span>
            <button onClick={() => handleDelete(task.id)} className="text-sm text-red-600 hover:text-red-800">Delete</button>
          </div>
        </div>
      ))}
    </div>
  );
}
