package com.example.ui.navigation

enum class VotingScreen {
    SPLASH,
    LANGUAGE_SELECTION,
    WELCOME,
    REGISTRATION,
    FACE_REGISTRATION,
    OTP_VERIFICATION,
    LOGIN,
    DASHBOARD,
    ELECTION_INFO,
    IDENTITY_VERIFICATION,
    VOTING_PAGE,
    BLOCKCHAIN_SUBMISSION,
    VOTE_SUCCESS,
    ELECTION_HISTORY,
    HELP_CENTER,
    SETTINGS,
    NOTIFICATIONS,
    RURAL_BOOTH,
    OVERSEAS_NRI,
    ADMIN_PANEL,
    BLOCKCHAIN_EXPLORER,
    WEB_PORTAL
}

enum class VotingLanguage(val displayName: String, val nativeName: String, val code: String) {
    ENGLISH("English", "English", "en"),
    HINDI("Hindi", "हिन्दी", "hi"),
    KANNADA("Kannada", "ಕನ್ನಡ", "kn"),
    TAMIL("Tamil", "தமிழ்", "ta"),
    TELUGU("Telugu", "తెలుగు", "te"),
    BENGALI("Bengali", "বাংলা", "bn"),
    MARATHI("Marathi", "मराठी", "mr")
}
