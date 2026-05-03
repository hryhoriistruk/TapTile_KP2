import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { registerRequest } from "../api/authApi.js";
import { useLanguage } from "../i18n/LanguageContext.jsx";

export function RegisterPage() {
  const navigate = useNavigate();
  const { t } = useLanguage();
  const [username, setUsername] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  async function handleSubmit(e) {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      await registerRequest({
        username: username.trim(),
        email: email.trim(),
        plainPassword: password,
        userRole: "ROLE_USER"
      });
      navigate("/login", { replace: true });
    } catch (err) {
      setError(err.message || t("register.failed"));
    } finally {
      setLoading(false);
    }
  }

  return (
    <main className="page narrow-page">
      <section className="panel">
        <h1 className="page-title">{t("register.title")}</h1>
        <p className="page-muted">{t("register.subtitle")}</p>
        <form className="login-form" onSubmit={handleSubmit}>
          <label className="field-label">
            {t("register.username")}
            <input
              className="field-input"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
              required
              minLength={1}
            />
          </label>
          <label className="field-label">
            {t("register.email")}
            <input className="field-input" type="email" value={email} onChange={(e) => setEmail(e.target.value)} required />
          </label>
          <label className="field-label">
            {t("register.password")}
            <input
              className="field-input"
              type="password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              required
              minLength={1}
            />
          </label>
          {error ? <p className="form-error">{error}</p> : null}
          <button type="submit" className="btn btn-primary btn-block" disabled={loading}>
            {loading ? "…" : t("register.submit")}
          </button>
        </form>
        <p className="page-footer-link">
          {t("register.hasAccount")} <Link to="/login">{t("register.signInLink")}</Link>
        </p>
      </section>
    </main>
  );
}
