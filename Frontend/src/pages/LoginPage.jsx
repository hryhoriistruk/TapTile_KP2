import { useEffect } from "react";
import { Link, useLocation, useNavigate } from "react-router-dom";
import * as storage from "../auth/storage.js";
import { LoginForm } from "../components/LoginForm.jsx";
import { useAuth } from "../context/AuthContext.jsx";
import { useLanguage } from "../i18n/LanguageContext.jsx";

export function LoginPage() {
  const navigate = useNavigate();
  const location = useLocation();
  const { login, email } = useAuth();
  const { t } = useLanguage();
  const from = location.state?.from?.pathname || "/play";
  const target = from.startsWith("/") ? from : "/play";

  useEffect(() => {
    if (email && storage.getAccessToken()) {
      navigate(target, { replace: true });
    }
  }, [email, target, navigate]);

  return (
    <main className="page narrow-page">
      <section className="panel">
        <h1 className="page-title">{t("login.title")}</h1>
        <p className="page-muted">{t("login.subtitle")}</p>
        <LoginForm onSuccess={login} />
        <p className="page-footer-link">
          {t("login.noAccount")} <Link to="/register">{t("login.registerLink")}</Link>
        </p>
      </section>
    </main>
  );
}
