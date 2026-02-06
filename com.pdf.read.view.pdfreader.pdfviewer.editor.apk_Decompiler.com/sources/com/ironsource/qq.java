package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.jg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.BasePlacement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Calendar;
import java.util.TimeZone;

public class qq implements jg, jg.a {
    private static final String a = "CappingManager.IS_DELIVERY_ENABLED";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5087b = "CappingManager.IS_CAPPING_ENABLED";
    private static final String c = "CappingManager.IS_PACING_ENABLED";
    private static final String d = "CappingManager.MAX_NUMBER_OF_SHOWS";
    private static final String e = "CappingManager.CAPPING_TYPE";
    private static final String f = "CappingManager.SECONDS_BETWEEN_SHOWS";
    private static final String g = "CappingManager.CURRENT_NUMBER_OF_SHOWS";
    private static final String h = "CappingManager.CAPPING_TIME_THRESHOLD";
    private static final String i = "CappingManager.TIME_OF_THE_PREVIOUS_SHOW";

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.ironsource.rq[] r0 = com.ironsource.rq.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.ironsource.rq r1 = com.ironsource.rq.PER_DAY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ironsource.rq r1 = com.ironsource.rq.PER_HOUR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qq.a.<clinit>():void");
        }
    }

    public enum b {
        CAPPED_PER_DELIVERY,
        CAPPED_PER_COUNT,
        CAPPED_PER_PACE,
        NOT_CAPPED
    }

    private long a(rq rqVar) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int i2 = a.a[rqVar.ordinal()];
        if (i2 == 1) {
            instance.set(14, 0);
            instance.set(13, 0);
            instance.set(12, 0);
            instance.set(11, 0);
            instance.add(6, 1);
        } else if (i2 == 2) {
            instance.set(14, 0);
            instance.set(13, 0);
            instance.set(12, 0);
            instance.add(11, 1);
        }
        return instance.getTimeInMillis();
    }

    private b b(Context context, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, a, str2), true)) {
            return b.CAPPED_PER_DELIVERY;
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, c, str2), false)) {
            if (currentTimeMillis - IronSourceUtils.getLongFromSharedPrefs(context, a(str, i, str2), 0) < ((long) (IronSourceUtils.getIntFromSharedPrefs(context, a(str, f, str2), 0) * 1000))) {
                return b.CAPPED_PER_PACE;
            }
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f5087b, str2), false)) {
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, a(str, d, str2), 0);
            String a2 = a(str, g, str2);
            int intFromSharedPrefs2 = IronSourceUtils.getIntFromSharedPrefs(context, a2, 0);
            String a3 = a(str, h, str2);
            if (currentTimeMillis >= IronSourceUtils.getLongFromSharedPrefs(context, a3, 0)) {
                IronSourceUtils.saveIntToSharedPrefs(context, a2, 0);
                IronSourceUtils.saveLongToSharedPrefs(context, a3, 0);
            } else if (intFromSharedPrefs2 >= intFromSharedPrefs) {
                return b.CAPPED_PER_COUNT;
            }
        }
        return b.NOT_CAPPED;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001f, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void c(android.content.Context r2, com.ironsource.mediationsdk.model.BasePlacement r3, com.ironsource.mediationsdk.IronSource.AD_UNIT r4) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L_0x001e
            if (r3 != 0) goto L_0x0006
            goto L_0x001e
        L_0x0006:
            com.ironsource.nq r0 = r3.getPlacementAvailabilitySettings()     // Catch:{ all -> 0x001b }
            if (r0 != 0) goto L_0x000e
            monitor-exit(r1)
            return
        L_0x000e:
            java.lang.String r4 = r1.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r4)     // Catch:{ all -> 0x001b }
            java.lang.String r3 = r3.getPlacementName()     // Catch:{ all -> 0x001b }
            r1.a(r2, r4, r3, r0)     // Catch:{ all -> 0x001b }
            monitor-exit(r1)
            return
        L_0x001b:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        L_0x001e:
            monitor-exit(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qq.c(android.content.Context, com.ironsource.mediationsdk.model.BasePlacement, com.ironsource.mediationsdk.IronSource$AD_UNIT):void");
    }

    public synchronized b a(Context context, BasePlacement basePlacement, IronSource.AD_UNIT ad_unit) {
        if (context == null) {
            return b.NOT_CAPPED;
        } else if (basePlacement == null) {
            return b.NOT_CAPPED;
        } else {
            String a2 = a(ad_unit);
            if (basePlacement.getPlacementName() == null) {
                return b.NOT_CAPPED;
            } else if (basePlacement.getPlacementAvailabilitySettings() == null) {
                return b.NOT_CAPPED;
            } else {
                return b(context, a2, basePlacement.getPlacementName());
            }
        }
    }

    public synchronized boolean b(Context context, BasePlacement basePlacement, IronSource.AD_UNIT ad_unit) {
        return a(context, basePlacement, ad_unit) != b.NOT_CAPPED;
    }

    private String a(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            return IronSourceConstants.REWARDED_VIDEO_AD_UNIT;
        }
        if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            return "Interstitial";
        }
        if (ad_unit == IronSource.AD_UNIT.BANNER) {
            return "Banner";
        }
        return ad_unit == IronSource.AD_UNIT.NATIVE_AD ? IronSourceConstants.NATIVE_AD_UNIT : ad_unit.toString();
    }

    private String a(String str, String str2, String str3) {
        return str + "_" + str2 + "_" + str3;
    }

    public synchronized void a(Context context, String str, IronSource.AD_UNIT ad_unit) {
        if (context != null) {
            if (str != null) {
                if (!TextUtils.isEmpty(str)) {
                    a(context, a(ad_unit), str);
                }
            }
        }
    }

    private void a(Context context, String str, String str2) {
        rq rqVar;
        int i2 = 0;
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, c, str2), false)) {
            IronSourceUtils.saveLongToSharedPrefs(context, a(str, i, str2), System.currentTimeMillis());
        }
        if (IronSourceUtils.getBooleanFromSharedPrefs(context, a(str, f5087b, str2), false)) {
            String a2 = a(str, g, str2);
            int intFromSharedPrefs = IronSourceUtils.getIntFromSharedPrefs(context, a2, 0);
            if (intFromSharedPrefs == 0) {
                String stringFromSharedPrefs = IronSourceUtils.getStringFromSharedPrefs(context, a(str, e, str2), rq.PER_DAY.toString());
                rq[] values = rq.values();
                int length = values.length;
                while (true) {
                    if (i2 >= length) {
                        rqVar = null;
                        break;
                    }
                    rqVar = values[i2];
                    if (rqVar.a.equals(stringFromSharedPrefs)) {
                        break;
                    }
                    i2++;
                }
                IronSourceUtils.saveLongToSharedPrefs(context, a(str, h, str2), a(rqVar));
            }
            IronSourceUtils.saveIntToSharedPrefs(context, a2, intFromSharedPrefs + 1);
        }
    }

    private void a(Context context, String str, String str2, nq nqVar) {
        boolean e2 = nqVar.e();
        IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, a, str2), e2);
        if (e2) {
            boolean d2 = nqVar.d();
            IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, f5087b, str2), d2);
            if (d2) {
                IronSourceUtils.saveIntToSharedPrefs(context, a(str, d, str2), nqVar.b());
                IronSourceUtils.saveStringToSharedPrefs(context, a(str, e, str2), nqVar.a().toString());
            }
            boolean f2 = nqVar.f();
            IronSourceUtils.saveBooleanToSharedPrefs(context, a(str, c, str2), f2);
            if (f2) {
                IronSourceUtils.saveIntToSharedPrefs(context, a(str, f, str2), nqVar.c());
            }
        }
    }
}
