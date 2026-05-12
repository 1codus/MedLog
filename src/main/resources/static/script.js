const API = '/api';
let selections = { timeOfDay: '', symTimeOfDay: '', timing: '', tremorLevel: '', walkingStatus: '' };
let editIds = { record: null, symptom: null, medicine: null }; // 수정 중인 ID 저장

const tMap = { MORNING: '아침', LUNCH: '점심', DINNER: '저녁' };
const timingMap = { BEFORE: '전', AFTER: '후' };
const tremorMap = { HIGH: '상', MEDIUM: '중', LOW: '하' };
const walkMap = { HARD: '어려움', NORMAL: '보통', EASY: '쉬움' };

const now = new Date();
const todayStr = `${now.getFullYear()}-${String(now.getMonth()+1).padStart(2,'0')}-${String(now.getDate()).padStart(2,'0')}`;
document.getElementById('today-date').textContent = now.toLocaleDateString('ko-KR', { year:'numeric', month:'long', day:'numeric', weekday:'long' });

const pad = n => String(n).padStart(2,'0');
const setInitTime = () => {
    const cur = new Date();
    const timeStr = `${pad(cur.getHours())}:${pad(cur.getMinutes())}`;
    document.getElementById('taken-time').value = timeStr;
    document.getElementById('symptom-time').value = timeStr;
};
setInitTime();

function showTab(tab) {
    ['record', 'symptom', 'medicine', 'report'].forEach(t => document.getElementById('tab-'+t).classList.toggle('section-hidden', t !== tab));
    document.querySelectorAll('.tab-btn').forEach(b => b.classList.toggle('active',
        (b.innerText.includes('약 먹기') && tab === 'record') ||
        (b.innerText.includes('증상 기록') && tab === 'symptom') ||
        (b.innerText.includes('약 관리') && tab === 'medicine') ||
        (b.innerText.includes('분석/통계') && tab === 'report')
    ));
    if(tab === 'record') loadRecords();
    if(tab === 'symptom') loadSymptoms();
    if(tab === 'medicine') loadMedicines();
    if(tab === 'report') loadReport();
}

function selectBtn(category, val, el) {
    selections[category] = val;
    document.querySelectorAll(`.${el.classList[1]}`).forEach(b => b.classList.remove('active'));
    el.classList.add('active');
}

// ---------------- [약 관리] ----------------
async function loadMedicines() {
    const res = await fetch(`${API}/medicines`);
    const list = await res.json();
    document.getElementById('medicine-select').innerHTML = list.map(m => `<option value="${m.id}">${m.name} (${m.dosage})</option>`).join('');
    document.getElementById('medicine-list-content').innerHTML = list.map(m => `
        <div class="list-item">
            <div><strong>${m.name}</strong><small>${m.dosage}</small></div>
            <div class="list-actions">
                <button class="action-btn edit-btn" onclick="editMedicine(${m.id}, '${m.name}', '${m.dosage}')">수정</button>
                <button class="action-btn delete-btn" onclick="deleteData('medicines', ${m.id})">삭제</button>
            </div>
        </div>`).join('');
}

async function submitMedicine() {
    const name = document.getElementById('med-name').value.trim();
    const dosage = document.getElementById('med-dosage').value.trim();
    if(!name) return showToast('약 이름을 입력하세요');

    const method = editIds.medicine ? 'PUT' : 'POST';
    const url = editIds.medicine ? `${API}/medicines/${editIds.medicine}` : `${API}/medicines`;

    await fetch(url, { method, headers: {'Content-Type': 'application/json'}, body: JSON.stringify({ name, dosage, description: '' }) });
    showToast(editIds.medicine ? '수정 완료' : '등록 완료');

    // 초기화
    editIds.medicine = null; document.getElementById('btn-med-submit').innerText = "✅ 약 등록하기";
    document.getElementById('med-name').value = ''; document.getElementById('med-dosage').value = '';
    loadMedicines();
}

