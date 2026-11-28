# ECI SecureVote - Blockchain & AI Online Voting Web Platform

This is the standalone web platform implementation of the research paper:
**"Online Voting Using Blockchain Technology and Artificial Intelligence"**

## Architecture & Workflows Implemented
- **Citizen (Voter) Flow (Steps 1–18):**
  1. Splash & Protocol Overview
  2. Multi-Lingual Selection (English, Hindi, Kannada, Tamil, Telugu, Bengali, Marathi)
  3. Welcome Screen (Easy to Use, Secure & Transparent, Your Vote Your Future)
  4. Online Voter Registration (Aadhaar & EPIC mapping)
  5. 3D Face Biometric & Passive Liveness Scanner
  6. Two-Factor Authentication (OTP Verification)
  7. Secure Citizen Login (Credentials & WebAuthn)
  8. Voter Web Dashboard & Live Hyperledger Ledger Status
  9. Parliamentary Constituency Election Briefing (Bangalore South AC-170)
  10. Multi-Factor Identity Verification Checklist (Face, Liveness, OTP, Device Geofence, AI Fraud Check)
  11. Interactive Digital Ballot with Candidate Dossiers & NOTA
  12. Irrevocable Vote Confirmation
  13. 5-Stage Animated Cryptographic Pipeline (Paillier Homomorphic Encryption, Ed25519 Signatures, Hyperledger Fabric PBFT Consensus, zk-SNARK Merkle Proof)
  14. Cryptographic Ballot Receipt (`VOTE7F3A9K2L`) with Downloadable Proof
  15. Election History & Verifiable Receipts
  16. National Help Center (Helpline 1950, FAQs, Video Walkthrough)
  17. Privacy & Cryptography Policy
  18. Notification Feed
- **Overseas Indian Citizen (NRI) Voting Portal:**
  - Passport & Consular Mission verification (e.g. CGI San Francisco)
  - Remote 3D liveness detection & International SMS OTP
  - Remote ballot broadcast to global consortium nodes
- **Rural Voting Booth Terminal (Assisted Mode):**
  - Presiding Officer assisted terminal (Booth #42 Mandya Rural)
  - Kannada audio voice assist & large-print high contrast layout
  - Digital & Thermal VVPAT slip generator
- **ECI Central Election Command & AI Dashboard:**
  - Live Turnout statistics (68.4% turnout with real-time ballot count)
  - Real-time AI fraud detection (screen playback spoofs & sybil attempts blocked)
  - Immutable Block Explorer stream
  - Homomorphic result tallying (encrypted ballot summation without decrypting individual voter choices)

## Running the Website Locally
Open `index.html` directly in any web browser, or run a local web server:
```bash
# Using Python
python3 -m http.server 8080

# Using Node.js
npx serve .
```
Access at: `http://localhost:8080`
