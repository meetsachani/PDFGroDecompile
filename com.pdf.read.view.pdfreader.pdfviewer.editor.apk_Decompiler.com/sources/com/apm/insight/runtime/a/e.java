package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.a;

public final class e extends c {
    public e(Context context, b bVar, d dVar) {
        super(CrashType.BLOCK, context, bVar, dVar);
    }

    public final a a(a aVar) {
        a a = super.a(aVar);
        com.apm.insight.a.a(a, (Header) null, this.a);
        return a;
    }

    public final boolean b() {
        return true;
    }

    public final boolean c() {
        return false;
    }
}
