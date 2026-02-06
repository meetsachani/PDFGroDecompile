package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.qt;
import com.unity3d.ironsourceads.IronSourceAds;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class bj {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.unity3d.ironsourceads.IronSourceAds$AdFormat[] r0 = com.unity3d.ironsourceads.IronSourceAds.AdFormat.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.unity3d.ironsourceads.IronSourceAds$AdFormat r1 = com.unity3d.ironsourceads.IronSourceAds.AdFormat.BANNER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.unity3d.ironsourceads.IronSourceAds$AdFormat r1 = com.unity3d.ironsourceads.IronSourceAds.AdFormat.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.unity3d.ironsourceads.IronSourceAds$AdFormat r1 = com.unity3d.ironsourceads.IronSourceAds.AdFormat.REWARDED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.bj.a.<clinit>():void");
        }
    }

    @NotNull
    public final IronSourceError a(@NotNull ps psVar) {
        C8255OooO0o0.OooOOO0(psVar, "error");
        if (psVar.c() == 2070 || psVar.c() == 2110) {
            return wb.a.b();
        }
        if (psVar.c() == 2080 || psVar.c() == 2100) {
            return wb.a.c();
        }
        return psVar.c() == 2090 ? wb.a.a() : new IronSourceError(510, psVar.d());
    }

    public final void b(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        pg.a.a(runnable);
    }

    public final void a(long j, @NotNull qt.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "responseOrigin");
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(true);
        try {
            mediationAdditionalData.put("isMultipleAdObjects", 1);
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, j);
            mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, aVar.a());
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
        on.s.d().z().a(new zb(ac.SDK_INIT_SUCCESS, mediationAdditionalData));
    }

    public final void a(@NotNull ps psVar, long j) {
        C8255OooO0o0.OooOOO0(psVar, "error");
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(true);
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_ERROR_CODE, psVar.c());
            mediationAdditionalData.put("reason", psVar.d());
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, j);
            mediationAdditionalData.put("isMultipleAdObjects", 1);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
        on.s.d().z().a(new zb(ac.SDK_INIT_FAILED, mediationAdditionalData));
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        pg.a(pg.a, runnable, 0, 2, (Object) null);
    }

    @NotNull
    public final IronSource.AD_UNIT[] a(@NotNull List<? extends IronSourceAds.AdFormat> list) {
        IronSource.AD_UNIT ad_unit;
        C8255OooO0o0.OooOOO0(list, "adFormats");
        ArrayList arrayList = new ArrayList();
        for (IronSourceAds.AdFormat ordinal : list) {
            int i = a.a[ordinal.ordinal()];
            if (i == 1) {
                ad_unit = IronSource.AD_UNIT.BANNER;
            } else if (i == 2) {
                ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            } else if (i == 3) {
                ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            }
            arrayList.add(ad_unit);
        }
        return (IronSource.AD_UNIT[]) arrayList.toArray(new IronSource.AD_UNIT[0]);
    }
}
