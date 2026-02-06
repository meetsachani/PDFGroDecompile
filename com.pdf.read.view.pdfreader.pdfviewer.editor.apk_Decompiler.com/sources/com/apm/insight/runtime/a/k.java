package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.a;

final class k extends c {
    public k(Context context, b bVar, d dVar) {
        super(CrashType.LAUNCH, context, bVar, dVar);
    }

    public final a a(int i, a aVar) {
        a a = super.a(i, aVar);
        if (i == 0) {
            Header a2 = Header.a(this.f3231b);
            a2.c();
            a.a(a2);
            com.apm.insight.a.a(a, a2, this.a);
        } else if (i == 1) {
            Header d = a.d();
            d.d();
            d.e();
        } else if (i == 2) {
            Header.a(a.d());
            try {
                a.d().f().put("launch_did", com.apm.insight.i.a.a(this.f3231b));
            } catch (Throwable unused) {
            }
        } else if (i == 5) {
            Header.b(a.d());
        }
        return a;
    }
}
