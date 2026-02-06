package com.inmobi.media;

import android.content.Context;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.io.File;
import java.util.Calendar;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Ba extends Lambda implements Function0 {
    public final /* synthetic */ Ca a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f4335b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Ba(Ca ca, boolean z) {
        super(0);
        this.a = ca;
        this.f4335b = z;
    }

    public final Object invoke() {
        Ca ca = this.a;
        if (!ca.g.isEmpty() && !ca.h.isEmpty()) {
            String c = ca.c();
            C8255OooO0o0.OooOOO0(c, "<this>");
            if (!c.equals(JsonUtils.EMPTY_JSON)) {
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                if (this.a.j.length() == 0) {
                    Ca ca2 = this.a;
                    ScheduledExecutorService scheduledExecutorService = M6.a;
                    Context context = ca2.a;
                    C8255OooO0o0.OooOOO0(context, "context");
                    File file = new File(context.getFilesDir() + "/logging");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    ca2.j = context.getFilesDir() + "/logging/" + timeInMillis + ".txt";
                }
                Ca ca3 = this.a;
                if (N6.a("RemoteLogger", ca3.c(), ca3.j)) {
                    Ca ca4 = this.a;
                    boolean z = this.f4335b;
                    String str = ca4.j;
                    C6101z6 z6Var = new C6101z6(str, timeInMillis, 0, 0, z, ca4.k.get(), 12);
                    A6 d = Db.d();
                    d.getClass();
                    if (!R1.a(d, "filename=\"" + str + '\"', (String[]) null, (String) null, (String) null, (String) null, (Integer) null, 62).isEmpty()) {
                        d.b(z6Var);
                    } else {
                        int i = this.a.c;
                        d.a((Object) z6Var);
                        if (d.f4330b != null) {
                            C5855i5.a();
                        }
                        ScheduledExecutorService scheduledExecutorService2 = M6.a;
                        Ca ca5 = this.a;
                        L6.a(d, timeInMillis - ca5.f4338b, ca5.c);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
