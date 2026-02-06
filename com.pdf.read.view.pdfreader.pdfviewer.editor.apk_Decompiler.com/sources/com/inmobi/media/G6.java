package com.inmobi.media;

import android.content.Context;
import com.ironsource.vc;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.EmptyList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class G6 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4355b;
    public final long c;
    public final int d;
    public final int e;
    public final WeakReference f;
    public final AtomicBoolean g = new AtomicBoolean(false);

    public G6(Context context, String str, long j, long j2, int i, int i2) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "url");
        this.a = str;
        this.f4355b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
        this.f = new WeakReference(context);
        a();
    }

    public final void a() {
        Context context = (Context) this.f.get();
        if (context != null) {
            M6.a.submit(new C4504eyd3OXAZgV(20, this, context));
        }
    }

    public static final void a(G6 g6, Context context) {
        C8255OooO0o0.OooOOO0(g6, "this$0");
        C8255OooO0o0.OooOOO0(context, "$context");
        if (!g6.g.get()) {
            if (!g6.g.get()) {
                int a2 = R1.a((R1) Db.d());
                A6 d2 = Db.d();
                d2.getClass();
                ArrayList a3 = R1.a(d2, "hasLoggerFinished=1", (String[]) null, (String) null, (String) null, (String) null, Integer.valueOf(a2), 30);
                F6 f6 = new F6(g6, context);
                C8255OooO0o0.OooOOO0(a3, "<this>");
                Iterator it2 = OooOO0.o00000o0(a3).iterator();
                while (it2.hasNext()) {
                    f6.invoke(it2.next());
                }
            }
            ScheduledExecutorService scheduledExecutorService = M6.a;
            L6.a(Db.d(), Calendar.getInstance().getTimeInMillis() - g6.c, g6.e);
        }
    }

    public final void a(Context context, String str, C6101z6 z6Var) {
        Iterable<String> iterable;
        int i;
        C6101z6 z6Var2 = z6Var;
        if (!this.g.get()) {
            if (z6Var2.d == 0 || System.currentTimeMillis() - z6Var2.d >= this.f4355b) {
                C5919m9 b2 = new H6(str, z6Var2).b();
                if (b2.b() && (i = z6Var2.c + 1) < this.d) {
                    C5859i9 i9Var = b2.c;
                    if ((i9Var != null ? i9Var.a : null) != C5764c4.s) {
                        C6101z6 z6Var3 = new C6101z6(z6Var2.a, z6Var2.f4597b, i, System.currentTimeMillis(), false, 0, 48);
                        Db.d().b(z6Var3);
                        ScheduledExecutorService scheduledExecutorService = M6.a;
                        M6.a.schedule(new C3377HISPj7KHQ7(23, this, context, str, z6Var3, false), this.f4355b, TimeUnit.MILLISECONDS);
                        return;
                    }
                }
                N6.a(z6Var2.a);
                Db.d().a(z6Var2);
                Context context2 = (Context) this.f.get();
                if (context2 != null) {
                    ScheduledExecutorService scheduledExecutorService2 = M6.a;
                    String str2 = context2.getFilesDir() + "/logging";
                    C8255OooO0o0.OooOOO0(str2, "directoryPath");
                    File file = new File(str2);
                    if (!file.exists() || !file.isDirectory()) {
                        iterable = EmptyList.INSTANCE;
                    } else {
                        String[] list = file.list();
                        if (list == null || (iterable = C8179OooO0oO.o000000(list)) == null) {
                            iterable = EmptyList.INSTANCE;
                        }
                    }
                    for (String str3 : iterable) {
                        A6 d2 = Db.d();
                        d2.getClass();
                        C8255OooO0o0.OooOOO0(str3, vc.c.f5292b);
                        if (R1.a(d2, OooOOO0.eyd3OXAZgV('\"', "filename=\"", str3), (String[]) null, (String) null, (String) null, (String) null, (Integer) null, 62).isEmpty()) {
                            N6.a(str3);
                        }
                    }
                }
            }
        }
    }

    public static final void a(G6 g6, Context context, String str, C6101z6 z6Var) {
        C8255OooO0o0.OooOOO0(g6, "this$0");
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(str, "$url");
        C8255OooO0o0.OooOOO0(z6Var, "$updatedData");
        g6.a(context, str, z6Var);
    }
}
