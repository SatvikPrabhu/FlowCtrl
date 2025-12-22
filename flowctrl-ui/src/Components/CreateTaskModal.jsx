import api from '../api/api'

export default function CreateTaskModal({workflowId,close,refresh}){
  const submit = async (e)=>{
    e.preventDefault()
    const data = new FormData(e.target)
    await api.post(`/workflows/${workflowId}/tasks`,{
      title: data.get('title'),
      taskType: 'FILE_EXPORT',
      taskOrder: Number(data.get('order')||0),
      payload: data.get('payload')
    })
    refresh()
    close()
  }

  return (
    <div className="modal-backdrop">
      <form className="modal" onSubmit={submit}>
        <h3>Add FILE_EXPORT Task</h3>
        <div className="form-row">
          <input name="title" placeholder="Task title" className="input" required />
          <input name="order" type="number" placeholder="Order" className="input" />
          <textarea name="payload" placeholder="CSV content" rows={6} className="input" />
        </div>
        <div style={{display:'flex',justifyContent:'flex-end',gap:8,marginTop:12}}>
          <button type="button" className="btn" onClick={close}>Cancel</button>
          <button className="btn btn-success">Add</button>
        </div>
      </form>
    </div>
  )
}
import api from "../api/api";

export default function CreateTaskModal({ workflowId, close, refresh }) {
  const submit = async e => {
    e.preventDefault();
    const data = new FormData(e.target);

    await api.post(`/workflows/${workflowId}/tasks`, {
      title: data.get("title"),
      taskType: "FILE_EXPORT",
      taskOrder: Number(data.get("order")),
      payload: data.get("payload"),
    });

    refresh();
    close();
  };

  return (
    <div className="fixed inset-0 bg-black/40 flex justify-center items-center">
      <form onSubmit={submit} className="bg-white p-6 rounded space-y-4 w-96 shadow">
        <h2 className="text-xl text-gray-900">Add FILE_EXPORT Task</h2>

        <input name="title" placeholder="Task Title" className="w-full p-2 border rounded bg-gray-100" />
        <input name="order" type="number" placeholder="Task Order" className="w-full p-2 border rounded bg-gray-100" />
        <textarea name="payload" placeholder="CSV Content" className="w-full p-2 border rounded bg-gray-100" />

        <div className="flex justify-end space-x-2">
          <button type="button" onClick={close} className="text-gray-600">Cancel</button>
          <button className="bg-green-600 text-white px-4 py-1 rounded">Add</button>
        </div>
      </form>
    </div>
  );
}