function editMedicine(id, name, dosage) {
    editIds.medicine = id;
    document.getElementById('med-name').value = name;
    document.getElementById('med-dosage').value = dosage;
    document.getElementById('btn-med-submit').innerText = "🔄 약 정보 수정하기";
    window.scrollTo({top:0, behavior:'smooth'});
}

// ---------------- [약 복용 기록] ----------------
async function loadRecords() {
    const res = await fetch(`${API}/records?date=${todayStr}`);
    const list = await res.json();
    document.getElementById('record-list-content').innerHTML = list.map(r => `
        <div class="list-item">
            <div><strong>${tMap[r.timeOfDay]}약 (${r.takenTime})</strong><small>${r.medicineName}</small></div>
            <div class="list-actions">
                <button class="action-btn edit-btn" onclick="editRecord(${r.id}, ${r.medicineId}, '${r.timeOfDay}', '${r.takenTime}')">수정</button>
                <button class="action-btn delete-btn" onclick="deleteData('records', ${r.id})">삭제</button>
            </div>
        </div>`).join('');
}

async function submitRecord() {
    const medId = document.getElementById('medicine-select').value;
    const time = document.getElementById('taken-time').value + ":00";
    if(!medId || !selections.timeOfDay) return showToast('약과 시간대를 선택하세요');

    const method = editIds.record ? 'PUT' : 'POST';
    const url = editIds.record ? `${API}/records/${editIds.record}` : `${API}/records`;

    await fetch(url, { method, headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({ medicineId: Number(medId), recordDate: todayStr, timeOfDay: selections.timeOfDay, takenTime: time, pillCount: 1 }) });

    showToast('기록 완료');
    editIds.record = null; document.getElementById('btn-record-submit').innerText = "✅ 약 먹기 저장";
    loadRecords();
}

function editRecord(id, medId, tod, time) {
    editIds.record = id;
    document.getElementById('medicine-select').value = medId;
    document.getElementById('taken-time').value = time;
    selectBtn('timeOfDay', tod, document.querySelector(`.rec-time-btn[onclick*="'${tod}'"]`));
    document.getElementById('btn-record-submit').innerText = "🔄 복용 기록 수정하기";
    window.scrollTo({top:0, behavior:'smooth'});
}

// ---------------- [증상 기록] ----------------
async function loadSymptoms() {
    const res = await fetch(`${API}/symptoms`);
    const list = await res.json();
    document.getElementById('symptom-list-content').innerHTML = list.filter(s => s.recordDate === todayStr).map(s => `
        <div class="list-item">
            <div><strong>${tMap[s.timeOfDay]}약 ${timingMap[s.timing]} (${s.logTime})</strong>
            <small>떨림:${tremorMap[s.tremorLevel]} / 걷기:${walkMap[s.walkingStatus]}</small></div>
            <div class="list-actions">
                <button class="action-btn edit-btn" onclick="editSymptom(${s.id}, '${s.timeOfDay}', '${s.timing}', '${s.logTime}', '${s.tremorLevel}', '${s.walkingStatus}', '${s.memo}')">수정</button>
                <button class="action-btn delete-btn" onclick="deleteData('symptoms', ${s.id})">삭제</button>
            </div>
        </div>`).join('');
}

async function submitSymptom() {
    const time = document.getElementById('symptom-time').value + ":00";
    if(!selections.symTimeOfDay || !selections.timing || !selections.tremorLevel || !selections.walkingStatus) return showToast('모든 항목을 선택하세요');

    const method = editIds.symptom ? 'PUT' : 'POST';
    const url = editIds.symptom ? `${API}/symptoms/${editIds.symptom}` : `${API}/symptoms`;

    await fetch(url, { method, headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({ recordDate: todayStr, timeOfDay: selections.symTimeOfDay, timing: selections.timing, logTime: `${todayStr}T${time}`, tremorLevel: selections.tremorLevel, walkingStatus: selections.walkingStatus, memo: document.getElementById('symptom-memo').value }) });

    showToast('기록 완료');
    editIds.symptom = null; document.getElementById('btn-symptom-submit').innerText = "✅ 증상 기록 저장";
    document.getElementById('symptom-memo').value = '';
    loadSymptoms();
}

