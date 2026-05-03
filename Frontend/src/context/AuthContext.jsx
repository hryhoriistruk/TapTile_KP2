import { createContext, useCallback, useContext, useEffect, useMemo, useState } from "react";
import { loginRequest, logoutRequest } from "../api/authApi.js";
import * as storage from "../auth/storage.js";
import { useLanguage } from "../i18n/LanguageContext.jsx";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const { t } = useLanguage();
  const [email, setEmail] = useState(() => storage.getStoredEmail() || "");
  const [reloginOpen, setReloginOpen] = useState(false);

  useEffect(() => {
    storage.setSessionInvalidHandler(() => {
      setEmail("");
      setReloginOpen(true);
    });
    return () => storage.setSessionInvalidHandler(null);
  }, []);

  const login = useCallback(async (loginEmail, password) => {
    const data = await loginRequest(loginEmail, password);
    const accessToken = data?.accessToken ?? data?.access_token;
    const refreshToken = data?.refreshToken ?? data?.refresh_token;
    if (!accessToken || !refreshToken) {
      throw new Error(t("auth.missingTokens"));
    }
    storage.setSession(accessToken, refreshToken, loginEmail);
    setEmail(loginEmail);
    setReloginOpen(false);
  }, [t]);

  const logout = useCallback(async () => {
    try {
      const rt = storage.getRefreshToken();
      await logoutRequest(rt);
    } catch {
      /* still clear local session */
    }
    storage.clearSession();
    setEmail("");
    setReloginOpen(false);
  }, []);

  const closeReloginModal = useCallback(() => {
    setReloginOpen(false);
  }, []);

  const value = useMemo(
    () => ({
      email,
      login,
      logout,
      reloginOpen,
      closeReloginModal
    }),
    [email, login, logout, reloginOpen, closeReloginModal]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error("useAuth must be used within AuthProvider");
  return ctx;
}
