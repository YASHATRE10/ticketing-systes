import { FormEvent, useEffect, useState } from 'react';
import Layout from '../components/Layout';
import { Protected } from '../components/Protected';
import { useAuth } from '../lib/auth-context';
import { api } from '../lib/api';

export type Ticket = {
  id: number;
  subject: string;
  description: string;
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';
  status: 'OPEN' | 'IN_PROGRESS' | 'RESOLVED' | 'CLOSED';
  ownerName: string;
  assigneeName?: string;
};

const statusBadge = (status: string) => {
  const cls = status === 'OPEN' ? 'badge open' : status === 'IN_PROGRESS' ? 'badge progress' : status === 'RESOLVED' ? 'badge resolved' : 'badge closed';
  return <span className={cls}>{status.replace('_', ' ')}</span>;
};

export default function Dashboard() {
  const { token } = useAuth();
  const [tickets, setTickets] = useState<Ticket[]>([]);
  const [subject, setSubject] = useState('');
  const [description, setDescription] = useState('');
  const [priority, setPriority] = useState<'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT'>('MEDIUM');
  const [error, setError] = useState('');
  const [statusFilter, setStatusFilter] = useState('');
  const [priorityFilter, setPriorityFilter] = useState('');
  const [search, setSearch] = useState('');

  const load = async () => {
    if (!token) return;
    const params = new URLSearchParams();
    if (statusFilter) params.append('status', statusFilter);
    if (priorityFilter) params.append('priority', priorityFilter);
    if (search) params.append('search', search);
    const path = `/tickets${params.toString() ? `?${params.toString()}` : ''}`;
    const data = await api(path, { method: 'GET' }, token);
    setTickets(data);
  };

  useEffect(() => { load(); }, [token]);
  useEffect(() => { load(); }, [statusFilter, priorityFilter]);

  const submit = async (e: FormEvent) => {
    e.preventDefault();
    setError('');
    try {
      await api('/tickets', { method: 'POST', body: JSON.stringify({ subject, description, priority }) }, token || undefined);
      setSubject('');
      setDescription('');
      setPriority('MEDIUM');
      await load();
    } catch (err: any) {
      setError(err.message);
    }
  };

  const updateStatus = async (id: number, status: string) => {
    await api(`/tickets/${id}/status`, { method: 'PUT', body: JSON.stringify({ status }) }, token || undefined);
    await load();
  };

  return (
    <Protected>
      <Layout>
        <div className="grid">
          <div className="card">
            <h2 style={{ marginBottom: 12 }}>Raise Ticket</h2>
            <form className="form-row" onSubmit={submit}>
              <div className="form-row">
                <label>Subject</label>
                <input value={subject} onChange={e => setSubject(e.target.value)} required />
              </div>
              <div className="form-row">
                <label>Description</label>
                <textarea value={description} onChange={e => setDescription(e.target.value)} rows={4} required />
              </div>
              <div className="form-row">
                <label>Priority</label>
                <select value={priority} onChange={e => setPriority(e.target.value as any)}>
                  <option value="LOW">Low</option>
                  <option value="MEDIUM">Medium</option>
                  <option value="HIGH">High</option>
                  <option value="URGENT">Urgent</option>
                </select>
              </div>
              {error && <p style={{ color: '#f43f5e' }}>{error}</p>}
              <button className="btn" type="submit">Submit Ticket</button>
            </form>
          </div>

          <div className="card">
            <h2 style={{ marginBottom: 12 }}>My Tickets</h2>
            <p style={{ color: '#94a3b8', marginBottom: 8, fontSize: 13 }}>Click a ticket to open its details and comments.</p>
            <div className="flex" style={{ marginBottom: 12 }}>
              <select value={statusFilter} onChange={e => setStatusFilter(e.target.value)}>
                <option value="">All Statuses</option>
                <option value="OPEN">Open</option>
                <option value="IN_PROGRESS">In Progress</option>
                <option value="RESOLVED">Resolved</option>
                <option value="CLOSED">Closed</option>
              </select>
              <select value={priorityFilter} onChange={e => setPriorityFilter(e.target.value)}>
                <option value="">All Priorities</option>
                <option value="LOW">Low</option>
                <option value="MEDIUM">Medium</option>
                <option value="HIGH">High</option>
                <option value="URGENT">Urgent</option>
              </select>
              <input placeholder="Search subject" value={search} onChange={e => setSearch(e.target.value)} onBlur={load} />
            </div>
            <div style={{ overflowX: 'auto' }}>
              <table className="table">
                <thead>
                  <tr>
                    <th>Subject</th>
                    <th>Priority</th>
                    <th>Status</th>
                    <th>Assignee</th>
                    <th></th>
                  </tr>
                </thead>
                <tbody>
                  {tickets.map(t => (
                    <tr key={t.id}>
                      <td>
                        <a href={`/tickets/${t.id}`} style={{ color: '#7dd3fc' }}>{t.subject}</a>
                      </td>
                      <td>{t.priority}</td>
                      <td>{statusBadge(t.status)}</td>
                      <td>{t.assigneeName || '—'}</td>
                      <td className="status-row">
                        {t.status !== 'CLOSED' && (
                          <select value={t.status} onChange={e => updateStatus(t.id, e.target.value)}>
                            <option value="OPEN">Open</option>
                            <option value="IN_PROGRESS">In Progress</option>
                            <option value="RESOLVED">Resolved</option>
                            <option value="CLOSED">Closed</option>
                          </select>
                        )}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </Layout>
    </Protected>
  );
}
