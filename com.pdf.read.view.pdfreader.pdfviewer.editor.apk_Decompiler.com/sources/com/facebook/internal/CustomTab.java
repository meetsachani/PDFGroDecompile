package com.facebook.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.CustomTabPrefetchHelper;
import java.util.ArrayList;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.o000oOoO.C1658OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CustomTab {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private Uri uri;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public Uri getURIForAction(@NotNull String str, @Nullable Bundle bundle) {
            C8255OooO0o0.OooOOO0(str, "action");
            String dialogAuthority = ServerProtocol.getDialogAuthority();
            return Utility.buildUri(dialogAuthority, FacebookSdk.getGraphApiVersion() + "/dialog/" + str, bundle);
        }
    }

    public CustomTab(@NotNull String str, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(str, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        GamingAction[] values = GamingAction.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (GamingAction rawValue : values) {
            arrayList.add(rawValue.getRawValue());
        }
        this.uri = arrayList.contains(str) ? Utility.buildUri(ServerProtocol.getGamingDialogAuthority(), "/dialog/".concat(str), bundle) : Companion.getURIForAction(str, bundle);
    }

    @NotNull
    public static Uri getURIForAction(@NotNull String str, @Nullable Bundle bundle) {
        Class<CustomTab> cls = CustomTab.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return Companion.getURIForAction(str, bundle);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final void HISPj7KHQ7(Uri uri2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(uri2, "<set-?>");
                this.uri = uri2;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final boolean openCustomTab(@NotNull Activity activity, @Nullable String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(activity, "activity");
            C1658OooO0oO HISPj7KHQ7 = new C1656OooO0o(CustomTabPrefetchHelper.Companion.getPreparedSessionOnce()).HISPj7KHQ7();
            HISPj7KHQ7.HISPj7KHQ7.setPackage(str);
            try {
                HISPj7KHQ7.HISPj7KHQ7(activity, this.uri);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }
}
