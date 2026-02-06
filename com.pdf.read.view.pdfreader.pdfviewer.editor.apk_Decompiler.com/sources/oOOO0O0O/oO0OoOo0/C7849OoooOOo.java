package oOOO0O0O.oO0OOOo0;

import android.app.Application;
import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.d9;
import com.vungle.ads.VungleWrapperFramework;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.VungleInitializer;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OoooOOo  reason: case insensitive filesystem */
public final class C7849OoooOOo {
    private C7849OoooOOo() {
    }

    public final void deInit(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        C7850OoooOo0.initializer.deInit$vungle_ads_release();
    }

    @C8197BsUTWEAMAI
    @Nullable
    public final String getBiddingToken(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return C7850OoooOo0.vungleInternal.getAvailableBidTokens(context);
    }

    @NotNull
    public final String getSdkVersion() {
        return C7850OoooOo0.vungleInternal.getSdkVersion();
    }

    public final void init(@NotNull Context context, @NotNull String str, @NotNull OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        C8255OooO0o0.OooOOO0(oooOOOO, "callback");
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        VungleInitializer access$getInitializer$cp = C7850OoooOo0.initializer;
        C8255OooO0o0.OooOO0o(context, "appContext");
        access$getInitializer$cp.init(str, context, oooOOOO);
    }

    public final boolean isInitialized() {
        return C7850OoooOo0.initializer.isInitialized();
    }

    public final boolean isInline(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        o0000O00 placement = ConfigManager.INSTANCE.getPlacement(str);
        if (placement != null) {
            return placement.isInline();
        }
        return false;
    }

    public final void setIntegrationName(@NotNull VungleWrapperFramework vungleWrapperFramework, @NotNull String str) {
        C8255OooO0o0.OooOOO0(vungleWrapperFramework, "wrapperFramework");
        C8255OooO0o0.OooOOO0(str, "wrapperFrameworkVersion");
        C7850OoooOo0.initializer.setIntegrationName(vungleWrapperFramework, str);
    }

    public /* synthetic */ C7849OoooOOo(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }

    public final void getBiddingToken(@NotNull Context context, @NotNull OooOO0 oooOO0) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooOO0, "callback");
        C7850OoooOo0.vungleInternal.getAvailableBidTokensAsync(context, oooOO0);
    }
}
