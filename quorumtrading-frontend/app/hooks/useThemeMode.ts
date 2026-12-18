// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
'use client';

import { useContext } from 'react';
import { ThemeModeContext } from '../contexts/ThemeModeContext';

export function useThemeMode() {
  return useContext(ThemeModeContext);
}
