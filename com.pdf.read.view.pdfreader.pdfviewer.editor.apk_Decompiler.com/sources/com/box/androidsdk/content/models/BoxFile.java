package com.box.androidsdk.content.models;

import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.foundation.download.database.DownloadModel;

public class BoxFile extends BoxItem {
    public static final String[] a = {"type", "id", "file_version", "sequence_id", DownloadModel.ETAG, "sha1", "name", "created_at", "modified_at", "description", "size", "path_collection", "created_by", "modified_by", "trashed_at", "purged_at", "content_created_at", "content_modified_at", "owned_by", "shared_link", "parent", "item_status", "version_number", "comment_count", "permissions", ShareConstants.MEDIA_EXTENSION, "is_package", "collections"};
    private static final long serialVersionUID = -4732748896882484735L;

    public Long a() {
        return super.a();
    }
}
