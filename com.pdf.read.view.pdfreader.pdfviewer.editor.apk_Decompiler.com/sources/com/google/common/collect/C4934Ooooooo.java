package com.google.common.collect;

import oOOO0O0O.o0Ooo.C5237o0000o0O;
import oOOO0O0O.o0Ooo.C5238o0000o0o;
import oOOO0O0O.o0Ooo.o000OO;

/* renamed from: com.google.common.collect.Ooooooo  reason: case insensitive filesystem */
public class C4934Ooooooo extends o000OO implements C5237o0000o0O {
    /* access modifiers changed from: private */
    public volatile C5238o0000o0o valueReference = MapMakerInternalMap.unsetWeakValueReference();

    public C4934Ooooooo(Object obj, int i) {
        super(obj, i);
    }

    public final Object getValue() {
        return this.valueReference.get();
    }

    public final C5238o0000o0o getValueReference() {
        return this.valueReference;
    }
}
