const currentUser = requireRole('FARMER');
let farmChart = null;

if (currentUser) {
  document.getElementById('user-greeting').textContent = `Welcome, ${currentUser.fullName}`;
  loadOverview();
  loadLands();
}

function showSection(name, btn) {
  document.querySelectorAll('.dash-sec').forEach(s => s.style.display = 'none');
  document.getElementById(`sec-${name}`).style.display = 'block';
  document.querySelectorAll('.sidebar-btn').forEach(b => b.classList.remove('active'));
  if (btn) btn.classList.add('active');
  document.getElementById('sidebar').classList.remove('open');

  if (name === 'overview') loadOverview();
  if (name === 'profile') loadProfile();
  if (name === 'lands' || name === 'crops') loadLands();
  if (name === 'schemes') loadSavedSchemes();
  if (name === 'reports') loadReport();
}

async function loadOverview() {
  try {
    const res = await apiFetch('/dashboard/overview');
    const d = res.data;
    document.getElementById('overview-stats').innerHTML = `
      <div class="stat-card"><div class="stat-label">Profile Completion</div><div class="stat-value">${d.profileCompletionPercent}%</div></div>
      <div class="stat-card"><div class="stat-label">Total Lands (${d.totalAreaAcres} ac)</div><div class="stat-value">${d.totalLands}</div></div>
      <div class="stat-card"><div class="stat-label">Crop Recommendations</div><div class="stat-value">${d.savedRecommendations}</div></div>
      <div class="stat-card"><div class="stat-label">Eligible Schemes</div><div class="stat-value">${d.matchingSchemes}</div></div>
    `;
    const act = await apiFetch('/dashboard/recent-activity');
    const list = act.data;
    document.getElementById('recent-activity-list').innerHTML = list.length
      ? list.map(a => `<div style="padding:0.5rem 0; border-bottom:1px solid var(--border);"><strong>${a.action}</strong> — ${a.details} <span style="color:var(--text-muted); font-size:0.82rem;">(${new Date(a.createdAt).toLocaleString()})</span></div>`).join('')
      : '<p style="color:var(--text-muted);">No recent activity yet. Start by adding your land details.</p>';
  } catch (err) { showToast(err.message, 'error'); }
}

async function loadProfile() {
  try {
    const res = await apiFetch('/farmers/profile');
    const p = res.data;
    document.getElementById('prof-name').value = p.fullName || '';
    document.getElementById('prof-mobile').value = p.mobileNumber || '';
    document.getElementById('prof-state').value = p.state || '';
    document.getElementById('prof-district').value = p.district || '';
    document.getElementById('prof-village').value = p.village || '';
    document.getElementById('prof-exp').value = p.farmingExperienceYears ?? '';
    document.getElementById('prof-income').value = p.annualIncome ?? '';
    document.getElementById('prof-category').value = p.farmingCategory || '';
    document.getElementById('prof-crops').value = p.preferredCrops || '';
  } catch (err) { showToast(err.message, 'error'); }
}

async function saveProfile(e) {
  e.preventDefault();
  try {
    await apiFetch('/farmers/profile', {
      method: 'PUT',
      body: JSON.stringify({
        fullName: document.getElementById('prof-name').value,
        mobileNumber: document.getElementById('prof-mobile').value,
        state: document.getElementById('prof-state').value,
        district: document.getElementById('prof-district').value,
        village: document.getElementById('prof-village').value,
        farmingExperienceYears: document.getElementById('prof-exp').value ? parseInt(document.getElementById('prof-exp').value) : null,
        annualIncome: document.getElementById('prof-income').value ? parseFloat(document.getElementById('prof-income').value) : null,
        farmingCategory: document.getElementById('prof-category').value,
        preferredCrops: document.getElementById('prof-crops').value
      })
    });
    showToast('Profile updated successfully');
  } catch (err) { showToast(err.message, 'error'); }
}

async function changePassword(e) {
  e.preventDefault();
  try {
    await apiFetch('/auth/change-password', {
      method: 'PUT',
      body: JSON.stringify({
        currentPassword: document.getElementById('pw-current').value,
        newPassword: document.getElementById('pw-new').value,
        confirmNewPassword: document.getElementById('pw-confirm').value
      })
    });
    showToast('Password updated successfully');
    e.target.reset();
  } catch (err) { showToast(err.message, 'error'); }
}

