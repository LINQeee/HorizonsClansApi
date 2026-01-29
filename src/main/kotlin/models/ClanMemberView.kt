package org.linqe.horizonsClans.api.models

import java.util.*

data class ClanMemberView(
    val playerId: UUID,
    val clanId: UUID,
    val rank: MemberRank
)

enum class MemberRank {
    OWNER,
    ADMIN,
    MEMBER
}