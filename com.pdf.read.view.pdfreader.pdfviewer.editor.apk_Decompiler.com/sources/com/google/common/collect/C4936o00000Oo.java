package com.google.common.collect;

import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

/* renamed from: com.google.common.collect.o00000Oo  reason: case insensitive filesystem */
public final class C4936o00000Oo implements C5368OooO0o {
    public final /* synthetic */ o00000OO o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4936o00000Oo(o00000OO o00000oo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = o00000oo;
    }

    public final Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((C4937o00000o0) this.o0000OO.o0000OOo).o0000OO0.column(obj);
            default:
                return ((C4938o00000oO) this.o0000OO.o0000OOo).o0000OO0.row(obj);
        }
    }
}