async function loadLands() {
  try {
    const res = await apiFetch('/lands');
    const lands = res.data;
    const opts = lands.map(l => `<option value="${l.id}">${l.landName} (${l.areaInAcres} acres)</option>`).join('');
    document.getElementById('soil-land-id').innerHTML = opts || '<option value="">No lands added</option>';
    document.getElementById('rec-land-id').innerHTML = opts || '<option value="">No lands added</option>';

    document.getElementById('lands-table').innerHTML = lands.length
      ? `<table><thead><tr><th>Name</th><th>Location</th><th>Area</th><th>Acres (Base)</th><th>Ownership</th><th>Irrigation</th><th>Action</th></tr></thead><tbody>` +
        lands.map(l => `<tr><td><strong>${l.landName}</strong></td><td>${l.village}, ${l.district}, ${l.state}</td><td>${l.totalArea} ${l.measurementUnit}</td><td>${l.areaInAcres}</td><td>${l.ownershipStatus}</td><td>${l.irrigationAvailable ? 'Yes' : 'No'}</td><td><button class="btn btn-danger btn-sm" onclick="deleteLand(${l.id})">Remove</button></td></tr>`).join('') +
        `</tbody></table>`
      : '<p style="color:var(--text-muted);">No land records found. Add your first agricultural plot above.</p>';
  } catch (err) { showToast(err.message, 'error'); }
}

async function addLand(e) {
  e.preventDefault();
  try {
    await apiFetch('/lands', {
      method: 'POST',
      body: JSON.stringify({
        landName: document.getElementById('land-name').value,
        state: document.getElementById('land-state').value,
        district: document.getElementById('land-district').value,
        village: document.getElementById('land-village').value,
        totalArea: parseFloat(document.getElementById('land-area').value),
        measurementUnit: document.getElementById('land-unit').value,
        ownershipStatus: document.getElementById('land-ownership').value,
        irrigationAvailable: document.getElementById('land-irrigation').value === 'true',
        waterSource: document.getElementById('land-water').value
      })
    });
    showToast('Land record added');
    e.target.reset();
    loadLands();
  } catch (err) { showToast(err.message, 'error'); }
}

async function deleteLand(id) {
  if (!confirm('Remove this land record?')) return;
  try {
    await apiFetch(`/lands/${id}`, { method: 'DELETE' });
    showToast('Land record removed');
    loadLands();
  } catch (err) { showToast(err.message, 'error'); }
}

async function addSoil(e) {
  e.preventDefault();
  const landId = document.getElementById('soil-land-id').value;
  if (!landId) return showToast('Please add a land record first', 'error');
  try {
    await apiFetch(`/lands/${landId}/soil`, {
      method: 'POST',
      body: JSON.stringify({
        soilType: document.getElementById('soil-type').value,
        soilPh: document.getElementById('soil-ph').value ? parseFloat(document.getElementById('soil-ph').value) : null,
        nitrogen: document.getElementById('soil-n').value ? parseFloat(document.getElementById('soil-n').value) : null,
        phosphorus: document.getElementById('soil-p').value ? parseFloat(document.getElementById('soil-p').value) : null,
        potassium: document.getElementById('soil-k').value ? parseFloat(document.getElementById('soil-k').value) : null,
        soilTestingStatus: document.getElementById('soil-status').value
      })
    });
    showToast('Soil record saved');
    e.target.reset();
  } catch (err) { showToast(err.message, 'error'); }
}

