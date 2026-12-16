const adminUser = requireRole('ADMIN');
if (adminUser) {
  document.getElementById('admin-greeting').textContent = adminUser.fullName;
  loadAdminDashboard();
}

function showAdminSec(name, btn) {
  document.querySelectorAll('.adm-sec').forEach(s => s.style.display = 'none');
  document.getElementById(`adm-${name}`).style.display = 'block';
  document.querySelectorAll('.sidebar-btn').forEach(b => b.classList.remove('active'));
  if (btn) btn.classList.add('active');
  document.getElementById('sidebar').classList.remove('open');

  if (name === 'overview') loadAdminDashboard();
  if (name === 'farmers') loadFarmers();
  if (name === 'crops') loadAdminCrops();
  if (name === 'schemes') loadAdminSchemes();
  if (name === 'logs') loadLogs();
}

async function loadAdminDashboard() {
  try {
    const res = await apiFetch('/admin/dashboard');
    const d = res.data;
    document.getElementById('adm-stats').innerHTML = `
      <div class="stat-card"><div class="stat-label">Total Farmers</div><div class="stat-value">${d.totalFarmers}</div></div>
      <div class="stat-card"><div class="stat-label">Active Farmers</div><div class="stat-value">${d.activeFarmers}</div></div>
      <div class="stat-card"><div class="stat-label">Land Records</div><div class="stat-value">${d.totalLandRecords}</div></div>
      <div class="stat-card"><div class="stat-label">Active Crops</div><div class="stat-value">${d.totalActiveCrops}</div></div>
      <div class="stat-card"><div class="stat-label">Active Schemes</div><div class="stat-value">${d.totalActiveSchemes}</div></div>
      <div class="stat-card"><div class="stat-label">Recommendations</div><div class="stat-value">${d.totalRecommendations}</div></div>
      <div class="stat-card"><div class="stat-label">Financial Calcs</div><div class="stat-value">${d.totalFinancialCalculations}</div></div>
    `;
  } catch (err) { showToast(err.message, 'error'); }
}

async function loadFarmers() {
  try {
    const res = await apiFetch('/admin/farmers');
    const rows = res.data.content || [];
    document.getElementById('adm-farmers-table').innerHTML = `<table><thead><tr><th>Name</th><th>Email</th><th>Mobile</th><th>Status</th><th>Action</th></tr></thead><tbody>` +
      rows.map(f => `<tr><td>${f.fullName}</td><td>${f.email}</td><td>${f.mobileNumber}</td><td><span class="badge ${f.active ? 'badge-success' : 'badge-danger'}">${f.active ? 'Active' : 'Inactive'}</span></td><td><button class="btn btn-sm btn-outline" onclick="toggleFarmer(${f.id}, ${!f.active})">${f.active ? 'Deactivate' : 'Activate'}</button></td></tr>`).join('') +
      `</tbody></table>`;
  } catch (err) { showToast(err.message, 'error'); }
}

async function toggleFarmer(id, active) {
  try {
    await apiFetch(`/admin/farmers/${id}/status?active=${active}`, { method: 'PUT' });
    showToast('Farmer status updated');
    loadFarmers();
  } catch (err) { showToast(err.message, 'error'); }
}

async function loadAdminCrops() {
  try {
    const res = await apiFetch('/crops');
    document.getElementById('adm-crops-table').innerHTML = `<table><thead><tr><th>Crop</th><th>Category</th><th>Soils</th><th>Seasons</th><th>Water</th><th>Action</th></tr></thead><tbody>` +
      res.data.map(c => `<tr><td>${c.cropName}</td><td>${c.cropCategory}</td><td>${c.suitableSoilTypes}</td><td>${c.suitableSeasons}</td><td>${c.waterRequirement}</td><td><button class="btn btn-sm btn-danger" onclick="deleteCrop(${c.id})">Deactivate</button></td></tr>`).join('') +
      `</tbody></table>`;
  } catch (err) { showToast(err.message, 'error'); }
}

async function adminAddCrop(e) {
  e.preventDefault();
  try {
    await apiFetch('/admin/crops', {
      method: 'POST',
      body: JSON.stringify({
        cropName: document.getElementById('ac-name').value,
        cropCategory: document.getElementById('ac-cat').value,
        suitableSoilTypes: document.getElementById('ac-soils').value,
        suitableRegions: document.getElementById('ac-regions').value,
        suitableSeasons: document.getElementById('ac-seasons').value,
        waterRequirement: document.getElementById('ac-water').value,
        active: true
      })
    });
    showToast('Crop added');
    e.target.reset();
    loadAdminCrops();
  } catch (err) { showToast(err.message, 'error'); }
}

async function deleteCrop(id) {
  if (!confirm('Deactivate this crop?')) return;
  try {
    await apiFetch(`/admin/crops/${id}`, { method: 'DELETE' });
    showToast('Crop deactivated');
    loadAdminCrops();
  } catch (err) { showToast(err.message, 'error'); }
}

async function loadAdminSchemes() {
  try {
    const res = await apiFetch('/schemes');
    document.getElementById('adm-schemes-table').innerHTML = `<table><thead><tr><th>Scheme</th><th>Authority</th><th>Category</th><th>Action</th></tr></thead><tbody>` +
      res.data.map(s => `<tr><td>${s.schemeName}</td><td>${s.authority}</td><td>${s.category}</td><td><button class="btn btn-sm btn-danger" onclick="deleteScheme(${s.id})">Deactivate</button></td></tr>`).join('') +
      `</tbody></table>`;
  } catch (err) { showToast(err.message, 'error'); }
}

async function adminAddScheme(e) {
  e.preventDefault();
  try {
    await apiFetch('/admin/schemes', {
      method: 'POST',
      body: JSON.stringify({
        schemeName: document.getElementById('as-name').value,
        authority: document.getElementById('as-auth').value,
        category: document.getElementById('as-cat').value,
        officialUrl: document.getElementById('as-url').value,
        description: document.getElementById('as-desc').value,
        stateApplicability: 'ALL',
        active: true
      })
    });
    showToast('Scheme added');
    e.target.reset();
    loadAdminSchemes();
  } catch (err) { showToast(err.message, 'error'); }
}

async function deleteScheme(id) {
  if (!confirm('Deactivate this scheme?')) return;
  try {
    await apiFetch(`/admin/schemes/${id}`, { method: 'DELETE' });
    showToast('Scheme deactivated');
    loadAdminSchemes();
  } catch (err) { showToast(err.message, 'error'); }
}

async function loadLogs() {
  try {
    const res = await apiFetch('/admin/activity-logs');
    const rows = res.data.content || [];
    document.getElementById('adm-logs-table').innerHTML = `<table><thead><tr><th>Time</th><th>User ID</th><th>Action</th><th>Details</th></tr></thead><tbody>` +
      rows.map(l => `<tr><td>${new Date(l.createdAt).toLocaleString()}</td><td>${l.userId || '-'}</td><td>${l.action}</td><td>${l.details}</td></tr>`).join('') +
      `</tbody></table>`;
  } catch (err) { showToast(err.message, 'error'); }
}
