package com.ironsource;

import android.app.Activity;
import com.artifex.sonui.editor.R;
import com.ironsource.h1;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class hd implements pd {
    @NotNull
    private final hm a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f4812b;
    @NotNull
    private final LevelPlayAdInfo c;

    public enum a {
        Created,
        Closed,
        Expired,
        ShowFailed,
        LoadFailed
    }

    public hd(@NotNull hm hmVar, @NotNull a aVar) {
        C8255OooO0o0.OooOOO0(hmVar, "adInternal");
        C8255OooO0o0.OooOOO0(aVar, "status");
        this.a = hmVar;
        this.f4812b = aVar;
        String uuid = hmVar.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        this.c = new LevelPlayAdInfo(uuid, hmVar.i(), hmVar.e().toString(), (ImpressionData) null, (cn) null, (LevelPlayAdSize) null, (String) null, R.styleable.AppCompatTheme_windowNoTitle, (C8263OyIbF7L6XB) null);
    }

    private final boolean e() {
        if (this.a.i().length() == 0) {
            hm hmVar = this.a;
            String uuid = this.a.f().toString();
            C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
            hm.a(hmVar, new LevelPlayAdError(uuid, this.a.i(), LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED, "Ad unit ID should be specified"), 0, 2, (Object) null);
            return false;
        } else if (!this.a.g().g()) {
            hm hmVar2 = this.a;
            String uuid2 = this.a.f().toString();
            C8255OooO0o0.OooOO0o(uuid2, "adInternal.adId.toString()");
            hm.a(hmVar2, new LevelPlayAdError(uuid2, this.a.i(), LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, "Load must be called after init success callback"), 0, 2, (Object) null);
            return false;
        } else {
            fm a2 = this.a.m().t().a();
            if (a2 != null && a2.a(this.a.i(), this.a.e())) {
                return true;
            }
            hm hmVar3 = this.a;
            String uuid3 = this.a.f().toString();
            C8255OooO0o0.OooOO0o(uuid3, "adInternal.adId.toString()");
            hm.a(hmVar3, new LevelPlayAdError(uuid3, this.a.i(), LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID, "Invalid ad unit id"), 0, 2, (Object) null);
            return false;
        }
    }

    public void a() {
        hm hmVar = this.a;
        hmVar.a("onAdExpired on " + this.f4812b + " state");
    }

    public void b() {
        hm hmVar = this.a;
        hmVar.a("onAdDisplayed on " + this.f4812b + " state");
    }

    @NotNull
    public LevelPlayAdInfo c() {
        return this.c;
    }

    @NotNull
    public h1 d() {
        return new h1.a(this.f4812b == a.Expired ? "ad is invalid due to loading time" : "load ad was not called");
    }

    public void loadAd() {
        if (e()) {
            this.a.p();
        }
    }

    public void onAdClicked() {
        hm hmVar = this.a;
        hmVar.a("onAdClicked on " + this.f4812b + " state");
    }

    public void onAdClosed() {
        hm hmVar = this.a;
        hmVar.a("onAdClosed on " + this.f4812b + " state");
    }

    public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        hm hmVar = this.a;
        hmVar.a("onAdInfoChanged on " + this.f4812b + " state");
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        hm hmVar = this.a;
        hmVar.a("onAdLoadFailed on " + this.f4812b + " state with error: " + levelPlayAdError.getErrorMessage());
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        hm hmVar = this.a;
        hmVar.a("onAdLoaded on " + this.f4812b + " state");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd(hm hmVar, a aVar, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(hmVar, (i & 2) != 0 ? a.Created : aVar);
    }

    public void a(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        String str2 = this.f4812b == a.Expired ? "Show called on expired ad" : "Show called before load success";
        String uuid = this.a.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(uuid, this.a.i(), LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, str2), this.c);
    }

    public void a(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        hm hmVar = this.a;
        hmVar.a("onAdDisplayFailed on " + this.f4812b + " state with error: " + levelPlayAdError.getErrorMessage());
    }
}
