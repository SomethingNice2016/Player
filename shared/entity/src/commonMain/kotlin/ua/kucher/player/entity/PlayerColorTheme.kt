package ua.kucher.player.entity

enum class PlayerColorTheme {

    BLUE, RED, GREEN;

    companion object {
        fun fromOrdinalOrDefault(ordinal: Int): PlayerColorTheme {
            return PlayerColorTheme.entries.find { entry ->
                entry.ordinal == ordinal
            } ?: BLUE
        }
    }
}