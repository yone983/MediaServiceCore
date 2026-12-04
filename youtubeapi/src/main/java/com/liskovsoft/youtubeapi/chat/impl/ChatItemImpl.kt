package com.liskovsoft.youtubeapi.chat.impl

import com.liskovsoft.mediaserviceinterfaces.data.ChatItem
import com.liskovsoft.youtubeapi.chat.gen.LiveChatAction
import com.liskovsoft.youtubeapi.common.models.gen.getOptimalResThumbnailUrl
import com.liskovsoft.youtubeapi.common.models.gen.getText

internal data class ChatItemImpl(val liveChatAction: LiveChatAction): ChatItem {
    private val messageRenderer by lazy {
        liveChatAction.addChatItemAction?.item?.liveChatTextMessageRenderer ?:
        liveChatAction.addBannerToLiveChatCommand?.bannerRenderer?.liveChatBannerRenderer?.contents?.liveChatTextMessageRenderer
    }

    override fun getId(): String? {
        return messageRenderer?.id
    }

    override fun getMessage(): String? {
        return messageRenderer?.message?.getText()
    }

    override fun getAuthorName(): String? {
        return messageRenderer?.authorName?.getText()
    }

    override fun getAuthorPhoto(): String? {
        return messageRenderer?.authorPhoto?.getOptimalResThumbnailUrl()
    }

    // SmartTube Flow
    override fun getAuthorType(): Int {
        var result = ChatItem.AUTHOR_NORMAL
        messageRenderer?.authorBadges?.forEach { badge ->
            val renderer = badge?.liveChatAuthorBadgeRenderer ?: return@forEach
            val type = when {
                renderer.icon?.iconType == "OWNER" -> ChatItem.AUTHOR_OWNER
                renderer.icon?.iconType == "MODERATOR" -> ChatItem.AUTHOR_MODERATOR
                renderer.customThumbnail != null -> ChatItem.AUTHOR_MEMBER
                else -> ChatItem.AUTHOR_NORMAL
            }
            if (type > result) result = type
        }
        return result
    }

    // SmartTube Flow
    override fun getAuthorChannelId(): String? {
        return messageRenderer?.authorExternalChannelId
    }
}
