package ua.kucher.player.entity

enum class PlayerColorTheme {

    MidnightBlue,
    CrimsonNight,
    EmeraldNight;

    companion object {
        fun fromOrdinalOrDefault(ordinal: Int): PlayerColorTheme {
            return PlayerColorTheme.entries.find { entry ->
                entry.ordinal == ordinal
            } ?: MidnightBlue
        }
    }
}