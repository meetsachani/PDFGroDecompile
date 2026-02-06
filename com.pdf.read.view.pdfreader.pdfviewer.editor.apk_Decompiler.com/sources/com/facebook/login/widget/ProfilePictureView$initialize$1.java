package com.facebook.login.widget;

import com.facebook.Profile;
import com.facebook.ProfileTracker;

public final class ProfilePictureView$initialize$1 extends ProfileTracker {
    public final /* synthetic */ ProfilePictureView HISPj7KHQ7;

    public ProfilePictureView$initialize$1(ProfilePictureView profilePictureView) {
        this.HISPj7KHQ7 = profilePictureView;
    }

    public final void HISPj7KHQ7(Profile profile) {
        String id = profile != null ? profile.getId() : null;
        ProfilePictureView profilePictureView = this.HISPj7KHQ7;
        profilePictureView.setProfileId(id);
        profilePictureView.BsUTWEAMAI(true);
    }
}
