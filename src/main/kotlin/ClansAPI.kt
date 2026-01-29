package org.linqe.horizonsClans.api

import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.OfflinePlayer
import org.bukkit.entity.Player
import org.linqe.horizonsClans.api.models.ClanMemberView
import org.linqe.horizonsClans.api.models.ClanView
import java.util.*

interface ClansAPI {

    /* ===== READ ===== */

    fun getClan(id: UUID): ClanView?
    fun getClanByName(name: String): ClanView?
    fun getClanByTag(tag: String): ClanView?
    fun getClanByPlayer(playerId: UUID): ClanView?
    fun getClan(player: OfflinePlayer): ClanView?
    fun getAllClans(): List<ClanView>

    fun getOnlineMembers(clanId: UUID): List<Player>
    fun getMember(playerId: UUID): ClanMemberView?
    fun getMember(player: OfflinePlayer): ClanMemberView?
    fun getMembers(clanId: UUID): List<ClanMemberView>

    /* ===== ACTIONS ===== */

    fun createClan(name: String, tag: String, owner: UUID): ClanView

    fun disbandClan(clanId: UUID)

    fun setBalance(clanId: UUID, amount: Long)
    fun addBalance(clanId: UUID, amount: Long)

    fun updateName(clanId: UUID, name: String)
    fun updateTag(clanId: UUID, tag: String)
    fun updateColor(clanId: UUID, color: NamedTextColor)

    fun promote(playerId: UUID)
    fun demote(playerId: UUID)

    fun kick(clanId: UUID, playerId: UUID)
    fun join(clanId: UUID, playerId: UUID)
    fun ban(clanId: UUID, playerId: UUID)
    fun unban(clanId: UUID, playerId: UUID)
    fun hasBan(clanId: UUID, playerId: UUID): Boolean
}

