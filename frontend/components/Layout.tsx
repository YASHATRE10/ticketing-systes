import Link from 'next/link';
import { useRouter } from 'next/router';
import { useAuth } from '../lib/auth-context';

const links = [
  { href: '/dashboard', label: 'Dashboard' },
  { href: '/admin', label: 'Admin Panel', role: 'ADMIN' as const }
];

export default function Layout({ children }: { children: React.ReactNode }) {
  const router = useRouter();
  const { user, logout } = useAuth();

  return (
    <div className="page">
      <aside className="sidebar">
        <h1>Ticketing</h1>
        <p style={{ color: '#cbd5e1', marginBottom: 16 }}>{user?.fullName} · {user?.role}</p>
        <nav>
          {links
            .filter(l => !l.role || l.role === user?.role)
            .map(l => (
              <Link key={l.href} href={l.href} className={`nav-item ${router.pathname === l.href ? 'active' : ''}`}>
                {l.label}
              </Link>
            ))}
        </nav>
        <button className="btn" style={{ marginTop: 20, width: '100%' }} onClick={logout}>Logout</button>
      </aside>
      <main className="content">{children}</main>
    </div>
  );
}
