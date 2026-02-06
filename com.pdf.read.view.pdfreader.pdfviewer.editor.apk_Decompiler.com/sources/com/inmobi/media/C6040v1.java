package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOOO.C8278Wja3o2vx62;

/* renamed from: com.inmobi.media.v1  reason: case insensitive filesystem */
public final class C6040v1 implements C8278Wja3o2vx62 {
    public final Lambda a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4580b;
    public volatile Object c;
    public final AtomicBoolean d;
    public boolean e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6040v1(Integer num, Function0 function0, boolean z, int i) {
        this((Object) num, function0, (i & 4) != 0 ? false : z, false);
    }

    public final void a() {
        if (this.d.compareAndSet(false, true)) {
            this.e = true;
            ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).submit(new C6573cWbN6pumKk(this, 13));
        }
    }

    public final Object getValue(Object obj, KProperty kProperty) {
        C8255OooO0o0.OooOOO0(kProperty, "property");
        if (this.f4580b || !this.e) {
            a();
        }
        return this.c;
    }

    public C6040v1(Object obj, Function0 function0, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(function0, "refreshLogic");
        this.a = (Lambda) function0;
        this.f4580b = z;
        this.c = obj;
        this.d = new AtomicBoolean(false);
        if (z2) {
            a();
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(C6040v1 v1Var) {
        C8255OooO0o0.OooOOO0(v1Var, "this$0");
        try {
            v1Var.c = v1Var.a.invoke();
        } catch (Exception unused) {
        } catch (Throwable th) {
            v1Var.d.set(false);
            throw th;
        }
        v1Var.d.set(false);
    }
}
