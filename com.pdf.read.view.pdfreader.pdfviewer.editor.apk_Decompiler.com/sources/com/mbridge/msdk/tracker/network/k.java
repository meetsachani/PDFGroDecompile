package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.tracker.network.toolbox.f;
import com.mbridge.msdk.tracker.network.v;
import java.nio.charset.StandardCharsets;

public class k extends h<String> implements v.a {
    private final j<String> C;

    public k(int i, String str, String str2, long j, j<String> jVar) {
        super(i, str, 0, str2, j);
        this.C = jVar;
        a((v.a) this);
    }

    private void b(v<String> vVar) {
        j<String> jVar = this.C;
        if (jVar != null) {
            try {
                jVar.b(this, vVar, vVar.c.a);
            } catch (Exception e) {
                o0.b(h.B, "parseNetworkResponse error: ", e);
            }
        }
    }

    /* renamed from: e */
    public void a(String str) {
    }

    public v<String> a(q qVar) {
        try {
            v<String> a = v.a(new String(qVar.f6021b, StandardCharsets.UTF_8), f.a(qVar));
            a(a, qVar);
            return a;
        } catch (Throwable th) {
            o0.b(h.B, "parseNetworkResponse error: ", th);
            v<String> a2 = v.a(new a0(th));
            b(a2);
            return a2;
        }
    }

    private void a(v<String> vVar, q qVar) {
        j<String> jVar = this.C;
        if (jVar != null) {
            try {
                jVar.a(this, vVar, qVar);
            } catch (Exception e) {
                o0.b(h.B, "parseNetworkResponse error: ", e);
            }
        }
    }

    public void a(b0 b0Var) {
        b(v.a(b0Var));
    }
}