function editSymptom(id, tod, timing, time, tremor, walk, memo) {
    editIds.symptom = id;
    selectBtn('symTimeOfDay', tod, document.querySelector(`.sym-time-btn[onclick*="'${tod}'"]`));
    selectBtn('timing', timing, document.querySelector(`.timing-btn[onclick*="'${timing}'"]`));
    selectBtn('tremorLevel', tremor, document.querySelector(`.tremor-btn[onclick*="'${tremor}'"]`));
    selectBtn('walkingStatus', walk, document.querySelector(`.walk-btn[onclick*="'${walk}'"]`));
    document.getElementById('symptom-time').value = time;
    document.getElementById('symptom-memo').value = (memo !== 'null' && memo !== 'undefined') ? memo : '';
    document.getElementById('btn-symptom-submit').innerText = "🔄 증상 기록 수정하기";
    window.scrollTo({top:0, behavior:'smooth'});
}

// ---------------- [📈 분석 표 생성 로직] ----------------
async function loadReport() {
    const [recRes, symRes] = await Promise.all([fetch(`${API}/records`), fetch(`${API}/symptoms`)]);
    const records = await recRes.json();
    const symptoms = await symRes.json();

    const merged = {};
    records.forEach(r => {
        if(!merged[r.recordDate]) merged[r.recordDate] = [];
        merged[r.recordDate].push({ type: 'MED', time: r.takenTime, tod: r.timeOfDay, detail: r.medicineName });
    });
    symptoms.forEach(s => {
        if(!merged[s.recordDate]) merged[s.recordDate] = [];
        merged[s.recordDate].push({ type: 'SYM', time: s.logTime, tod: s.timeOfDay, detail: `${tMap[s.timeOfDay]}약 ${timingMap[s.timing]}`, tremor: tremorMap[s.tremorLevel], walk: walkMap[s.walkingStatus], memo: s.memo });
    });

    let html = '';
    Object.keys(merged).sort((a,b) => b.localeCompare(a)).forEach(date => {
        html += `<div class="report-date-box">
                    <div class="report-header">📅 ${date}</div>
                    <table class="report-table">
                        <thead>
                            <tr>
                                <th>시간</th>
                                <th>구분</th>
                                <th>내용 / 걷기 / 떨림</th>
                            </tr>
                        </thead>
                        <tbody>`;

        merged[date].sort((a,b) => a.time.localeCompare(b.time)).forEach(item => {
            if(item.type === 'MED') {
                html += `<tr class="row-med">
                            <td class="time-col">${item.time}</td>
                            <td class="category-col">💊 복용</td>
                            <td style="font-weight:bold;">${item.detail}</td>
                         </tr>`;
            } else {
                html += `<tr class="row-sym">
                            <td class="time-col">${item.time}</td>
                            <td class="category-col">🩺 증상</td>
                            <td>
                                <div>${item.detail} | 걷기:${item.walk} | 떨림:${item.tremor}</div>
                                ${item.memo ? `<div class="memo-box">💬 ${item.memo}</div>` : ''}
                            </td>
                         </tr>`;
            }
        });
        html += `</tbody></table></div>`;
    });
    document.getElementById('report-content').innerHTML = html || '<p style="text-align:center; padding:50px; color:gray;">데이터가 아직 없습니다.</p>';
}

// 공통 삭제
async function deleteData(endpoint, id) {
    if(!confirm('정말로 삭제할까요?')) return;
    await fetch(`${API}/${endpoint}/${id}`, { method: 'DELETE' });
    showToast('삭제 완료');
    if(endpoint === 'medicines') loadMedicines();
    else if(endpoint === 'records') loadRecords();
    else loadSymptoms();
}

function showToast(msg) {
    const t = document.getElementById('toast');
    t.textContent = msg; t.classList.add('show');
    setTimeout(() => t.classList.remove('show'), 2000);
}

loadMedicines(); loadRecords();