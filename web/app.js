// ECI SecureVote Web Portal Interactive SPA Script

// State
const state = {
  voter: {
    name: "Girish K",
    mobile: "+91 9876543210",
    email: "girish.k@eci.gov.in",
    aadhaar: "XXXX-XXXX-8921",
    epic: "BLR7894210",
    constituency: "Bangalore South (AC-170)",
    isNri: false,
    hasVoted: false
  },
  selectedCandidate: null,
  activeView: "splashView",
  latestBlock: 24893,
  blocks: [
    { number: 24893, hash: "0x1a9c3e5f7b8d0a2c4e6f8b0d2e4a6c8e", merkle: "0x7c4e9a1b3d5f8e0a2c4b6d8f0a2c4e6f", txs: 143, validator: "ECI-Node-Delhi-01", time: "Just now" },
    { number: 24892, hash: "0x8e1a7b4f5c2d9e0a3b6f8c1d4e7a0b3c", merkle: "0x4e6f8b0d2e4a6c8e1a9c3e5f7b8d0a2c", txs: 188, validator: "IIT-Madras-Auditor", time: "5 mins ago" },
    { number: 24891, hash: "0x3d5f8e0a2c4b6d8f0a2c4e6f8b0d2e4a", merkle: "0x1a9c3e5f7b8d0a2c4e6f8b0d2e4a6c8e", txs: 205, validator: "NIC-Gov-Node", time: "10 mins ago" }
  ],
  notifications: [
    { id: 1, title: "Election Date Announced", message: "General Election 2025 confirmed for 25 May 2025.", time: "10 May 2025", category: "election" },
    { id: 2, title: "Your Constituency Updated", message: "Mapped to Bangalore South (AC-170) with verified biometrics.", time: "05 May 2025", category: "security" },
    { id: 3, title: "Consensus Ledger Audited", message: "Consortium verified 100% zero-tampering across all blocks.", time: "22 May 2025", category: "blockchain" }
  ],
  isAudioAssistOn: false
};

// DOM Init
document.addEventListener("DOMContentLoaded", () => {
  renderBlocks();
  renderNotifications();
});

// View Navigation Router
function showView(viewId) {
  state.activeView = viewId;
  document.querySelectorAll(".view-panel").forEach(panel => {
    panel.classList.remove("active");
  });
  const target = document.getElementById(viewId);
  if (target) {
    target.classList.add("active");
    window.scrollTo({ top: 0, behavior: "smooth" });
  }
}

// Header Portal Switcher
function switchMainPortal(portalKey) {
  document.querySelectorAll(".nav-tab").forEach(tab => tab.classList.remove("active"));
  event.target.classList.add("active");

  switch (portalKey) {
    case "voter":
      showView(state.voter.hasVoted ? "dashboardView" : "welcomeView");
      break;
    case "nri":
      showView("nriPortalView");
      break;
    case "booth":
      showView("ruralBoothView");
      break;
    case "admin":
      showView("adminView");
      break;
    case "explorer":
      showView("explorerView");
      break;
  }
}

