package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00ooOO.C3400OooOooo;

public abstract class w4 implements Runnable {
    /* access modifiers changed from: protected */
    public final k a;
    /* access modifiers changed from: protected */

    /* renamed from: b  reason: collision with root package name */
    public final String f3570b;
    /* access modifiers changed from: protected */
    public final o c;
    private final Context d;
    private String e;
    private boolean f;

    public w4(String str, k kVar) {
        this(str, kVar, false, (String) null);
    }

    public Context a() {
        return this.d;
    }

    public k b() {
        return this.a;
    }

    public String c() {
        return this.f3570b;
    }

    public boolean d() {
        return this.f;
    }

    public w4(String str, k kVar, boolean z) {
        this(str, kVar, z, (String) null);
    }

    public void a(String str) {
        this.e = str;
    }

    public ScheduledFuture b(Thread thread, long j) {
        if (j <= 0) {
            return null;
        }
        k kVar = this.a;
        return this.a.q0().b(new f6(kVar, "timeout:" + this.f3570b, new C3400OooOooo(this, thread, j, 0)), r5.b.TIMEOUT, j);
    }

    public w4(String str, k kVar, String str2) {
        this(str, kVar, false, str2);
    }

    public void a(boolean z) {
        this.f = z;
    }

    public w4(String str, k kVar, boolean z, String str2) {
        this.f3570b = str;
        this.a = kVar;
        this.c = kVar.O();
        this.d = k.o();
        this.f = z;
        this.e = str2;
    }

    public void a(Throwable th) {
        Map map = CollectionUtils.map("source", this.f3570b);
        map.put("top_main_method", th.toString());
        map.put("details", StringUtils.emptyIfNull(this.e));
        this.a.E().d(y1.B0, map);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Thread thread, long j) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("name", thread.getState().name());
        if (StringUtils.isValidString(this.e)) {
            hashMap.put("details", this.e);
        }
        this.a.E().a(y1.C0, this.f3570b, (Map) hashMap);
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.k(str, "Task has been executing for over " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds");
        }
    }
}
