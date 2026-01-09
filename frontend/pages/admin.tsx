import { FormEvent, useEffect, useState } from 'react';
import Layout from '../components/Layout';
import { Protected } from '../components/Protected';
import { useAuth } from '../lib/auth-context';
import { api } from '../lib/api';

export default function AdminPage() {
  const { token } = useAuth();
  const [users, setUsers] = useState<any[]>([]);
  const [tickets, setTickets] = useState<any[]>([]);
  const [form, setForm] = useState({ email: '', password: '', fullName: '', role: 'USER' });
  const [error, setError] = useState('');

  const load = async () => {
    if (!token) return;
    const [u, t] = await Promise.all([
      api('/users', {}, token),
      api('/tickets', {}, token)
    ]);
    setUsers(u);
    setTickets(t);
  };

  useEffect(() => { load(); }, [token]);

  const createUser = async (e: FormEvent) => {
    e.preventDefault();
    setError('');
    try {
      await api('/users', { method: 'POST', body: JSON.stringify(form) }, token || undefined);
      setForm({ email: '', password: '', fullName: '', role: 'USER' });
      await load();
    } catch (err: any) {
      setError(err.message);
    }
  };

  const assign = async (ticketId: number, assigneeId: number) => {
    await api(`/tickets/${ticketId}/assign`, { method: 'PUT', body: JSON.stringify({ assigneeId }) }, token || undefined);
    await load();
  };

  return (
    <Protected requireRole="ADMIN">
      <Layout>
        <div className="card">
          <h2 style={{ marginBottom: 12 }}>User Management</h2>
          <form className="grid" style={{ marginBottom: 16 }} onSubmit={createUser}>
            <div className="form-row">
              <label>Email</label>
              <input value={form.email} onChange={e => setForm({ ...form, email: e.target.value })} required />
            </div>
            <div className="form-row">
              <label>Password</label>
              <input value={form.password} onChange={e => setForm({ ...form, password: e.target.value })} required />
            </div>
            <div className="form-row">
              <label>Full name</label>
              <input value={form.fullName} onChange={e => setForm({ ...form, fullName: e.target.value })} required />
            </div>
            <div className="form-row">
              <label>Role</label>
              <select value={form.role} onChange={e => setForm({ ...form, role: e.target.value })}>
                <option value="ADMIN">Admin</option>
                <option value="AGENT">Agent</option>
                <option value="USER">User</option>
              </select>
            </div>
            <div className="form-row" style={{ alignSelf: 'end' }}>
              <button className="btn" type="submit">Add User</button>
            </div>
          </form>
          {error && <p style={{ color: '#f43f5e' }}>{error}</p>}
          <table className="table">
            <thead><tr><th>Name</th><th>Email</th><th>Role</th></tr></thead>
            <tbody>
              {users.map(u => (
                <tr key={u.id}><td>{u.fullName}</td><td>{u.email}</td><td>{u.role}</td></tr>
              ))}
            </tbody>
          </table>
        </div>

        <div className="card">
          <h2 style={{ marginBottom: 12 }}>All Tickets</h2>
          <div style={{ overflowX: 'auto' }}>
            <table className="table">
              <thead><tr><th>Subject</th><th>Owner</th><th>Assignee</th><th>Status</th><th>Assign</th></tr></thead>
              <tbody>
                {tickets.map(t => (
                  <tr key={t.id}>
                    <td>{t.subject}</td>
                    <td>{t.ownerName}</td>
                    <td>{t.assigneeName || '—'}</td>
                    <td>{t.status}</td>
                    <td>
                      <select value={t.assigneeId || ''} onChange={e => assign(t.id, Number(e.target.value))}>
                        <option value="">Select agent</option>
                        {users.filter(u => u.role !== 'USER').map(u => (
                          <option key={u.id} value={u.id}>{u.fullName}</option>
                        ))}
                      </select>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      </Layout>
    </Protected>
  );
}
