package com.applovin.impl;

import android.os.Handler;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class w0 {
    private final o a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f3565b;
    private final Set c = new HashSet();
    private final AtomicInteger d = new AtomicInteger();

    public interface b {
        void a();

        boolean b();
    }

    public static class c {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final b f3566b;
        private final long c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            String str = this.a;
            String str2 = ((c) obj).a;
            return str != null ? str.equalsIgnoreCase(str2) : str2 == null;
        }

        public int hashCode() {
            String str = this.a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CountdownProxy{identifier='");
            sb.append(this.a);
            sb.append("', countdownStepMillis=");
            return C0810OooO0o.OooO(sb, this.c, '}');
        }

        private c(String str, long j, b bVar) {
            this.a = str;
            this.c = j;
            this.f3566b = bVar;
        }

        /* access modifiers changed from: private */
        public b a() {
            return this.f3566b;
        }

        /* access modifiers changed from: private */
        public long b() {
            return this.c;
        }

        /* access modifiers changed from: private */
        public String c() {
            return this.a;
        }
    }

    public w0(Handler handler, k kVar) {
        if (handler == null) {
            throw new IllegalArgumentException("No handler specified.");
        } else if (kVar != null) {
            this.f3565b = handler;
            this.a = kVar.O();
        } else {
            throw new IllegalArgumentException("No sdk specified.");
        }
    }

    public void a() {
        if (o.a()) {
            this.a.a("CountdownManager", "Removing all countdowns...");
        }
        c();
        this.c.clear();
    }

    public void b() {
        HashSet hashSet = new HashSet(this.c);
        if (o.a()) {
            o oVar = this.a;
            oVar.a("CountdownManager", "Starting " + hashSet.size() + " countdowns...");
        }
        int incrementAndGet = this.d.incrementAndGet();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            if (o.a()) {
                o oVar2 = this.a;
                oVar2.a("CountdownManager", "Starting countdown: " + cVar.c() + " for generation " + incrementAndGet + "...");
            }
            a(cVar, incrementAndGet);
        }
    }

    public void c() {
        if (o.a()) {
            this.a.a("CountdownManager", "Stopping countdowns...");
        }
        this.d.incrementAndGet();
        this.f3565b.removeCallbacksAndMessages((Object) null);
    }

    public void a(String str, long j, b bVar) {
        if (j <= 0) {
            throw new IllegalArgumentException("Invalid step specified.");
        } else if (this.f3565b != null) {
            if (o.a()) {
                C3038OoooO.OooOOO0("Adding countdown: ", str, this.a, "CountdownManager");
            }
            this.c.add(new c(str, j, bVar));
        } else {
            throw new IllegalArgumentException("No handler specified.");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(c cVar, int i) {
        b c2 = cVar.a();
        if (c2.b()) {
            if (this.d.get() == i) {
                try {
                    c2.a();
                    a(cVar, i);
                } catch (Throwable th) {
                    if (o.a()) {
                        o oVar = this.a;
                        oVar.a("CountdownManager", "Encountered error on countdown step for: " + cVar.c(), th);
                    }
                    a();
                }
            } else if (o.a()) {
                o oVar2 = this.a;
                oVar2.k("CountdownManager", "Killing duplicate countdown from previous generation: " + cVar.c());
            }
        } else if (o.a()) {
            o oVar3 = this.a;
            oVar3.a("CountdownManager", "Ending countdown for " + cVar.c());
        }
    }

    private void a(c cVar, int i) {
        this.f3565b.postDelayed(new DxDJysLV5r(this, cVar, i), cVar.b());
    }
}
