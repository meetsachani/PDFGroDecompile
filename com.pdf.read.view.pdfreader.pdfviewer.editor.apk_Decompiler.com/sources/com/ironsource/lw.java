package com.ironsource;

import androidx.annotation.NonNull;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.jetbrains.annotations.NotNull;

public class lw {
    private final c2 a;

    public lw(c2 c2Var) {
        this.a = c2Var;
    }

    private String a(long j, long j2, long j3) {
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("interval: ", ", remainingTime: ", j);
        OooOO0o.append(j2);
        OooOO0o.append(", timePassed: ");
        OooOO0o.append(j3);
        return OooOO0o.toString();
    }

    public void b() {
        this.a.a(z1.TROUBLESHOOT_LOAD, (Map<String, Object>) null);
    }

    public void c() {
        this.a.a(z1.TROUBLESHOOT_LOAD_SUCCESS, (Map<String, Object>) null);
    }

    public void d() {
        this.a.a(z1.TROUBLESHOOT_SHOW, (Map<String, Object>) null);
    }

    public void e() {
        this.a.a(z1.TROUBLESHOOT_SHOW_SUCCESS, (Map<String, Object>) null);
    }

    public void f(@NotNull String str) {
        this.a.a(z1.TROUBLESHOOT_ILLEGAL_STATE, C3038OoooO.OooO0oo("reason", str));
    }

    public void g(String str) {
        this.a.a(z1.TROUBLESHOOT_INTERNAL_ERROR, C3038OoooO.OooO0oo("reason", str));
    }

    public void h(@NotNull String str) {
        this.a.a(z1.TROUBLESHOOT_LOAD_SKIPPED, C3038OoooO.OooO0oo("reason", str));
    }

    public void i(String str) {
        this.a.a(z1.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, C3038OoooO.OooO0oo("reason", str));
    }

