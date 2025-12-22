import api from '../api/api'

export default function CreateWorkflowModal({close,refresh}){
  const submit = async (e)=>{
    e.preventDefault()
    const data = new FormData(e.target)
    await api.post('/workflows',{
      title: data.get('title'),
      description: data.get('description')
    })
    refresh()
    close()
  }

  return (
    <div className="modal-backdrop">
      <form className="modal" onSubmit={submit}>
        <h3>Create Workflow</h3>
        <div className="form-row">
          <input name="title" placeholder="Title" className="input" required />
          <input name="description" placeholder="Description" className="input" />
        </div>
        <div style={{display:'flex',justifyContent:'flex-end',gap:8,marginTop:12}}>
          <button type="button" className="btn" onClick={close}>Cancel</button>
          <button className="btn btn-primary">Create</button>
        </div>
      </form>
    </div>
  )
}
import api from "../api/api";

export default function CreateWorkflowModal({ close, refresh }) {
  const submit = async e => {
    e.preventDefault();
    const data = new FormData(e.target);
    await api.post("/workflows", {
      title: data.get("title"),
      description: data.get("description"),
    });
    refresh();
    close();
  };

  return (
    <div className="fixed inset-0 bg-black/40 flex items-center justify-center">
      <form onSubmit={submit} className="bg-white p-6 rounded space-y-4 w-96 shadow">
        <h2 className="text-xl text-gray-900">Create Workflow</h2>
        <input name="title" placeholder="Title" className="w-full p-2 border rounded bg-gray-100" />
        <input name="description" placeholder="Description" className="w-full p-2 border rounded bg-gray-100" />
        <div className="flex justify-end space-x-2">
          <button type="button" onClick={close} className="text-gray-600">Cancel</button>
          <button className="bg-blue-600 text-white px-4 py-1 rounded">Create</button>
        </div>
      </form>
    </div>
  );
}
