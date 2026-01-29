package org.linqe.horizonsClans.api

import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.entity.Player
import org.bukkit.event.Event
import org.bukkit.event.HandlerList
import org.linqe.horizonsClans.api.models.ClanView
import java.util.UUID

class ClanCreateEvent(
    val clanId: UUID,
    val owner: UUID,
    val name: String,
    val tag: String
) : Event() {
    companion object {
        private val handlers = HandlerList()
        @JvmStatic
        fun getHandlerList() = handlers
    }

    override fun getHandlers(): HandlerList = ClanCreateEvent.handlers
}

class ClanDisbandEvent(
    val clan: ClanView,
    val onlineMembers: List<Player>
) : Event() {
    companion object {
        private val handlers = HandlerList()
        @JvmStatic
        fun getHandlerList() = handlers
    }

    override fun getHandlers(): HandlerList = ClanDisbandEvent.handlers
}

class ClanJoinEvent(
    val clanId: UUID,
    val playerId: UUID
) : Event() {
    companion object {
        private val handlers = HandlerList()
        @JvmStatic
        fun getHandlerList() = handlers
    }

    override fun getHandlers(): HandlerList = ClanJoinEvent.handlers
}

class ClanLeaveEvent(
    val clanId: UUID,
    val playerId: UUID
) : Event() {
    companion object {
        private val handlers = HandlerList()
        @JvmStatic
        fun getHandlerList() = handlers
    }

    override fun getHandlers(): HandlerList = ClanLeaveEvent.handlers
}

class ClanTagChangeEvent(
    val clanId: UUID,
    val oldTag: String,
    val newTag: String
) : Event() {
    companion object {
        private val handlers = HandlerList()
        @JvmStatic
        fun getHandlerList() = handlers
    }

    override fun getHandlers(): HandlerList = ClanTagChangeEvent.handlers
}

class ClanColorChangeEvent(
    val clanId: UUID,
    val oldColor: NamedTextColor,
    val newColor: NamedTextColor
) : Event() {
    companion object {
        private val handlers = HandlerList()
        @JvmStatic
        fun getHandlerList() = handlers
    }

    override fun getHandlers(): HandlerList = ClanColorChangeEvent.handlers
}

class ClanRenameEvent(
    val clanId: UUID,
    val oldName: String,
    val newName: String
) : Event() {
    companion object {
        private val handlers = HandlerList()
        @JvmStatic
        fun getHandlerList() = handlers
    }

    override fun getHandlers(): HandlerList = ClanRenameEvent.handlers
}