package com.liskovsoft.mediaserviceinterfaces.data;

public interface ChatItem {
    // SmartTube Flow: author types (used by the flowing comments)
    int AUTHOR_NORMAL = 0;
    int AUTHOR_MEMBER = 1;
    int AUTHOR_MODERATOR = 2;
    int AUTHOR_OWNER = 3;

    String getId();
    String getMessage();
    String getAuthorName();
    String getAuthorPhoto();
    /** SmartTube Flow: one of AUTHOR_* constants */
    int getAuthorType();
    /** SmartTube Flow: author's channel id (UC...) */
    String getAuthorChannelId();
}
