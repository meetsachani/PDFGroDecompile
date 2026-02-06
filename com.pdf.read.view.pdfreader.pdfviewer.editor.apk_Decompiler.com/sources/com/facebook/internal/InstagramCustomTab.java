package com.facebook.internal;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.login.CustomTabLoginMethodHandler;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InstagramCustomTab extends CustomTab {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final Uri getURIForAction(@NotNull String str, @Nullable Bundle bundle) {
            C8255OooO0o0.OooOOO0(str, "action");
            if (str.equals(CustomTabLoginMethodHandler.OAUTH_DIALOG)) {
                return Utility.buildUri(ServerProtocol.getInstagramDialogAuthority(), ServerProtocol.INSTAGRAM_OAUTH_PATH, bundle);
            }
            String instagramDialogAuthority = ServerProtocol.getInstagramDialogAuthority();
            return Utility.buildUri(instagramDialogAuthority, FacebookSdk.getGraphApiVersion() + "/dialog/" + str, bundle);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InstagramCustomTab(@NotNull String str, @Nullable Bundle bundle) {
        super(str, bundle);
        C8255OooO0o0.OooOOO0(str, "action");
        HISPj7KHQ7(Companion.getURIForAction(str, bundle == null ? new Bundle() : bundle));
    }
}
