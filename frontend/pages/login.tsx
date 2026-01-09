import { FormEvent, useState } from 'react';
import { useRouter } from 'next/router';
import { useAuth } from '../lib/auth-context';

export default function LoginPage() {
  const { login, loading, user } = useAuth();
  const router = useRouter();
  const [email, setEmail] = useState('user@example.com');
  const [password, setPassword] = useState('user123');
  const [error, setError] = useState('');

  if (!loading && user) {
    router.replace('/dashboard');
  }

  const onSubmit = async (e: FormEvent) => {
    e.preventDefault();
    setError('');
    try {
      await login(email, password);
      router.replace('/dashboard');
    } catch (err: any) {
      setError(err.message || 'Login failed');
    }
  };

  return (
    <div style={{ maxWidth: 420, margin: '80px auto' }}>
      <div className="card">
        <h2 style={{ marginBottom: 12 }}>Welcome back</h2>
        <p style={{ color: '#94a3b8', marginBottom: 18 }}>Use the seeded credentials or your own account.</p>
        <form className="form-row" onSubmit={onSubmit}>
          <div className="form-row">
            <label>Email</label>
            <input type="email" value={email} onChange={e => setEmail(e.target.value)} required />
          </div>
          <div className="form-row">
            <label>Password</label>
            <input type="password" value={password} onChange={e => setPassword(e.target.value)} required />
          </div>
          {error && <p style={{ color: '#f43f5e' }}>{error}</p>}
          <button className="btn" type="submit">Login</button>
        </form>
        <div style={{ marginTop: 14, color: '#94a3b8', fontSize: 14 }}>
          <p>Admin: admin@example.com / admin123</p>
          <p>Agent: agent@example.com / agent123</p>
          <p>User: user@example.com / user123</p>
        </div>
      </div>
    </div>
  );
}
