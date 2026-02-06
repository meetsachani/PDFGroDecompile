package oOOO0O0O.oO0OOOo0;

import android.content.Context;
import com.google.logging.type.LogSeverity;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OoooOOO  reason: case insensitive filesystem */
public final class C7848OoooOOO {
    @NotNull
    public static final C7848OoooOOO BANNER = new C7848OoooOOO(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    @NotNull
    public static final C7848OoooOOO BANNER_LEADERBOARD = new C7848OoooOOO(728, 90);
    @NotNull
    public static final C7848OoooOOO BANNER_SHORT = new C7848OoooOOO(LogSeverity.NOTICE_VALUE, 50);
    @NotNull
    public static final o000oOoO Companion = new o000oOoO((C8263OyIbF7L6XB) null);
    @NotNull
    public static final C7848OoooOOO MREC = new C7848OoooOOO(LogSeverity.NOTICE_VALUE, 250);
    private final int height;
    private boolean isAdaptiveHeight;
    private boolean isAdaptiveWidth;
    private final int width;

    public C7848OoooOOO(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    @NotNull
    public static final C7848OoooOOO getAdSizeWithWidth(@NotNull Context context, int i) {
        return Companion.getAdSizeWithWidth(context, i);
    }

    @NotNull
    public static final C7848OoooOOO getAdSizeWithWidthAndHeight(int i, int i2) {
        return Companion.getAdSizeWithWidthAndHeight(i, i2);
    }

    @NotNull
    public static final C7848OoooOOO getValidAdSizeFromSize(int i, int i2, @NotNull String str) {
        return Companion.getValidAdSizeFromSize(i, i2, str);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAdaptiveHeight$vungle_ads_release() {
        return this.isAdaptiveHeight;
    }

    public final boolean isAdaptiveWidth$vungle_ads_release() {
        return this.isAdaptiveWidth;
    }

    public final boolean isValidSize$vungle_ads_release() {
        return this.width >= 0 && this.height >= 0;
    }

    public final void setAdaptiveHeight$vungle_ads_release(boolean z) {
        this.isAdaptiveHeight = z;
    }

    public final void setAdaptiveWidth$vungle_ads_release(boolean z) {
        this.isAdaptiveWidth = z;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("VungleAdSize(width=");
        sb.append(this.width);
        sb.append(", height=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.height, ')');
    }
}
