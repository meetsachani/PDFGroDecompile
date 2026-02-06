package com.ironsource;

import android.app.Activity;
import com.artifex.sonui.editor.R;
import com.ironsource.h1;
import com.ironsource.hd;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class md implements pd {
    @NotNull
    private final hm a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final s9 f4913b;
    private final long c;
    @NotNull
    private final LevelPlayAdInfo d;

    public md(@NotNull hm hmVar, @NotNull s9 s9Var) {
        C8255OooO0o0.OooOOO0(hmVar, "adInternal");
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        this.a = hmVar;
        this.f4913b = s9Var;
        this.c = s9Var.a();
        String uuid = hmVar.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        this.d = new LevelPlayAdInfo(uuid, hmVar.i(), hmVar.e().toString(), (ImpressionData) null, (cn) null, (LevelPlayAdSize) null, (String) null, R.styleable.AppCompatTheme_windowNoTitle, (C8263OyIbF7L6XB) null);
    }

    public void a() {
        this.a.a("onAdExpired on loading state");
    }

    public void b() {
        this.a.a("onAdDisplayed on loading state");
    }

    @NotNull
    public LevelPlayAdInfo c() {
        return this.d;
    }

    @NotNull
    public h1 d() {
        return new h1.a("Ad is loading");
    }

    public void loadAd() {
        String uuid = this.a.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(uuid, this.a.i(), LevelPlayAdError.ERROR_CODE_LOAD_FAILED_ALREADY_CALLED, "Load is already called"), this.f4913b.a() - this.c);
    }

    public void onAdClicked() {
        this.a.a("onAdClicked on loading state");
    }

    public void onAdClosed() {
        this.a.a("onAdClosed on loading state");
    }

    public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("onAdInfoChanged on loading state");
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        this.a.a(levelPlayAdError, this.f4913b.a() - this.c);
        this.a.a(hd.a.LoadFailed);
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        hm hmVar = this.a;
        hmVar.a((pd) new ld(hmVar, levelPlayAdInfo, this.f4913b));
        this.a.a(levelPlayAdInfo);
    }

    public void a(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        String uuid = this.a.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(uuid, this.a.i(), LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show is called while loading ad"), this.d);
    }

    public void a(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        hm hmVar = this.a;
        hmVar.a("onAdDisplayFailed on loading state with error: " + levelPlayAdError.getErrorMessage());
    }
}
