package com.inmobi.media;

import java.util.Iterator;
import kotlin.reflect.KProperty;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOOO.C8277HISPj7KHQ7;

public final class Q4 extends C8277HISPj7KHQ7 {
    public final /* synthetic */ R4 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Q4(I9 i9, R4 r4) {
        super(i9);
        this.a = r4;
    }

    public final void afterChange(KProperty kProperty, Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(kProperty, "property");
        I9 i9 = (I9) obj2;
        if (J9.a((I9) obj) != J9.a(i9)) {
            Iterator it2 = this.a.f4415b.iterator();
            while (it2.hasNext()) {
                ((L9) it2.next()).a(i9);
            }
        }
    }
}
