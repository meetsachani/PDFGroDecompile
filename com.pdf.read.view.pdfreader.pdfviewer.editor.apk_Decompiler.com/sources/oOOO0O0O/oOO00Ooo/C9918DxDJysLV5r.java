package oOOO0O0O.oOo00ooo;

import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.oO00oO0.C7450OooOo0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00ooo.DxDJysLV5r  reason: case insensitive filesystem */
public interface C9918DxDJysLV5r {
    @NotNull
    public static final C9921eyd3OXAZgV Companion = C9921eyd3OXAZgV.$$INSTANCE;
    @NotNull
    public static final String MANUFACTURER_AMAZON = "Amazon";

    @Nullable
    C7450OooOo0O getAdvertisingInfo();

    @Nullable
    String getAppSetId();

    @Nullable
    Integer getAppSetIdScope();

    long getBuildTime();

    @NotNull
    String getCarrierName();

    long getLastBootTime();

    long getOSInstallationTime();

    @Nullable
    String getUserAgent();

    void getUserAgentLazy(@NotNull C1505Wja3o2vx62 wja3o2vx62);

    float getVolumeLevel();

    boolean isBatterySaverEnabled();

    boolean isSdCardPresent();

    boolean isSideLoaded();

    boolean isSilentModeEnabled();

    boolean isSoundEnabled();
}
