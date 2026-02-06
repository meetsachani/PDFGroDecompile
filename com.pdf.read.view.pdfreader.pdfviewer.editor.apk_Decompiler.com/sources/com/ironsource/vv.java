package com.ironsource;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class vv {
    @NotNull
    public static final vv a = new vv();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f5304b = ",";
    @NotNull
    private static final String c = "[";
    @NotNull
    private static final String d = "]";
    private static final int e = 118;

    private vv() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
        r1 = (r1 = r1.getResources()).getDisplayMetrics();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int a(android.content.Context r1, int r2) {
        /*
            r0 = this;
            float r2 = (float) r2
            if (r1 == 0) goto L_0x0012
            android.content.res.Resources r1 = r1.getResources()
            if (r1 == 0) goto L_0x0012
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            if (r1 == 0) goto L_0x0012
            float r1 = r1.density
            goto L_0x0013
        L_0x0012:
            r1 = 0
        L_0x0013:
            float r2 = r2 * r1
            int r1 = (int) r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.vv.a(android.content.Context, int):int");
    }

    @NotNull
    public final String b(@NotNull List<? extends Object> list) {
        C8255OooO0o0.OooOOO0(list, "methodArgs");
        String str = new String();
        for (Object next : list) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(next instanceof List ? a.a((List<?>) (List) next) : a.a((Object) next));
            str = OooOO0O.toString() + ',';
        }
        return OooOO0.o0000O0(str, f5304b);
    }

    @NotNull
    public final ViewGroup.LayoutParams a(@Nullable Context context) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        layoutParams.bottomMargin = a(context, 118);
        return layoutParams;
    }

    @NotNull
    public final AdInfo a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("auctionId", levelPlayAdInfo.getAuctionId());
        jSONObject.put("adUnit", levelPlayAdInfo.getAdFormat());
        jSONObject.put("country", levelPlayAdInfo.getCountry());
        jSONObject.put("ab", levelPlayAdInfo.getAb());
        jSONObject.put("segmentName", levelPlayAdInfo.getSegmentName());
        jSONObject.put("placement", levelPlayAdInfo.getPlacementName());
        jSONObject.put("adNetwork", levelPlayAdInfo.getAdNetwork());
        jSONObject.put("instanceName", levelPlayAdInfo.getInstanceName());
        jSONObject.put("instanceId", levelPlayAdInfo.getInstanceId());
        jSONObject.put("precision", levelPlayAdInfo.getPrecision());
        jSONObject.put("encryptedCPM", levelPlayAdInfo.getEncryptedCPM());
        jSONObject.put("revenue", levelPlayAdInfo.getRevenue());
        return new AdInfo(new ImpressionData(jSONObject), (cn) null);
    }

    @NotNull
    public final IronSourceError a(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "<this>");
        return new IronSourceError(levelPlayAdError.getErrorCode(), levelPlayAdError.getErrorMessage());
    }

    private final String a(Object obj) {
        if (!(obj instanceof String)) {
            return String.valueOf(obj);
        }
        return "'" + obj + '\'';
    }

    private final String a(List<?> list) {
        String str = "[";
        for (Object a2 : list) {
            str = str + a.a((Object) a2) + ',';
        }
        return OooOO0.o0000O0(str, f5304b).concat("]");
    }

    @NotNull
    public final List<Object> a(@NotNull Object... objArr) {
        C8255OooO0o0.OooOOO0(objArr, FirebaseAnalytics.Param.ITEMS);
        return OooOO0O.o00Ooo(Arrays.copyOf(objArr, objArr.length));
    }
}
