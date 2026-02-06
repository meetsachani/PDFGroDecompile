package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import oOOO0O0O.o0Ooo.C5237o0000o0O;
import oOOO0O0O.o0Ooo.C5238o0000o0o;
import oOOO0O0O.o0Ooo.o0000O;

/* renamed from: com.google.common.collect.o00o0O  reason: case insensitive filesystem */
public class C4941o00o0O extends o0000O implements C5237o0000o0O {
    /* access modifiers changed from: private */
    public volatile C5238o0000o0o valueReference = MapMakerInternalMap.unsetWeakValueReference();

    public C4941o00o0O(ReferenceQueue referenceQueue, Object obj, int i) {
        super(referenceQueue, obj, i);
    }

    public final Object getValue() {
        return this.valueReference.get();
    }

    public final C5238o0000o0o getValueReference() {
        return this.valueReference;
    }
}
