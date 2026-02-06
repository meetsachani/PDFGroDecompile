package com.facebook;

import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.internal.Utility;
import com.ironsource.m5;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProfileManager {
    @NotNull
    public static final String ACTION_CURRENT_PROFILE_CHANGED = "com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED";
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String EXTRA_NEW_PROFILE = "com.facebook.sdk.EXTRA_NEW_PROFILE";
    @NotNull
    public static final String EXTRA_OLD_PROFILE = "com.facebook.sdk.EXTRA_OLD_PROFILE";
    /* access modifiers changed from: private */
    public static volatile ProfileManager instance;
    @Nullable
    private Profile currentProfileField;
    @NotNull
    private final LocalBroadcastManager localBroadcastManager;
    @NotNull
    private final ProfileCache profileCache;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final synchronized ProfileManager getInstance() {
            ProfileManager access$getInstance$cp;
            try {
                if (ProfileManager.instance == null) {
                    LocalBroadcastManager instance = LocalBroadcastManager.getInstance(FacebookSdk.getApplicationContext());
                    C8255OooO0o0.OooOO0o(instance, "getInstance(applicationContext)");
                    ProfileManager.instance = new ProfileManager(instance, new ProfileCache());
                }
                access$getInstance$cp = ProfileManager.instance;
                if (access$getInstance$cp == null) {
                    C8255OooO0o0.Ooooo00(m5.p);
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
            return access$getInstance$cp;
        }
    }

    public ProfileManager(@NotNull LocalBroadcastManager localBroadcastManager2, @NotNull ProfileCache profileCache2) {
        C8255OooO0o0.OooOOO0(localBroadcastManager2, "localBroadcastManager");
        C8255OooO0o0.OooOOO0(profileCache2, "profileCache");
        this.localBroadcastManager = localBroadcastManager2;
        this.profileCache = profileCache2;
    }

    @NotNull
    public static final synchronized ProfileManager getInstance() {
        ProfileManager instance2;
        synchronized (ProfileManager.class) {
            instance2 = Companion.getInstance();
        }
        return instance2;
    }

    public final void HISPj7KHQ7(Profile profile, boolean z) {
        Profile profile2 = this.currentProfileField;
        this.currentProfileField = profile;
        if (z) {
            if (profile != null) {
                this.profileCache.save(profile);
            } else {
                this.profileCache.clear();
            }
        }
        if (!Utility.areObjectsEqual(profile2, profile)) {
            Intent intent = new Intent(ACTION_CURRENT_PROFILE_CHANGED);
            intent.putExtra(EXTRA_OLD_PROFILE, profile2);
            intent.putExtra(EXTRA_NEW_PROFILE, profile);
            this.localBroadcastManager.sendBroadcast(intent);
        }
    }

    @Nullable
    public final Profile getCurrentProfile() {
        return this.currentProfileField;
    }

    public final boolean loadCurrentProfile() {
        Profile load = this.profileCache.load();
        if (load == null) {
            return false;
        }
        HISPj7KHQ7(load, false);
        return true;
    }

    public final void setCurrentProfile(@Nullable Profile profile) {
        HISPj7KHQ7(profile, true);
    }
}