    public void j(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, C3038OoooO.OooO0oo("reason", str));
    }

    public void k(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, C3038OoooO.OooO0oo("reason", str));
    }

    public void l(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_CLOSED, C3038OoooO.OooO0oo("reason", str));
    }

    public void m(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, C3038OoooO.OooO0oo("reason", str));
    }

    public void n(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, C3038OoooO.OooO0oo("reason", str));
    }

    public void o(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, C3038OoooO.OooO0oo("reason", str));
    }

    public void p(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, C3038OoooO.OooO0oo("reason", str));
    }

    public void q(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_OPENED, C3038OoooO.OooO0oo("reason", str));
    }

    public void r(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_RELOAD_FAILED, C3038OoooO.OooO0oo("reason", str));
    }

    public void s(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_RELOAD_SUCCESS, C3038OoooO.OooO0oo("reason", str));
    }

    public void t(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, C3038OoooO.OooO0oo("reason", str));
    }

    public void u(String str) {
        this.a.a(z1.TROUBLESHOOT_UNEXPECTED_TIMEOUT, C3038OoooO.OooO0oo("reason", str));
    }

    public void v(String str) {
        this.a.a(z1.TROUBLESHOOT_WATERFALL_OVERHEAD, C3038OoooO.OooO0oo("reason", str));
    }

    public void b(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        hashMap.put("reason", str);
        this.a.a(z1.TROUBLESHOOT_LOAD_FAILED, hashMap);
    }

    public void c(String str) {
        this.a.a(z1.TROUBLESHOOT_BN_RELOAD_EXCEPTION, C3038OoooO.OooO0oo("reason", str));
    }

    public void d(String str) {
        this.a.a(z1.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_PAUSE, C3038OoooO.OooO0oo("reason", str));
    }

    public void e(String str) {
        this.a.a(z1.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_RESUME, C3038OoooO.OooO0oo("reason", str));
    }

    public void b(String str) {
        this.a.a(z1.TROUBLESHOOT_IMPRESSION_TIMEOUT, C3038OoooO.OooO0oo("reason", str));
    }

    public void a() {
        this.a.a(z1.TROUBLESHOOT_DISPOSE, (Map<String, Object>) null);
    }

    public void a(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        hashMap.put("reason", str);
        this.a.a(z1.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, hashMap);
    }

    public void b(String str, long j, long j2, long j3) {
        HashMap OooO0oo = C3038OoooO.OooO0oo("reason", str);
        OooO0oo.put(IronSourceConstants.EVENTS_EXT1, a(j, j2, j3));
        this.a.a(z1.TROUBLESHOOT_BANNER_REFRESH_RESUMED, OooO0oo);
    }

    public void a(int i, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i));
        hashMap.put("reason", str);
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str2);
        this.a.a(z1.TROUBLESHOOT_NOTIFICATION_ERROR, hashMap);
    }

    public void a(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        this.a.a(z1.TROUBLESHOOT_BANNER_REFRESH_ANIMATED, hashMap);
    }

    public void a(long j, long j2, @NotNull String str) {
        HashMap hashMap = new HashMap();
        Locale locale = Locale.ENGLISH;
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("refreshDuration=", ";notVisibleDuration=", j);
        OooOO0o.append(j2);
        OooOO0o.append(";reason=");
        OooOO0o.append(str);
        hashMap.put(IronSourceConstants.EVENTS_EXT1, OooOO0o.toString());
        this.a.a(z1.TROUBLESHOOT_RELOAD, hashMap);
    }

    public void a(LevelPlayAdError levelPlayAdError) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(levelPlayAdError.getErrorCode()));
        hashMap.put("reason", levelPlayAdError.getErrorMessage());
        this.a.a(z1.TROUBLESHOOT_SHOW_FAILED, hashMap);
    }

    public void a(@NonNull LevelPlayAdInfo levelPlayAdInfo, @NonNull LevelPlayAdInfo levelPlayAdInfo2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, String.format(Locale.ENGLISH, "oldAdNetwork=%s;oldInstanceId=%s;oldRevenue=%.3f;oldPrecision=%s;newAdNetwork=%s;newInstanceId=%s;newRevenue=%.3f;newPrecision=%s;delta=%.3f", new Object[]{levelPlayAdInfo.getAdNetwork(), levelPlayAdInfo.getInstanceId(), Double.valueOf(levelPlayAdInfo.getRevenue()), levelPlayAdInfo.getPrecision(), levelPlayAdInfo2.getAdNetwork(), levelPlayAdInfo2.getInstanceId(), Double.valueOf(levelPlayAdInfo2.getRevenue()), levelPlayAdInfo2.getPrecision(), Double.valueOf(levelPlayAdInfo2.getRevenue() - levelPlayAdInfo.getRevenue())}));
        this.a.a(z1.TROUBLESHOOT_AD_INFO_CHANGED, hashMap);
    }

    public void a(Long l) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, l);
        this.a.a(z1.TROUBLESHOOT_LOAD_WHILE_LOADED, hashMap);
    }

    public void a(String str) {
        this.a.a(z1.TROUBLESHOOT_AD_EXPIRED, C3038OoooO.OooO0oo("reason", str));
    }

    public void a(@NotNull String str, long j) {
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(str.isEmpty() ? "" : OooOOO0.OooO00o("provider=", str, ";"));
        sb.append("expirationDuration=");
        sb.append(j);
        hashMap.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
        this.a.a(z1.TROUBLESHOOT_AD_EXPIRED, hashMap);
    }

    public void a(String str, long j, long j2, long j3) {
        HashMap OooO0oo = C3038OoooO.OooO0oo("reason", str);
        OooO0oo.put(IronSourceConstants.EVENTS_EXT1, a(j, j2, j3));
        this.a.a(z1.TROUBLESHOOT_BANNER_REFRESH_PAUSED, OooO0oo);
    }

    public void a(boolean z, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, "isAnimated:" + (z ? 1 : 0));
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        this.a.a(z1.TROUBLESHOOT_BANNER_REFRESH_TRANSITION, hashMap);
    }
}