async function getRecommendations(e) {
  e.preventDefault();
  const landId = document.getElementById('rec-land-id').value;
  if (!landId) return showToast('Please add a land record first', 'error');
  try {
    const res = await apiFetch('/crops/recommendations', {
      method: 'POST',
      body: JSON.stringify({
        landId: parseInt(landId),
        season: document.getElementById('rec-season').value,
        waterAvailability: document.getElementById('rec-water').value
      })
    });
    const d = res.data;
    let html = d.incompleteInputsNote ? `<div class="alert alert-warning">${d.incompleteInputsNote}</div>` : '';
    html += '<div class="grid grid-2">' + d.recommendations.map(r => `
      <div class="card">
        <div style="display:flex; justify-content:space-between; align-items:center;">
          <h3>${r.cropName}</h3>
          <span class="badge ${r.suitabilityScore >= 70 ? 'badge-success' : 'badge-warning'}">Score: ${r.suitabilityScore}/100</span>
        </div>
        <p style="font-size:0.85rem; color:var(--text-muted); margin-bottom:0.5rem;">${r.cropCategory} &middot; Water: ${r.waterRequirement} &middot; Duration: ${r.durationDays || 'N/A'} days</p>
        <p style="font-size:0.88rem;"><strong>Supporting:</strong> ${r.supportingFactors || 'None'}</p>
        <p style="font-size:0.88rem; margin-top:0.25rem;"><strong>Limiting:</strong> ${r.limitingFactors || 'None'}</p>
        <p style="font-size:0.8rem; color:var(--text-muted); margin-top:0.5rem;">Source: ${r.referenceSource || 'Reference'}</p>
      </div>
    `).join('') + '</div>';
    document.getElementById('rec-results').innerHTML = html;
    showToast('Recommendations generated');
  } catch (err) { showToast(err.message, 'error'); }
}

async function checkSchemes() {
  try {
    const res = await apiFetch('/schemes/check-eligibility', { method: 'POST' });
    renderSchemes(res.data);
    showToast('Eligibility check completed');
  } catch (err) { showToast(err.message, 'error'); }
}

async function loadSavedSchemes() {
  try {
    const res = await apiFetch('/schemes/matches');
    renderSchemes(res.data);
  } catch (_) {}
}

function renderSchemes(list) {
  const el = document.getElementById('scheme-results');
  if (!list || !list.length) {
    el.innerHTML = '<div class="card"><p>Click "Check My Eligibility" to evaluate schemes against your profile.</p></div>';
    return;
  }
  el.innerHTML = list.map(s => `
    <div class="card">
      <div style="display:flex; justify-content:space-between; align-items:start; gap:0.5rem;">
        <h3>${s.schemeName}</h3>
        <span class="badge ${s.eligibilityStatus === 'POTENTIALLY_ELIGIBLE' ? 'badge-success' : s.eligibilityStatus === 'CRITERIA_NOT_MATCHED' ? 'badge-danger' : 'badge-warning'}">${s.eligibilityStatus.replaceAll('_', ' ')}</span>
      </div>
      <p style="font-size:0.85rem; color:var(--text-muted); margin:0.35rem 0;">${s.authority}</p>
      <p style="font-size:0.88rem;"><strong>Satisfied:</strong> ${s.satisfiedConditions || 'None'}</p>
      <p style="font-size:0.88rem;"><strong>Unverified:</strong> ${s.unverifiedConditions || 'None'}</p>
      <p style="font-size:0.88rem;"><strong>Unmet:</strong> ${s.unsatisfiedConditions || 'None'}</p>
      ${s.officialUrl ? `<a href="${s.officialUrl}" target="_blank" rel="noopener" class="btn btn-outline btn-sm" style="margin-top:0.75rem;">Official Portal</a>` : ''}
    </div>
  `).join('');
}

async function estimateLoan(e) {
  e.preventDefault();
  try {
    const res = await apiFetch('/loans/estimate', {
      method: 'POST',
      body: JSON.stringify({
        requestedLoanAmount: parseFloat(document.getElementById('loan-amount').value),
        annualInterestRate: parseFloat(document.getElementById('loan-rate').value),
        repaymentMonths: parseInt(document.getElementById('loan-months').value),
        monthlyHouseholdIncome: parseFloat(document.getElementById('loan-income').value || 0),
        monthlyHouseholdExpenses: parseFloat(document.getElementById('loan-expenses').value || 0),
        existingMonthlyEmi: parseFloat(document.getElementById('loan-existing').value || 0)
      })
    });
    const r = res.data;
    document.getElementById('loan-result-card').innerHTML = `
      <h3>Loan Estimation Result</h3>
      <div style="margin-top:1rem;">
        <p><strong>Monthly EMI:</strong> INR ${r.monthlyEmi}</p>
        <p><strong>Total Interest:</strong> INR ${r.totalInterest}</p>
        <p><strong>Total Repayment:</strong> INR ${r.totalRepayment}</p>
        <p><strong>Monthly Surplus After EMI:</strong> INR ${r.monthlySurplusAfterEmi}</p>
        <p><strong>Debt-to-Income Ratio:</strong> ${r.debtToIncomeRatio}%</p>
        <p><strong>Affordability:</strong> <span class="badge ${r.affordabilityIndicator === 'COMFORTABLE' ? 'badge-success' : r.affordabilityIndicator === 'MODERATE' ? 'badge-warning' : 'badge-danger'}">${r.affordabilityIndicator}</span></p>
        <div class="alert alert-warning" style="margin-top:1rem;">${r.advisoryDisclaimer}</div>
      </div>
    `;
    showToast('Loan estimate saved');
  } catch (err) { showToast(err.message, 'error'); }
}

