package com.ironsource.mediationsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.ac;
import com.ironsource.d8;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.h7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.q9;
import com.ironsource.wj;
import com.ironsource.zb;
import com.unity3d.mediation.adapters.levelplay.LevelPlayBaseAdapter;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOo.C3416Wja3o2vx62;
import org.json.JSONObject;

public class l {
    public static final String a = "BANNER";

    /* renamed from: b  reason: collision with root package name */
    public static final String f4958b = "LARGE";
    public static final String c = "RECTANGLE";
    public static final String d = "LEADERBOARD";
    public static final String e = "SMART";
    public static final String f = "CUSTOM";
    public static final String g = "MEDIUM_RECTANGLE";
    public static final String h = "bannerAdSize";
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 3;
    public static final int m = 4;
    public static final int n = 5;
    public static final int o = 6;
    public static final int p = -1;
    public static final String q = "Adaptive=true";

    public interface a {
        void a(Map<String, Object> map, List<String> list, StringBuilder sb);
    }

    public interface b {
        void a();

        void a(String str);
    }

    public static int a(int i2) {
        int i3 = -1;
        try {
            i3 = a(a(c.b()), i2);
            a(i2, i3);
            IronLog ironLog = IronLog.API;
            ironLog.verbose("Maximal height - " + i3 + " for width - " + i2);
            return i3;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("Failed to get adaptive height: " + e2.getMessage());
            return i3;
        }
    }

    public static int b(int i2) {
        if (p.j().M()) {
            return a(i2);
        }
        IronLog.API.error("The mediation must be successfully initiated before calling this API");
        return -1;
    }

    public static boolean c(IronSourceBannerLayout ironSourceBannerLayout) {
        return ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed();
    }

    private static int a(Object obj, int i2) {
        if (obj instanceof AbstractAdapter) {
            return ((AbstractAdapter) obj).getAdaptiveHeight(i2);
        }
        if (obj instanceof LevelPlayBaseAdapter) {
            return ((LevelPlayBaseAdapter) obj).getAdaptiveHeight(i2);
        }
        return -1;
    }

