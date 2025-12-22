import { BrowserRouter, Routes, Route } from 'react-router-dom'
import Header from './Components/Header'
import Dashboard from './pages/DashBoard'
import WorkflowDetail from './pages/WorkflowDetail'

export default function App(){
  return (
    <BrowserRouter>
      <div className="container">
        <Header />
        <Routes>
          <Route path="/" element={<Dashboard/>} />
          <Route path="/workflows/:id" element={<WorkflowDetail/>} />
        </Routes>
      </div>
    </BrowserRouter>
  )
}