async function calculateFarm(e) {
  e.preventDefault();
  try {
    const res = await apiFetch('/farm-calculations', {
      method: 'POST',
      body: JSON.stringify({
        cropName: document.getElementById('fc-crop').value,
        cultivatedArea: parseFloat(document.getElementById('fc-area').value),
        seedCost: parseFloat(document.getElementById('fc-seed').value || 0),
        fertilizerCost: parseFloat(document.getElementById('fc-fert').value || 0),
        pesticideCost: parseFloat(document.getElementById('fc-pest').value || 0),
        labourCost: parseFloat(document.getElementById('fc-labour').value || 0),
        irrigationCost: parseFloat(document.getElementById('fc-irrig').value || 0),
        machineryRental: parseFloat(document.getElementById('fc-mach').value || 0),
        transportationCost: parseFloat(document.getElementById('fc-trans').value || 0),
        otherExpenses: parseFloat(document.getElementById('fc-other').value || 0),
        expectedYield: parseFloat(document.getElementById('fc-yield').value),
        expectedSellingPrice: parseFloat(document.getElementById('fc-price').value)
      })
    });
    const r = res.data;
    document.getElementById('fc-result-summary').innerHTML = `
      <p><strong>Total Cost:</strong> ${r.currency} ${r.totalCost} (${r.costPerUnitArea}/acre)</p>
      <p><strong>Expected Revenue:</strong> ${r.currency} ${r.expectedRevenue}</p>
      <p><strong>Estimated Profit / Loss:</strong> <span class="badge ${r.estimatedProfitOrLoss >= 0 ? 'badge-success' : 'badge-danger'}">${r.currency} ${r.estimatedProfitOrLoss}</span></p>
      <p><strong>Profit Margin:</strong> ${r.profitMarginPercent}% &middot; <strong>Break-Even Price:</strong> ${r.currency} ${r.breakEvenPrice}/unit</p>
    `;
    const ctx = document.getElementById('fc-chart').getContext('2d');
    if (farmChart) farmChart.destroy();
    farmChart = new Chart(ctx, {
      type: 'bar',
      data: {
        labels: ['Total Cost', 'Expected Revenue', 'Profit / Loss'],
        datasets: [{
          label: r.currency,
          data: [r.totalCost, r.expectedRevenue, r.estimatedProfitOrLoss],
          backgroundColor: ['#b45309', '#2d6a4f', r.estimatedProfitOrLoss >= 0 ? '#15803d' : '#b91c1c']
        }]
      }
    });
    showToast('Farm calculation saved');
  } catch (err) { showToast(err.message, 'error'); }
}

async function loadReport() {
  try {
    const ov = await apiFetch('/dashboard/overview');
    const d = ov.data;
    document.getElementById('report-content').innerHTML = `
      <p><strong>Farmer Name:</strong> ${d.farmerName}</p>
      <p><strong>Generated On:</strong> ${new Date().toLocaleString()}</p>
      <p><strong>Total Agricultural Lands:</strong> ${d.totalLands} (${d.totalAreaAcres} acres)</p>
      <p><strong>Saved Crop Recommendations:</strong> ${d.savedRecommendations}</p>
      <p><strong>Potentially Eligible Schemes:</strong> ${d.matchingSchemes}</p>
      <p><strong>Saved Loan Estimates:</strong> ${d.savedLoanEstimates} &middot; <strong>Farm Calculations:</strong> ${d.savedFarmCalculations}</p>
    `;
  } catch (err) { showToast(err.message, 'error'); }
}
