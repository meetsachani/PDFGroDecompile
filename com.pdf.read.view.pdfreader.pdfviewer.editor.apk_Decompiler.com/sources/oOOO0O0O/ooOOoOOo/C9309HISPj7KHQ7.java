package oOOO0O0O.oOOOOoOO;

import android.content.Context;
import android.content.Intent;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9309HISPj7KHQ7 {
    private static C9309HISPj7KHQ7 a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f6921b;
    private C9313OooO0oo c;
    private R7N8DF4OVS d;
    private C9310OooO0Oo e;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oOOOOoOO.OooO0oo, java.lang.Object] */
    public C9309HISPj7KHQ7(C4022HISPj7KHQ7 hISPj7KHQ7) {
        Context context = (Context) hISPj7KHQ7.o0000OO;
        this.f6921b = context;
        OooO00o oooO00o = (OooO00o) hISPj7KHQ7.o0000OOO;
        oooO00o.HISPj7KHQ7();
        OooO0OO.Wja3o2vx62(oooO00o);
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS();
        this.d = r7n8df4ovs;
        ? obj = new Object();
        this.c = obj;
        this.e = new C9310OooO0Oo(context, obj, r7n8df4ovs);
        OooO0OO.HISPj7KHQ7("Belvedere initialized");
    }

    public static C9309HISPj7KHQ7 HISPj7KHQ7(Context context) {
        synchronized (C9309HISPj7KHQ7.class) {
            try {
                if (a == null) {
                    if (context == null || context.getApplicationContext() == null) {
                        throw new IllegalArgumentException("Invalid context provided");
                    }
                    Context applicationContext = context.getApplicationContext();
                    C4022HISPj7KHQ7 hISPj7KHQ7 = new C4022HISPj7KHQ7(17, false);
                    hISPj7KHQ7.o0000OO = applicationContext;
                    hISPj7KHQ7.o0000OOO = new OooO00o();
                    a = new C9309HISPj7KHQ7(hISPj7KHQ7);
                }
            } catch (Throwable th) {
                while (true) {
                    Class<C9309HISPj7KHQ7> cls = C9309HISPj7KHQ7.class;
                    throw th;
                }
            }
        }
        return a;
    }

    public final void Wja3o2vx62(int i, int i2, Intent intent, C9315eyd3OXAZgV eyd3oxazgv) {
        this.e.HISPj7KHQ7(this.f6921b, i, i2, intent, eyd3oxazgv);
    }
}
