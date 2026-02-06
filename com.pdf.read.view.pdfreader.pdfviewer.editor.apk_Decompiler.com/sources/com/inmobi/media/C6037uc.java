package com.inmobi.media;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.uc  reason: case insensitive filesystem */
public final class C6037uc {
    public final C5907lc a;

    /* renamed from: b  reason: collision with root package name */
    public final Eb f4579b;
    public final C6051vc c;

    public C6037uc(C5907lc lcVar, List list) {
        C8255OooO0o0.OooOOO0(lcVar, "telemetryConfigMetaData");
        C8255OooO0o0.OooOOO0(list, "samplingEvents");
        this.a = lcVar;
        double random = Math.random();
        this.f4579b = new Eb(lcVar, random, list);
        this.c = new C6051vc(lcVar, random);
    }

    public final int a(C5922mc mcVar, String str) {
        C8255OooO0o0.OooOOO0(mcVar, "telemetryEventType");
        C8255OooO0o0.OooOOO0(str, "eventType");
        int ordinal = mcVar.ordinal();
        if (ordinal == 0) {
            Eb eb = this.f4579b;
            eb.getClass();
            if (!eb.c.contains(str)) {
                return 1;
            }
            if (eb.f4349b < eb.a.g) {
                C5862ic icVar = C5862ic.a;
            }
            return 0;
        } else if (ordinal == 1) {
            C6051vc vcVar = this.c;
            vcVar.getClass();
            if (vcVar.f4583b < vcVar.a.g) {
                C5862ic icVar2 = C5862ic.a;
            }
            return 0;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return 2;
    }
}