    public static ISBannerSize b() {
        if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())) {
            a(e, 728, 90);
        }
        return a(e, (int) Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    }

    private static int a(Map<String, Object> map, int i2) {
        int i3 = -1;
        for (Object next : map.values()) {
            try {
                i3 = Math.max(i3, a(next, i2));
            } catch (Throwable th) {
                a(next, th);
            }
        }
        return i3;
    }

    public static void b(IronSourceBannerLayout ironSourceBannerLayout) {
        ISBannerSize size;
        if (ironSourceBannerLayout != null && (size = ironSourceBannerLayout.getSize()) != null && size.isSmart()) {
            ISBannerSize b2 = b();
            b2.setContainerParams(size.containerParams);
            b2.setAdaptive(size.isAdaptive());
            ironSourceBannerLayout.setBannerSize(b2);
        }
    }

    public static long a(long j2, long j3) {
        return j3 - (new Date().getTime() - j2);
    }

    public static ISBannerSize a() {
        return new ISBannerSize(d, 728, 90);
    }

    public static ISBannerSize a(String str, int i2, int i3) {
        return new ISBannerSize(str, i2, i3);
    }

    public static String a(ISBannerSize iSBannerSize) {
        return "Adaptive=true, size: " + iSBannerSize.containerParams.getWidth() + "x" + iSBannerSize.containerParams.getHeight() + "; fallback: " + iSBannerSize.getDescription() + ", size: " + iSBannerSize.getWidth() + "x" + iSBannerSize.getHeight() + ";";
    }

    private static Map<String, Object> a(c cVar) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(cVar.a());
        concurrentHashMap.putAll(cVar.c());
        return concurrentHashMap;
    }

    private static void a(int i2, int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
            if (i3 == -1) {
                jSONObject.put(IronSourceConstants.EVENTS_ERROR_CODE, 2);
                jSONObject.put("reason", "No networks found supporting adaptive banners");
            } else {
                jSONObject.put(IronSourceConstants.EVENTS_EXT1, "w:" + i2 + ",h:" + i3);
            }
            wj.i().a(new zb(ac.BN_GET_MAXIMAL_ADAPTIVE_HEIGHT, jSONObject));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout) {
        if (ironSourceBannerLayout != null) {
            ironSourceBannerLayout.a();
        }
    }

    private static void a(IronSourceBannerLayout ironSourceBannerLayout, View view, Context context, ISBannerSize iSBannerSize) {
        int dpToPixels = AdapterUtils.dpToPixels(context, iSBannerSize.containerParams.getWidth());
        int dpToPixels2 = AdapterUtils.dpToPixels(context, iSBannerSize.containerParams.getHeight());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dpToPixels, dpToPixels2);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setGravity(17);
        relativeLayout.addView(view, 0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ironSourceBannerLayout.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(dpToPixels, dpToPixels2);
        }
        layoutParams2.height = dpToPixels2;
        layoutParams2.width = dpToPixels;
        layoutParams2.gravity = 17;
        ironSourceBannerLayout.setLayoutParams(layoutParams2);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("containerParams height - " + iSBannerSize.containerParams.getHeight() + " width - " + iSBannerSize.containerParams.getWidth());
        ironSourceBannerLayout.addView(relativeLayout, 0, layoutParams2);
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout, View view, FrameLayout.LayoutParams layoutParams) {
        a(ironSourceBannerLayout, view, layoutParams, (d8) null);
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout, View view, FrameLayout.LayoutParams layoutParams, d8 d8Var) {
        if (ironSourceBannerLayout != null && view != null && layoutParams != null) {
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new C3416Wja3o2vx62(ironSourceBannerLayout, view, ironSourceBannerLayout.getSize(), applicationContext, layoutParams, d8Var, 5));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(IronSourceBannerLayout ironSourceBannerLayout, View view, ISBannerSize iSBannerSize, Context context, FrameLayout.LayoutParams layoutParams, d8 d8Var) {
        try {
            ironSourceBannerLayout.removeAllViews();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            if (iSBannerSize != null) {
                if (iSBannerSize.isAdaptive()) {
                    a(ironSourceBannerLayout, view, context, iSBannerSize);
                } else {
                    ironSourceBannerLayout.addView(view, 0, layoutParams);
                }
            }
            if (d8Var != null) {
                d8Var.a();
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Error while binding a banner - " + Log.getStackTraceString(e2));
        }
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout, h7 h7Var, b bVar) {
        String str;
        if (!c(ironSourceBannerLayout)) {
            str = "can't load banner - ".concat(ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed");
        } else {
            str = null;
        }
        if (h7Var == null || TextUtils.isEmpty(h7Var.getPlacementName())) {
            str = "can't load banner - ".concat(h7Var == null ? "placement is null" : "placement name is empty");
        }
        if (!TextUtils.isEmpty(str)) {
            IronLog.INTERNAL.error(str);
            bVar.a(str);
            return;
        }
        bVar.a();
    }

    public static void a(IronSourceBannerLayout ironSourceBannerLayout, b bVar) {
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            bVar.a("can't destroy banner - ".concat(ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed"));
        } else {
            bVar.a();
        }
    }

    private static void a(Object obj, Throwable th) {
        String simpleName = obj != null ? obj.getClass().getSimpleName() : "unknown";
        q9.d().a(th);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Exception while calling getAdaptiveHeight for adapter - ", simpleName, ": ");
        OooOOO0.append(th.getMessage());
        ironLog.error(OooOOO0.toString());
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00af A[Catch:{ Exception -> 0x001f }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(java.util.Map<java.lang.String, java.lang.Object> r8, com.ironsource.mediationsdk.ISBannerSize r9) {
        /*
            java.lang.String r0 = "ext1"
            if (r9 == 0) goto L_0x00e9
            java.lang.String r1 = r9.getDescription()     // Catch:{ Exception -> 0x001f }
            int r2 = r1.hashCode()     // Catch:{ Exception -> 0x001f }
            r3 = 2
            r4 = 1
            r5 = 4
            r6 = 3
            r7 = 5
            switch(r2) {
                case -387072689: goto L_0x004a;
                case 72205083: goto L_0x0040;
                case 79011241: goto L_0x0036;
                case 446888797: goto L_0x002c;
                case 1951953708: goto L_0x0022;
                case 1999208305: goto L_0x0015;
                default: goto L_0x0014;
            }     // Catch:{ Exception -> 0x001f }
        L_0x0014:
            goto L_0x0054
        L_0x0015:
            java.lang.String r2 = "CUSTOM"
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x001f }
            if (r1 == 0) goto L_0x0054
            r1 = r7
            goto L_0x0055
        L_0x001f:
            r8 = move-exception
            goto L_0x00d9
        L_0x0022:
            java.lang.String r2 = "BANNER"
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x001f }
            if (r1 == 0) goto L_0x0054
            r1 = 0
            goto L_0x0055
        L_0x002c:
            java.lang.String r2 = "LEADERBOARD"
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x001f }
            if (r1 == 0) goto L_0x0054
            r1 = r6
            goto L_0x0055
        L_0x0036:
            java.lang.String r2 = "SMART"
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x001f }
            if (r1 == 0) goto L_0x0054
            r1 = r5
            goto L_0x0055
        L_0x0040:
            java.lang.String r2 = "LARGE"
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x001f }
            if (r1 == 0) goto L_0x0054
            r1 = r4
            goto L_0x0055
        L_0x004a:
            java.lang.String r2 = "RECTANGLE"
            boolean r1 = r1.equals(r2)     // Catch:{ Exception -> 0x001f }
            if (r1 == 0) goto L_0x0054
            r1 = r3
            goto L_0x0055
        L_0x0054:
            r1 = -1
        L_0x0055:
            java.lang.String r2 = "bannerAdSize"
            if (r1 == 0) goto L_0x00a2
            if (r1 == r4) goto L_0x009d
            if (r1 == r3) goto L_0x0098
            if (r1 == r6) goto L_0x0093
            if (r1 == r5) goto L_0x008e
            if (r1 == r7) goto L_0x0064
            goto L_0x00a9
        L_0x0064:
            r1 = 6
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x001f }
            r8.put(r2, r1)     // Catch:{ Exception -> 0x001f }
            java.lang.String r1 = "custom_banner_size"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001f }
            r2.<init>()     // Catch:{ Exception -> 0x001f }
            int r3 = r9.getWidth()     // Catch:{ Exception -> 0x001f }
            r2.append(r3)     // Catch:{ Exception -> 0x001f }
            java.lang.String r3 = "x"
            r2.append(r3)     // Catch:{ Exception -> 0x001f }
            int r3 = r9.getHeight()     // Catch:{ Exception -> 0x001f }
            r2.append(r3)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x001f }
            r8.put(r1, r2)     // Catch:{ Exception -> 0x001f }
            goto L_0x00a9
        L_0x008e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x001f }
            goto L_0x00a6
        L_0x0093:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x001f }
            goto L_0x00a6
        L_0x0098:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x001f }
            goto L_0x00a6
        L_0x009d:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x001f }
            goto L_0x00a6
        L_0x00a2:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x001f }
        L_0x00a6:
            r8.put(r2, r1)     // Catch:{ Exception -> 0x001f }
        L_0x00a9:
            boolean r1 = r9.isAdaptive()     // Catch:{ Exception -> 0x001f }
            if (r1 == 0) goto L_0x00e9
            java.lang.String r1 = a((com.ironsource.mediationsdk.ISBannerSize) r9)     // Catch:{ Exception -> 0x001f }
            boolean r2 = r8.containsKey(r0)     // Catch:{ Exception -> 0x001f }
            if (r2 == 0) goto L_0x00d5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001f }
            r1.<init>()     // Catch:{ Exception -> 0x001f }
            java.lang.Object r2 = r8.get(r0)     // Catch:{ Exception -> 0x001f }
            r1.append(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = " , "
            r1.append(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r9 = a((com.ironsource.mediationsdk.ISBannerSize) r9)     // Catch:{ Exception -> 0x001f }
            r1.append(r9)     // Catch:{ Exception -> 0x001f }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x001f }
        L_0x00d5:
            r8.put(r0, r1)     // Catch:{ Exception -> 0x001f }
            goto L_0x00e9
        L_0x00d9:
            com.ironsource.q9 r9 = com.ironsource.q9.d()
            r9.a((java.lang.Throwable) r8)
            com.ironsource.mediationsdk.logger.IronLog r9 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            r9.error(r8)
        L_0x00e9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.l.a(java.util.Map, com.ironsource.mediationsdk.ISBannerSize):void");
    }

    public static boolean a(ISContainerParams iSContainerParams, int i2, int i3) {
        if (iSContainerParams == null || iSContainerParams.getWidth() <= 0 || iSContainerParams.getHeight() <= 0) {
            IronLog.API.warning("Container size is invalid: Default banner size will be used.");
            return false;
        } else if (iSContainerParams.getWidth() >= i2 && iSContainerParams.getHeight() >= i3) {
            return true;
        } else {
            IronLog.API.warning("Container size too small: Banner may not display correctly.");
            return true;
        }
    }
}
