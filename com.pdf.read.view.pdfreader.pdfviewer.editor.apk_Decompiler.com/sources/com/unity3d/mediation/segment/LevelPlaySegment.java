package com.unity3d.mediation.segment;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.text.Regex;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class LevelPlaySegment {
    @NotNull
    public static final a Companion = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String IAPT = "iapt";
    @NotNull
    public static final String LEVEL = "lvl";
    @NotNull
    public static final String PAYING = "pay";
    @NotNull
    public static final String SEGMENT_NAME = "segName";
    @NotNull
    public static final String USER_CREATION_DATE = "ucd";
    private static final int h = 999999;
    private static final double i = 999999.99d;
    private static final int j = 5;
    @NotNull
    private static final String k = "custom";
    @NotNull
    private final ArrayList<Pair<String, String>> a = new ArrayList<>();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f6910b = new AtomicBoolean(false);
    private boolean c;
    @Nullable
    private String d;
    private int e = -1;
    private double f = -1.0d;
    private long g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    private final boolean a(String str) {
        if (str == null) {
            return false;
        }
        return new Regex("^[a-zA-Z0-9]*$").matches(str);
    }

    @NotNull
    public final ArrayList<Pair<String, String>> getCustoms$mediationsdk_release() {
        return this.a;
    }

    public final double getIapTotal() {
        return this.f;
    }

    public final int getLevel() {
        return this.e;
    }

    @NotNull
    public final ArrayList<Pair<String, String>> getSegmentData() {
        IronLog.API.info("");
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        int i2 = this.e;
        if (i2 != -1) {
            arrayList.add(new Pair("lvl", String.valueOf(i2)));
        }
        if (this.c) {
            arrayList.add(new Pair("pay", String.valueOf(isPaying())));
        }
        double d2 = this.f;
        if (d2 != -1.0d) {
            arrayList.add(new Pair("iapt", String.valueOf(d2)));
        }
        long j2 = this.g;
        if (j2 != 0) {
            arrayList.add(new Pair("ucd", String.valueOf(j2)));
        }
        String str = this.d;
        if (str != null && !TextUtils.isEmpty(str)) {
            arrayList.add(new Pair(SEGMENT_NAME, str));
        }
        ArrayList<Pair<String, String>> arrayList2 = this.a;
        ArrayList arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList2, 10));
        for (Pair pair : arrayList2) {
            arrayList3.add(new Pair("custom_" + ((String) pair.getFirst()), pair.getSecond()));
        }
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    @Nullable
    public final String getSegmentName() {
        return this.d;
    }

    public final long getUserCreationDate() {
        return this.g;
    }

    public final boolean isPaying() {
        return this.f6910b.get();
    }

    public final void setCustom(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        IronLog.API.info("");
        try {
            if (a(str) && a(str, 1, 32) && a(str2)) {
                if (a(str2, 1, 32)) {
                    if (this.a.size() >= 5) {
                        this.a.remove(0);
                    }
                    this.a.add(new Pair(str, str2));
                    return;
                }
            }
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning(str + ", " + str2 + " must be alphanumeric and 1-32 in length");
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public final void setIapTotal(double d2) {
        IronLog.API.info("");
        if (0.0d > d2 || d2 > i) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning(d2 + " must be between 0-999999.99");
            return;
        }
        double d3 = (double) 100;
        this.f = Math.floor(d2 * d3) / d3;
    }

    public final void setLevel(int i2) {
        IronLog.API.info("");
        if (1 > i2 || i2 >= 1000000) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning(i2 + " must be between 1-999999");
            return;
        }
        this.e = i2;
    }

    public final void setPaying(boolean z) {
        IronLog.API.info("");
        this.c = true;
        this.f6910b.set(z);
    }

    public final void setSegmentName(@Nullable String str) {
        IronLog.API.info("");
        if (!a(str) || !a(str, 1, 32)) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning(str + " must be alphanumeric and 1-32 in length");
            return;
        }
        this.d = str;
    }

    public final void setUserCreationDate(long j2) {
        IronLog.API.info("");
        if (j2 <= 0) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.warning(j2 + " is an invalid timestamp");
            return;
        }
        this.g = j2;
    }

    @NotNull
    public final JSONObject toJson() {
        IronLog.API.info("");
        JSONObject jSONObject = new JSONObject();
        Iterator<Pair<String, String>> it2 = getSegmentData().iterator();
        while (it2.hasNext()) {
            Pair next = it2.next();
            try {
                jSONObject.put((String) next.component1(), (String) next.component2());
            } catch (JSONException e2) {
                q9.d().a((Throwable) e2);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("exception " + e2.getMessage());
            }
        }
        return jSONObject;
    }

    private final boolean a(String str, int i2, int i3) {
        return str != null && str.length() >= i2 && str.length() <= i3;
    }
}
