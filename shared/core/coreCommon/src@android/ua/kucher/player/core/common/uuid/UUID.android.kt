package ua.kucher.player.core.common.uuid

import java.util.UUID

actual fun uuid(): String {
    return UUID.randomUUID().toString()
}