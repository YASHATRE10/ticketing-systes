import { useRouter } from 'next/router';
import { FormEvent, useEffect, useState } from 'react';
import Layout from '../../components/Layout';
import { Protected } from '../../components/Protected';
import { useAuth } from '../../lib/auth-context';
import { api } from '../../lib/api';

export default function TicketDetail() {
  const router = useRouter();
  const { id } = router.query;
  const { token } = useAuth();
  const [ticket, setTicket] = useState<any>();
  const [comments, setComments] = useState<any[]>([]);
  const [body, setBody] = useState('');
  const [rating, setRating] = useState(5);
  const [feedback, setFeedback] = useState('');

  const load = async () => {
    if (!token || !id) return;
    const numericId = Number(id);
    if (!Number.isFinite(numericId)) {
      setTicket(null);
      setComments([]);
      return;
    }
    const [t, c] = await Promise.all([
      api(`/tickets/${numericId}`, {}, token),
      api(`/tickets/${numericId}/comments`, {}, token)
    ]);
    setTicket(t);
    setComments(c);
  };

  useEffect(() => { load(); }, [token, id]);

  const addComment = async (e: FormEvent) => {
    e.preventDefault();
    await api(`/tickets/${id}/comments`, { method: 'POST', body: JSON.stringify({ body }) }, token || undefined);
    setBody('');
    await load();
  };

  const sendRating = async (e: FormEvent) => {
    e.preventDefault();
    await api(`/tickets/${id}/rating`, { method: 'POST', body: JSON.stringify({ rating, feedback }) }, token || undefined);
    await load();
  };

  if (!ticket) return null;

  return (
    <Protected>
      <Layout>
        <div className="card">
          <h2>{ticket.subject}</h2>
          <p style={{ color: '#94a3b8', marginTop: 6 }}>{ticket.description}</p>
          <div className="status-row" style={{ marginTop: 10 }}>
            <span className="badge open">{ticket.priority}</span>
            <span className="badge resolved">{ticket.status}</span>
          </div>
          <p style={{ marginTop: 8, color: '#94a3b8' }}>Owner: {ticket.ownerName} · Assignee: {ticket.assigneeName || '—'}</p>
        </div>

        <div className="grid">
          <div className="card">
            <h3 style={{ marginBottom: 10 }}>Comment Thread</h3>
            <form className="form-row" onSubmit={addComment}>
              <textarea rows={3} value={body} onChange={e => setBody(e.target.value)} required />
              <button className="btn" type="submit">Add Comment</button>
            </form>
            <div style={{ marginTop: 12, display: 'grid', gap: 10 }}>
              {comments.map(c => (
                <div key={c.id} style={{ border: '1px solid var(--border)', borderRadius: 12, padding: 10 }}>
                  <p style={{ fontWeight: 600 }}>{c.authorName}</p>
                  <p style={{ color: '#cbd5e1' }}>{c.body}</p>
                  <p style={{ color: '#94a3b8', fontSize: 12 }}>{new Date(c.createdAt).toLocaleString()}</p>
                </div>
              ))}
            </div>
          </div>

          <div className="card">
            <h3 style={{ marginBottom: 10 }}>Rate Resolution</h3>
            <form className="form-row" onSubmit={sendRating}>
              <label>Rating</label>
              <input type="number" min={1} max={5} value={rating} onChange={e => setRating(Number(e.target.value))} />
              <label>Feedback</label>
              <textarea rows={3} value={feedback} onChange={e => setFeedback(e.target.value)} />
              <button className="btn" type="submit">Submit Rating</button>
            </form>
            {ticket.rating && <p style={{ marginTop: 8 }}>Current rating: {ticket.rating} ⭐</p>}
          </div>
        </div>
      </Layout>
    </Protected>
  );
}
