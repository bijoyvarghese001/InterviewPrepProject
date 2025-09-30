package life.league.challenge.kotlin.data.mapper

import life.league.challenge.kotlin.data.local.entity.PostEntity
import life.league.challenge.kotlin.data.model.Post

fun Post.toEntity() = PostEntity(id!!, userId!!, title!!, body!!)
fun PostEntity.toDomain() = Post(id, userId, title, body)


