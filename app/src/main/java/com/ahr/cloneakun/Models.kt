package com.ahr.cloneakun

object Category {
    const val AI = "AI"
    const val SOSMED = "SOSMED"
    const val AKUN = "AKUN"
}

data class ServicePreset(
    val name: String,
    val url: String,
    val category: String,
    val badge: String,
    val color: String
)

object Presets {
    val ALL = listOf(
        ServicePreset("FreeLLMAPI", "http://localhost:5173/keys", Category.AI, "FL", "#7C3AED"),
        ServicePreset("Lemo Opuscar", "https://github.com/lemolab", Category.AI, "LO", "#2563EB"),
        ServicePreset("Ponytail", "https://github.com/DietrichGebert/ponytail", Category.AI, "PT", "#10A37F"),
        ServicePreset("Agent-Reach", "https://github.com/Panniantong/Agent-Reach", Category.AKUN, "AR", "#F59E0B"),
        ServicePreset("SkillSpector", "https://github.com/openclaw/SkillSpector", Category.AKUN, "SS", "#EF4444"),
        ServicePreset("Muse AI", "https://muse.ai", Category.AI, "M", "#2563EB"),
        ServicePreset("ChatGPT", "https://chatgpt.com", Category.AI, "C", "#10A37F"),
        ServicePreset("Gemini", "https://gemini.google.com", Category.AI, "G", "#4285F4"),
        ServicePreset("Claude", "https://claude.ai", Category.AI, "Cl", "#D97757"),
        ServicePreset("TikTok", "https://www.tiktok.com", Category.SOSMED, "T", "#111111"),
        ServicePreset("Instagram", "https://www.instagram.com", Category.SOSMED, "Ig", "#C13584"),
        ServicePreset("Facebook", "https://www.facebook.com", Category.SOSMED, "f", "#1877F2"),
        ServicePreset("WhatsApp Web", "https://web.whatsapp.com", Category.SOSMED, "W", "#25D366")
    )
}
