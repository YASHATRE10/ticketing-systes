import { useRouter } from 'next/router';
import { useEffect } from 'react';
import { useAuth } from '../lib/auth-context';

export function Protected({ children, requireRole }: { children: React.ReactNode; requireRole?: 'ADMIN' | 'AGENT' | 'USER' }) {
  const { user, loading } = useAuth();
  const router = useRouter();

  useEffect(() => {
    if (!loading) {
      if (!user) {
        router.replace('/login');
      } else if (requireRole && user.role !== requireRole) {
        router.replace('/dashboard');
      }
    }
  }, [user, loading, router, requireRole]);

  if (!user) return null;
  if (requireRole && user.role !== requireRole) return null;
  return <>{children}</>;
}
