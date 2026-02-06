package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.q9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
public class IronSourceSegment {
    public static final String AGE = "age";
    public static final String GENDER = "gen";
    public static final String IAPT = "iapt";
    public static final String LEVEL = "lvl";
    public static final String PAYING = "pay";
    public static final String USER_CREATION_DATE = "ucd";
    private static final String m = "segName";
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private int f4918b = 999999;
    private double c = 999999.99d;
    private final String d = "custom";
    private final int e = 5;
    private int f = -1;
    private String g;
    private int h = -1;
    private AtomicBoolean i = null;
    private double j = -1.0d;
    private long k = 0;
    private ArrayList<Pair<String, String>> l = new ArrayList<>();

    private boolean a(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    @Deprecated
    public int getAge() {
        return this.f;
    }

    @Deprecated
    public String getGender() {
        return this.g;
    }

    public double getIapt() {
        return this.j;
    }

    public AtomicBoolean getIsPaying() {
        return this.i;
    }

    public int getLevel() {
        return this.h;
    }

    public ArrayList<Pair<String, String>> getSegmentData() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        if (this.f != -1) {
            arrayList.add(new Pair(AGE, C2371HISPj7KHQ7.OooO0o0(new StringBuilder(), this.f, "")));
        }
        if (!TextUtils.isEmpty(this.g)) {
            arrayList.add(new Pair("gen", this.g));
        }
        if (this.h != -1) {
            arrayList.add(new Pair("lvl", C2371HISPj7KHQ7.OooO0o0(new StringBuilder(), this.h, "")));
        }
        if (this.i != null) {
            arrayList.add(new Pair("pay", this.i + ""));
        }
        if (this.j != -1.0d) {
            arrayList.add(new Pair("iapt", this.j + ""));
        }
        if (this.k != 0) {
            arrayList.add(new Pair("ucd", C2371HISPj7KHQ7.OooO0o(new StringBuilder(), this.k, "")));
        }
        if (!TextUtils.isEmpty(this.a)) {
            arrayList.add(new Pair("segName", this.a));
        }
        arrayList.addAll(this.l);
        return arrayList;
    }

    public String getSegmentName() {
        return this.a;
    }

    public long getUcd() {
        return this.k;
    }

    @Deprecated
    public void setAge(int i2) {
        if (i2 <= 0 || i2 > 199) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, OooOOO0.SJowARcXwM("setAge( ", i2, " ) age must be between 1-199"), 2);
        } else {
            this.f = i2;
        }
    }

    public void setCustom(String str, String str2) {
        try {
            if (!a(str) || !a(str2) || !a(str, 1, 32) || !a(str2, 1, 32)) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setCustom( " + str + " , " + str2 + " ) key and value must be alphanumeric and 1-32 in length", 2);
                return;
            }
            String str3 = "custom_" + str;
            if (this.l.size() >= 5) {
                this.l.remove(0);
            }
            this.l.add(new Pair(str3, str2));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    @Deprecated
    public void setGender(String str) {
        if (TextUtils.isEmpty(str) || (!StringUtils.toLowerCase(str).equals(IronSourceConstants.a.f4985b) && !StringUtils.toLowerCase(str).equals(IronSourceConstants.a.c))) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, OooOOO0.OooO00o("setGender( ", str, " ) is invalid"), 2);
        } else {
            this.g = str;
        }
    }

    public void setIAPTotal(double d2) {
        if (d2 <= 0.0d || d2 >= this.c) {
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            logger.log(ironSourceTag, "setIAPTotal( " + d2 + " ) iapt must be between 0-" + this.c, 2);
            return;
        }
        this.j = Math.floor(d2 * 100.0d) / 100.0d;
    }

    public void setIsPaying(boolean z) {
        if (this.i == null) {
            this.i = new AtomicBoolean();
        }
        this.i.set(z);
    }

    public void setLevel(int i2) {
        if (i2 <= 0 || i2 >= this.f4918b) {
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "setLevel( ", " ) level must be between 1-");
            OooOO0.append(this.f4918b);
            logger.log(ironSourceTag, OooOO0.toString(), 2);
            return;
        }
        this.h = i2;
    }

    public void setSegmentName(String str) {
        if (!a(str) || !a(str, 1, 32)) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, OooOOO0.OooO00o("setSegmentName( ", str, " ) segment name must be alphanumeric and 1-32 in length"), 2);
        } else {
            this.a = str;
        }
    }

    public void setUserCreationDate(long j2) {
        if (j2 > 0) {
            this.k = j2;
        } else {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, C0810OooO0o.OooO0oO("setUserCreationDate( ", " ) is an invalid timestamp", j2), 2);
        }
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        Iterator<Pair<String, String>> it2 = getSegmentData().iterator();
        while (it2.hasNext()) {
            Pair next = it2.next();
            try {
                jSONObject.put((String) next.first, next.second);
            } catch (JSONException e2) {
                q9.d().a((Throwable) e2);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("exception " + e2.getMessage());
            }
        }
        return jSONObject;
    }

    private boolean a(String str, int i2, int i3) {
        return str != null && str.length() >= i2 && str.length() <= i3;
    }
}
