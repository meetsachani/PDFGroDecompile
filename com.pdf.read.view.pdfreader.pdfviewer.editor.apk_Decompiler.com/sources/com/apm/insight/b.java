package com.apm.insight;

import android.text.TextUtils;
import com.ironsource.fl;
import org.json.JSONArray;

public final class b implements ICrashCallback, IOOMCallback {
    private IOOMCallback a;

    /* renamed from: b  reason: collision with root package name */
    private ICrashCallback f3153b;
    private String c;

    public b(String str, ICrashCallback iCrashCallback) {
        this.c = str;
        this.f3153b = iCrashCallback;
    }

    public final void a(CrashType crashType, Throwable th, Thread thread, long j, JSONArray jSONArray) {
        if (this.a != null && jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (TextUtils.equals(a.a(jSONArray.optJSONObject(i), "header", fl.f4760b), this.c)) {
                    this.a.onCrash(crashType, th, thread, j);
                }
            }
        }
    }

    public final void onCrash(CrashType crashType, String str, Thread thread) {
    }

    public final void onCrash(CrashType crashType, Throwable th, Thread thread, long j) {
    }

    public b(String str, IOOMCallback iOOMCallback) {
        this.c = str;
        this.a = iOOMCallback;
    }

    public final void a(CrashType crashType, String str, Thread thread, JSONArray jSONArray) {
        if (this.f3153b != null && jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (TextUtils.equals(a.a(jSONArray.optJSONObject(i), "header", fl.f4760b), this.c)) {
                    this.f3153b.onCrash(crashType, str, thread);
                }
            }
        }
    }

    public final void a(CrashType crashType, String str, String str2, String str3) {
        d a2;
        if (this.f3153b != null && (a2 = d.a(this.c)) != null && a2.a(str3, str2)) {
            this.f3153b.onCrash(crashType, str, (Thread) null);
        }
    }
}
