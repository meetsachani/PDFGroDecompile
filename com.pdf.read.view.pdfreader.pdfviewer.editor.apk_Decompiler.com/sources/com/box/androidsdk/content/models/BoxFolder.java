package com.box.androidsdk.content.models;

import com.mbridge.msdk.foundation.download.database.DownloadModel;

public class BoxFolder extends BoxItem {
    public static final String[] a = {"type", "sha1", "id", "sequence_id", DownloadModel.ETAG, "name", "created_at", "modified_at", "description", "size", "path_collection", "created_by", "modified_by", "trashed_at", "purged_at", "content_created_at", "content_modified_at", "owned_by", "shared_link", "folder_upload_email", "parent", "item_status", "item_collection", "sync_state", "has_collaborations", "permissions", "can_non_owners_invite", "is_externally_owned", "allowed_invitee_roles", "collections"};
    private static final long serialVersionUID = 8020073615785970254L;

    public Long a() {
        return super.a();
    }
}
