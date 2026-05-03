const ACCESS = "taptile_access_token";
const REFRESH = "taptile_refresh_token";
const EMAIL = "taptile_user_email";

let sessionInvalidHandler = null;

export function setSessionInvalidHandler(handler) {
  sessionInvalidHandler = handler;
}

export function notifySessionInvalid() {
  sessionInvalidHandler?.();
}

export function getAccessToken() {
  return localStorage.getItem(ACCESS);
}

export function getRefreshToken() {
  return localStorage.getItem(REFRESH);
}

export function getStoredEmail() {
  return localStorage.getItem(EMAIL);
}

export function setSession(accessToken, refreshToken, email) {
  localStorage.setItem(ACCESS, accessToken);
  localStorage.setItem(REFRESH, refreshToken);
  if (email) localStorage.setItem(EMAIL, email);
}

export function clearSession() {
  localStorage.removeItem(ACCESS);
  localStorage.removeItem(REFRESH);
  localStorage.removeItem(EMAIL);
}

export function hasSession() {
  return Boolean(getAccessToken());
}
