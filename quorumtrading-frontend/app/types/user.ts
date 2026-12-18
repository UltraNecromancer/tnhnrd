// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
export interface User {
  id: string;
  email: string;
  displayName: string | null;
  avatarUrl: string | null;
  role: 'USER' | 'ADMIN';
  providers: string[];
  createdAt: string;
  lastLoginAt: string | null;
  welcomeBudgetCredited: boolean;
  returningUser: boolean;
}