// Language Selector
function changeLanguage(langCode) {
  const greetings = {
    en: "Hello",
    hi: "नमस्ते",
    kn: "ನಮಸ್ಕಾರ",
    ta: "வணக்கம்",
    te: "నమస్కారం",
    bn: "নমস্কার",
    mr: "नमस्कार"
  };
  const greetText = greetings[langCode] || "Hello";
  const greetElem = document.getElementById("voterNameGreet");
  if (greetElem) {
    greetElem.textContent = `${state.voter.name}`;
  }
  alert(`Language switched to: ${document.querySelector(`#langSelect option[value="${langCode}"]`).textContent}`);
}

// Registration Submit
function handleRegistrationSubmit(e) {
  e.preventDefault();
  state.voter.name = document.getElementById("regName").value;
  state.voter.mobile = document.getElementById("regMobile").value;
  state.voter.email = document.getElementById("regEmail").value;
  state.voter.aadhaar = document.getElementById("regAadhaar").value;
  state.voter.epic = document.getElementById("regEpic").value;
  
  const phoneSpan = document.getElementById("otpPhoneText");
  if (phoneSpan) phoneSpan.textContent = state.voter.mobile;
  
  showView("faceRegistrationView");
}

function toggleRegNri(isNri) {
  state.voter.isNri = isNri;
  const fields = document.getElementById("nriPassportFields");
  if (isNri) {
    fields.classList.remove("hidden");
  } else {
    fields.classList.add("hidden");
  }
}

// 3D Face Capture Simulation
function runFaceCapture() {
  const btn = document.getElementById("captureBtn");
  const oval = document.getElementById("scannerOval");
  const status = document.getElementById("faceStatusText");

  btn.disabled = true;
  btn.textContent = "Analyzing 3D Depth & Liveness...";
  status.textContent = "Scanning face vectors against Aadhaar database...";

  setTimeout(() => {
    oval.classList.add("verified");
    status.textContent = "Liveness: 99.8% • Face biometric verified!";
    btn.textContent = "Verified ✅ Proceeding to OTP...";

    setTimeout(() => {
      showView("otpView");
      startOtpTimer();
    }, 900);
  }, 1400);
}

// OTP Timer & Login
let otpTimer = 30;
let otpInterval = null;

function startOtpTimer() {
  otpTimer = 30;
  clearInterval(otpInterval);
  const display = document.getElementById("otpTimerDisplay");
  otpInterval = setInterval(() => {
    otpTimer--;
    if (display) {
      display.textContent = `00:${otpTimer < 10 ? "0" + otpTimer : otpTimer}`;
    }
    if (otpTimer <= 0) {
      clearInterval(otpInterval);
    }
  }, 1000);
}

function verifyOtpAndLogin() {
  clearInterval(otpInterval);
  updateDashboardUI();
  showView("dashboardView");
}

function handleLoginSubmit(e) {
  e.preventDefault();
  updateDashboardUI();
  showView("dashboardView");
}

function handleQuickLogin(mode) {
  if (mode === "biometric") {
    alert("Biometric WebAuthn check passed via platform authenticator!");
  } else {
    alert("Demo OTP: 479215 auto-verified!");
  }
  updateDashboardUI();
  showView("dashboardView");
}

function updateDashboardUI() {
  const nameGreet = document.getElementById("voterNameGreet");
  const epicDisp = document.getElementById("voterEpicDisplay");
  if (nameGreet) nameGreet.textContent = state.voter.name;
  if (epicDisp) epicDisp.textContent = state.voter.epic;
}

// Multi-Factor Identity Verification Checklist Animation
function startIdentityVerification() {
  showView("identityVerifyView");

  const steps = [
    { icon: "checkIconFace", badge: "checkBadgeFace", item: "checkItemFace" },
    { icon: "checkIconLiveness", badge: "checkBadgeLiveness", item: "checkItemLiveness" },
    { icon: "checkIconOtp", badge: "checkBadgeOtp", item: "checkItemOtp" },
    { icon: "checkIconDevice", badge: "checkBadgeDevice", item: "checkItemDevice" },
    { icon: "checkIconAiFraud", badge: "checkBadgeAiFraud", item: "checkItemAiFraud" }
  ];

  let current = 0;
  function processStep() {
    if (current < steps.length) {
      const s = steps[current];
      document.getElementById(s.icon).textContent = "✅";
      document.getElementById(s.badge).textContent = "Verified";
      document.getElementById(s.item).classList.add("completed");
      current++;
      setTimeout(processStep, 450);
    } else {
      document.getElementById("idvSuccessBanner").classList.remove("hidden");
      document.getElementById("idvContinueBtn").disabled = false;
    }
  }

  setTimeout(processStep, 400);
}

// Ballot Candidate Selection
function selectCandidate(id, name, party, symbol) {
  state.selectedCandidate = { id, name, party, symbol };
  
  document.querySelectorAll(".candidate-card").forEach(c => c.classList.remove("selected"));
  event.currentTarget.classList.add("selected");
  
  const radio = event.currentTarget.querySelector('input[type="radio"]');
  if (radio) radio.checked = true;

  document.getElementById("castVoteBtn").disabled = false;
}

function promptVoteConfirmation() {
  if (!state.selectedCandidate) return;
  const box = document.getElementById("modalCandidateBox");
  box.innerHTML = `
    <span style="font-size: 2rem;">${state.selectedCandidate.symbol}</span>
    <h4 style="margin: 0.25rem 0;">${state.selectedCandidate.name}</h4>
    <p style="font-size: 0.85rem; color: #64748B;">${state.selectedCandidate.party}</p>
  `;
  document.getElementById("confirmVoteModal").classList.remove("hidden");
}

function closeConfirmModal() {
  document.getElementById("confirmVoteModal").classList.add("hidden");
}

// Animated Blockchain Pipeline Execution
function executeBlockchainCommit() {
  closeConfirmModal();
  showView("submittingView");

  const logBox = document.getElementById("terminalLogBox");
  const steps = [
    { id: "pipeStep1", status: "pipeStatus1", log: "> [1/5] Encrypting vote with Paillier Homomorphic & AES-256-GCM cipher... [OK]" },
    { id: "pipeStep2", status: "pipeStatus2", log: "> [2/5] Creating Ed25519 digital signature with hardware enclave... [OK]" },
    { id: "pipeStep3", status: "pipeStatus3", log: "> [3/5] Broadcasting transaction to Hyperledger Fabric peer network... [OK]" },
    { id: "pipeStep4", status: "pipeStatus4", log: "> [4/5] Executing PBFT consensus across 12 validator peers... [COMMITTED]" },
    { id: "pipeStep5", status: "pipeStatus5", log: "> [5/5] Generating zero-knowledge Merkle inclusion receipt #VOTE7F3A9K2L... [SUCCESS]" }
  ];

  let idx = 0;
  function runStep() {
    if (idx < steps.length) {
      const s = steps[idx];
      document.getElementById(s.id).classList.add("done");
      document.getElementById(s.status).textContent = "Completed ✅";
      logBox.innerHTML += `<br>${s.log}`;
      idx++;
      setTimeout(runStep, 600);
    } else {
      setTimeout(() => {
        state.voter.hasVoted = true;
        // Update tags
        const tag = document.getElementById("voterElectionStatusTag");
        if (tag) {
          tag.textContent = "VOTED & RECORDED ON BLOCKCHAIN";
          tag.style.background = "#10B981";
          tag.style.color = "#FFFFFF";
        }
        const btn = document.getElementById("dashProceedVoteBtn");
        if (btn) btn.textContent = "View Verified Ballot Receipt";

        // Increment admin total
        const adm = document.getElementById("adminTotalBallots");
        if (adm) adm.textContent = "10,635";

        showView("voteSuccessView");
      }, 500);
    }
  }

  setTimeout(runStep, 500);
}

// Download Receipt
function downloadReceipt() {
  const content = `
========================================
ELECTION COMMISSION OF INDIA
CRYPTOGRAPHIC BALLOT RECEIPT
========================================
Receipt ID: VOTE7F3A9K2L
Election: General Election 2025
Constituency: Bangalore South (AC-170)
Timestamp: 25 May 2025, 10:30 AM IST
Block Number: #24893
Transaction Hash: 0x8f2a4bc102938475f6e7d8c9b0a1f2e3
Merkle Root: 0x39a0c1f2e3b4a5d6c7e8f9a0b1c2d3e4
Protocol: Hyperledger Fabric PBFT + zk-SNARK
Zero-Knowledge Proof: VALIDATED (Groth16)
========================================
This receipt proves your ballot was counted in the final tally without revealing your choice.
`;
  const blob = new Blob([content], { type: "text/plain" });
  const url = URL.createObjectURL(blob);
  const a = document.createElement("a");
  a.href = url;
  a.download = "ECI_Ballot_Receipt_VOTE7F3A9K2L.txt";
  a.click();
  URL.revokeObjectURL(url);
}

// Modals
function showResearchModal() {
  document.getElementById("researchModal").classList.remove("hidden");
}
function closeResearchModal() {
  document.getElementById("researchModal").classList.add("hidden");
}

function showProfileModal() {
  document.getElementById("profileModal").classList.remove("hidden");
}
function closeProfileModal() {
  document.getElementById("profileModal").classList.add("hidden");
}

function showReceiptModal(voteId, title, time, block) {
  alert(`ECI Cryptographic Proof:\n\nVote ID: ${voteId}\nElection: ${title}\nTimestamp: ${time}\nBlock: ${block}\nMerkle Tree Inclusion Proof: Validated ✅`);
}

// NRI Flow
function launchNriBallot() {
  state.voter.isNri = true;
  document.getElementById("receiptChannel").textContent = "Overseas Consular Gateway (San Francisco)";
  showView("ballotView");
}

// Rural Booth
function toggleAudioAssist() {
  state.isAudioAssistOn = !state.isAudioAssistOn;
  const txt = document.getElementById("audioStatusText");
  if (txt) txt.textContent = state.isAudioAssistOn ? "On (Kannada)" : "Off";
  if (state.isAudioAssistOn) {
    speakText("ಧನ್ಯವಾದಗಳು. ದಯವಿಟ್ಟು ನಿಮ್ಮ ಅಭ್ಯರ್ಥಿಯನ್ನು ಆಯ್ಕೆಮಾಡಿ ಮತ್ತು ಮತದಾನವನ್ನು ಖಚಿತಪಡಿಸಿ.");
  }
}

function speakText(text) {
  if ('speechSynthesis' in window) {
    const utterance = new SpeechSynthesisUtterance(text);
    utterance.rate = 0.9;
    window.speechSynthesis.speak(utterance);
  }
}

function selectBoothCand(candName) {
  document.querySelectorAll(".booth-card").forEach(c => c.classList.remove("selected"));
  event.currentTarget.classList.add("selected");
  if (state.isAudioAssistOn) {
    speakText(`ಆಯ್ಕೆ ಮಾಡಲಾಗಿದೆ: ${candName}`);
  }
}

function printVvpatSlip() {
  alert("🖨️ Thermal VVPAT Slip Generated:\n\nBooth: #42 Mandya Rural\nCitizen: Ramesh Gowda\nBlock Hash: 0x9b4f...a82c\nThermal print sent to audit box.");
  showView("dashboardView");
}

// Admin Tabs
function switchAdminTab(tabKey) {
  document.querySelectorAll(".admin-tab-btn").forEach(b => b.classList.remove("active"));
  event.target.classList.add("active");

  document.querySelectorAll(".admin-subview").forEach(s => s.classList.remove("active"));
  const target = document.getElementById(`adminTab${tabKey.charAt(0).toUpperCase() + tabKey.slice(1)}`);
  if (target) target.classList.add("active");
}

// Render Blockchain Blocks
function renderBlocks() {
  const container = document.getElementById("adminBlockFeed");
  const explorerContainer = document.getElementById("explorerBlocksList");

  const html = state.blocks.map(b => `
    <div class="block-entry-card">
      <div class="be-top">
        <span>Block #${b.number}</span>
        <span style="color: #10B981;">${b.txs} transactions • Sealed</span>
      </div>
      <p style="font-family: monospace; font-size: 0.75rem; color: #475569;">Hash: ${b.hash}</p>
      <p style="font-family: monospace; font-size: 0.75rem; color: #475569;">Merkle Root: ${b.merkle}</p>
      <div style="display: flex; justify-content: space-between; font-size: 0.75rem; color: #94A3B8; margin-top: 0.35rem;">
        <span>Validator: ${b.validator}</span>
        <span>${b.time}</span>
      </div>
    </div>
  `).join("");

  if (container) container.innerHTML = html;
  if (explorerContainer) explorerContainer.innerHTML = html;
}

// Render Notifications
function renderNotifications(category = "all") {
  const container = document.getElementById("notifListContainer");
  if (!container) return;

  const filtered = category === "all" ? state.notifications : state.notifications.filter(n => n.category === category);
  container.innerHTML = filtered.map(n => `
    <div class="notif-item" style="background: #FFFFFF; border: 1px solid #CBD5E1; padding: 1rem; border-radius: 10px; margin-bottom: 0.75rem;">
      <div style="display: flex; justify-content: space-between; margin-bottom: 0.25rem;">
        <strong style="color: #0F3057; font-size: 0.9rem;">${n.title}</strong>
        <span style="font-size: 0.75rem; color: #64748B;">${n.time}</span>
      </div>
      <p style="font-size: 0.85rem; color: #334155;">${n.message}</p>
    </div>
  `).join("");
}

function filterNotifs(cat) {
  document.querySelectorAll(".filter-pill").forEach(p => p.classList.remove("active"));
  event.target.classList.add("active");
  renderNotifications(cat);
}

function handleFeedbackSubmit(e) {
  e.preventDefault();
  alert("Thank you! Your feedback on the blockchain voting prototype has been securely transmitted to the research authors.");
  e.target.reset();
}
