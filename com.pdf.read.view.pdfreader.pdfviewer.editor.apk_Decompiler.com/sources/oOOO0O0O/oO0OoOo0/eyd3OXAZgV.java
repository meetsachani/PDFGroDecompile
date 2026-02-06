package oOOO0O0O.oO0OOOo0;

import com.mbridge.msdk.MBridgeConstans;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class eyd3OXAZgV {
    public static final int AUTO_ROTATE = 2;
    @NotNull
    public static final C7858Wja3o2vx62 Companion = new C7858Wja3o2vx62((C8263OyIbF7L6XB) null);
    public static final int IMMEDIATE_BACK = 2;
    public static final int LANDSCAPE = 1;
    public static final int PORTRAIT = 0;
    @NotNull
    private static final String WATERMARK = "WATERMARK";
    private int adOrientation = 2;
    @NotNull
    private Map<String, String> extras = new LinkedHashMap();
    private int settings;

    public static /* synthetic */ void getAdOrientation$annotations() {
    }

    public final int getAdOrientation() {
        return this.adOrientation;
    }

    public final int getSettings() {
        return this.settings;
    }

    @Nullable
    public final String getWatermark$vungle_ads_release() {
        return this.extras.get(WATERMARK);
    }

    public final void setAdOrientation(int i) {
        this.adOrientation = i;
    }

    public final void setBackButtonImmediatelyEnabled(boolean z) {
        this.settings = z ? this.settings | 2 : this.settings & -3;
    }

    public final void setWatermark(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, MBridgeConstans.EXTRA_KEY_WM);
        this.extras.put(WATERMARK, str);
    }
}
