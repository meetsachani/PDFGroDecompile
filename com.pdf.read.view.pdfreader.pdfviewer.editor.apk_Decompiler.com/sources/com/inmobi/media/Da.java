package com.inmobi.media;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Da extends Lambda implements Function1 {
    public static final Da a = new Da();

    public Da() {
        super(1);
    }

    public final Object invoke(Object obj) {
        C5747b2 b2Var = (C5747b2) obj;
        C8255OooO0o0.OooOOO0(b2Var, "it");
        int i = b2Var.a;
        if (i != 1 && i != 2) {
            switch (i) {
                case 150:
                case 151:
                case 152:
                    Map map = b2Var.c;
                    if (map != null && map.containsKey("data")) {
                        Object obj2 = b2Var.c.get("data");
                        C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
                        C6072x5 x5Var = (C6072x5) obj2;
                        B6 b6 = Ea.a;
                        boolean z = x5Var instanceof C5838h3;
                        if (!z && !(x5Var instanceof zd)) {
                            if (Ea.e.getANRConfig().getAppExitReason().getReportToLogs() && (x5Var instanceof C5746b1)) {
                                new E5(Ea.e.getANRConfig().getAppExitReason().getIncompleteLogThresholdTime()).a(x5Var.a, x5Var.a(), ((C5746b1) x5Var).g, x5Var.f4420b);
                                break;
                            }
                        } else {
                            Iterator it2 = C5870j5.a().iterator();
                            while (it2.hasNext()) {
                                C6050vb vbVar = (C6050vb) it2.next();
                                B6 b62 = B6.ERROR;
                                String str = "TYPE - " + x5Var.a + ", TIMESTAMP - " + x5Var.f4420b + ", PAYLOAD - " + x5Var.a();
                                vbVar.getClass();
                                C8255OooO0o0.OooOOO0(b62, "logLevel");
                                C8255OooO0o0.OooOOO0(str, "message");
                                vbVar.a.a(b62, "LOGGER CRASH", str);
                                if (z) {
                                    vbVar.a.b();
                                }
                            }
                            break;
                        }
                    }
                    break;
            }
        } else {
            B6 b63 = Ea.a;
            Iterator it3 = C5870j5.a().iterator();
            while (it3.hasNext()) {
                C6050vb vbVar2 = (C6050vb) it3.next();
                B6 b64 = B6.ERROR;
                String str2 = "SYSTEM SHUTDOWN RECEIVED - " + i;
                vbVar2.getClass();
                C8255OooO0o0.OooOOO0(b64, "logLevel");
                C8255OooO0o0.OooOOO0(str2, "message");
                vbVar2.a.a(b64, "LOGGER CRASH", str2);
                vbVar2.a.b();
            }
            AtomicBoolean atomicBoolean = Ea.c;
            atomicBoolean.set(false);
            C5842h7 f = Kb.f();
            Da da = Ea.g;
            f.a((Function1) da);
            Ea.f4348b = null;
            atomicBoolean.set(false);
            Kb.f().a((Function1) da);
            Ea.f4348b = null;
        }
        return Unit.INSTANCE;
    }
}
