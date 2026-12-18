// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
'use client';

import { DashboardLayout } from '../../components/layouts/DashboardLayout';
import { LibraryView } from './components/v2';

export default function PublicStrategiesPage() {
  return (
    <DashboardLayout>
      <LibraryView />
    </DashboardLayout>
  );
}
