package life.league.challenge.kotlin.data.mapper

import life.league.challenge.kotlin.data.local.entity.UserEntity
import life.league.challenge.kotlin.data.model.User

fun User.toEntity() = UserEntity(id!!, name!!, avatar!!)
fun UserEntity.toDomain() = User(id, avatar, name)