package oOOO0O0O.oO0OOOo0;

import android.content.Context;
import com.vungle.ads.VungleWrapperFramework;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.VungleInternal;
import oOOO0O0O.oO00o0oO.cWbN6pumKk;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OoooOo0  reason: case insensitive filesystem */
public final class C7850OoooOo0 {
    @NotNull
    public static final C7849OoooOOo Companion = new C7849OoooOOo((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String TAG = "VungleAds";
    @NotNull
    public static final cWbN6pumKk firstPartyData = new cWbN6pumKk();
    /* access modifiers changed from: private */
    @NotNull
    public static VungleInitializer initializer = new VungleInitializer();
    /* access modifiers changed from: private */
    @NotNull
    public static VungleInternal vungleInternal = new VungleInternal();

    public static final void deInit(@NotNull Context context) {
        Companion.deInit(context);
    }

    @C8197BsUTWEAMAI
    @Nullable
    public static final String getBiddingToken(@NotNull Context context) {
        return Companion.getBiddingToken(context);
    }

    @NotNull
    public static final String getSdkVersion() {
        return Companion.getSdkVersion();
    }

    public static final void init(@NotNull Context context, @NotNull String str, @NotNull OooOOOO oooOOOO) {
        Companion.init(context, str, oooOOOO);
    }

    public static final boolean isInitialized() {
        return Companion.isInitialized();
    }

    public static final boolean isInline(@NotNull String str) {
        return Companion.isInline(str);
    }

    public static final void setIntegrationName(@NotNull VungleWrapperFramework vungleWrapperFramework, @NotNull String str) {
        Companion.setIntegrationName(vungleWrapperFramework, str);
    }

    public static final void getBiddingToken(@NotNull Context context, @NotNull OooOO0 oooOO0) {
        Companion.getBiddingToken(context, oooOO0);
    }
}
