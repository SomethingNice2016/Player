package ua.kucher.player.entity

enum class PlayerThemeVariant {

    MidnightBlue,
    CrimsonNight,
    EmeraldNight;

    companion object {
        fun fromOrdinalOrDefault(ordinal: Int): PlayerThemeVariant {
            return PlayerThemeVariant.entries.find { entry ->
                entry.ordinal == ordinal
            } ?: MidnightBlue
        }
    }
}