const API_BASE = '/api';

function getToken() {
  return localStorage.getItem('agrisahay_token');
}

function getUser() {
  const raw = localStorage.getItem('agrisahay_user');
  return raw ? JSON.parse(raw) : null;
}

function saveAuth(authData) {
  localStorage.setItem('agrisahay_token', authData.token);
  localStorage.setItem('agrisahay_user', JSON.stringify({
    userId: authData.userId,
    fullName: authData.fullName,
    email: authData.email,
    role: authData.role
  }));
}

function clearAuth() {
  localStorage.removeItem('agrisahay_token');
  localStorage.removeItem('agrisahay_user');
}

function showToast(message, type = 'success') {
  let toast = document.getElementById('toast');
  if (!toast) {
    toast = document.createElement('div');
    toast.id = 'toast';
    toast.className = 'toast';
    document.body.appendChild(toast);
  }
  toast.textContent = message;
  toast.className = `toast show ${type}`;
  setTimeout(() => { toast.className = 'toast'; }, 3500);
}

async function apiFetch(endpoint, options = {}) {
  const token = getToken();
  const headers = options.headers ? { ...options.headers } : {};
  if (!(options.body instanceof FormData)) {
    headers['Content-Type'] = 'application/json';
  }
  if (token) {
    headers['Authorization'] = `Bearer ${token}`;
  }

  const res = await fetch(`${API_BASE}${endpoint}`, {
    ...options,
    headers
  });

  if (res.status === 401) {
    clearAuth();
    window.location.href = '/auth.html';
    throw new Error('Session expired. Please log in again.');
  }

  const data = await res.json().catch(() => ({}));
  if (!res.ok || data.success === false) {
    const errMsg = data.message || `Request failed (${res.status})`;
    throw new Error(errMsg);
  }
  return data;
}

async function logout() {
  try {
    await apiFetch('/auth/logout', { method: 'POST' });
  } catch (_) {}
  clearAuth();
  window.location.href = '/auth.html';
}

function requireRole(expectedRole) {
  const user = getUser();
  if (!getToken() || !user) {
    window.location.href = '/auth.html';
    return null;
  }
  if (expectedRole && user.role !== expectedRole) {
    window.location.href = user.role === 'ADMIN' ? '/admin.html' : '/dashboard.html';
    return null;
  }
  return user;
}
