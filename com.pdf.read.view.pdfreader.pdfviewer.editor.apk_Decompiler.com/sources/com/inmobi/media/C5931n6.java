package com.inmobi.media;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.n6  reason: case insensitive filesystem */
public final class C5931n6 extends Lambda implements Function2 {
    public final /* synthetic */ C5946o6 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5931n6(C5946o6 o6Var) {
        super(2);
        this.a = o6Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        Map map = (Map) obj2;
        C8255OooO0o0.OooOOO0(str, "trackerName");
        C8255OooO0o0.OooOOO0(map, "macros");
        Ra ra = this.a.d;
        if (ra != null) {
            Ya ya = ra.a;
            if (!ya.e) {
                ya.a(str, map);
            }
        }
        return Unit.INSTANCE;
    }
}
