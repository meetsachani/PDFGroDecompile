package com.box.androidsdk.content.models;

import com.facebook.appevents.integrity.IntegrityManager;

public class BoxUser extends BoxCollaborator {
    public static final String[] a = {"type", "id", "name", "login", "created_at", "modified_at", "role", "language", "timezone", "space_amount", "space_used", "max_upload_size", "tracking_codes", "can_see_managed_users", "is_sync_enabled", "is_external_collab_restricted", "status", "job_title", "phone", IntegrityManager.INTEGRITY_TYPE_ADDRESS, "avatar_url", "is_exempt_from_device_limits", "is_exempt_from_login_verification", "enterprise", "hostname", "my_tags"};
    private static final long serialVersionUID = -9176113409457879123L;

    public String d() {
        return g("login");
    }
}
