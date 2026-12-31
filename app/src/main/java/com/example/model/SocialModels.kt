package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable

enum class ThemeMode(val label: String) {
    SYSTEM("System"),
    LIGHT("Light"),
    DARK("Dark")
}

@Immutable
data class DevUser(
    val id: String,
    val name: String,
    val handle: String,
    val role: String,
    val bio: String,
    val initials: String,
    val avatarStartHex: Long,
    val avatarEndHex: Long,
    val isVerified: Boolean = true,
    val isOnline: Boolean = true,
    val followersCount: Int = 0,
    val followingCount: Int = 0,
    val skills: List<String> = emptyList(),
    val isFriend: Boolean = false,
    val requestSent: Boolean = false
)

@Immutable
data class StorySlide(
    val id: String,
    val title: String,
    val caption: String,
    val timestamp: String,
    @DrawableRes val drawableRes: Int? = null,
    val gradientStartHex: Long,
    val gradientEndHex: Long
)

@Immutable
data class StoryGroup(
    val id: String,
    val user: DevUser,
    val slides: List<StorySlide>,
    val isViewed: Boolean = false
)

@Immutable
data class Comment(
    val id: String,
    val author: DevUser,
    val text: String,
    val timestamp: String,
    val likes: Int = 0
)

@Immutable
data class SocialPost(
    val id: String,
    val author: DevUser,
    val caption: String,
    val tags: List<String>,
    val category: String,
    @DrawableRes val drawableRes: Int? = null,
    val imageUriString: String? = null,
    val artworkSeed: Int = 0,
    val location: String? = null,
    val timestamp: String,
    val likesCount: Int,
    val isLiked: Boolean = false,
    val isBookmarked: Boolean = false,
    val comments: List<Comment> = emptyList(),
    val sharesCount: Int = 0
)

@Immutable
data class ReelItem(
    val id: String,
    val author: DevUser,
    val title: String,
    val caption: String,
    val audioTrack: String,
    val tags: List<String>,
    @DrawableRes val drawableRes: Int? = null,
    val gradientStartHex: Long,
    val gradientEndHex: Long,
    val durationSeconds: Int = 18,
    val likesCount: Int,
    val isLiked: Boolean = false,
    val isBookmarked: Boolean = false,
    val comments: List<Comment> = emptyList(),
    val sharesCount: Int = 0
)

@Immutable
data class FriendRequest(
    val id: String,
    val user: DevUser,
    val mutualCount: Int,
    val note: String,
    val timestamp: String
)

@Immutable
data class ChatMessage(
    val id: String,
    val senderId: String,
    val text: String,
    val timestamp: String,
    val reaction: String? = null
)

@Immutable
data class ChatThread(
    val id: String,
    val participant: DevUser,
    val messages: List<ChatMessage>,
    val unreadCount: Int = 0
)

enum class NotificationType {
    LIKE,
    COMMENT,
    FRIEND_REQUEST,
    MENTION
}

@Immutable
data class AppNotification(
    val id: String,
    val type: NotificationType,
    val actor: DevUser,
    val message: String,
    val timestamp: String,
    val isRead: Boolean = false,
    val relatedPostId: String? = null,
    val relatedRequestId: String? = null
)

@Immutable
data class UserSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val highGlassIntensity: Boolean = true,
    val privateAccount: Boolean = false,
    val showOnlineStatus: Boolean = true,
    val notifyLikes: Boolean = true,
    val notifyComments: Boolean = true,
    val notifyRequests: Boolean = true,
    val displayName: String = "Alex Rivera",
    val bio: String = "Mobile UI Architect crafting Liquid Glass interfaces, Kotlin Multiplatform tools, and spatial motion."
)
