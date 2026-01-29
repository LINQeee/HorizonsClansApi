package org.linqe.horizonsClans.api.models

import net.kyori.adventure.text.format.NamedTextColor
import java.util.*

data class ClanView(
    val id: UUID,
    val name: String,
    val tag: String,
    val color: NamedTextColor,
    val owner: UUID,
    val balance: Long,
    val isOpen: Boolean
)