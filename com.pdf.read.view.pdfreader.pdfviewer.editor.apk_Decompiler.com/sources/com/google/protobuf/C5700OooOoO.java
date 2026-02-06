package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0o00oo0.C6133Oooo00O;
import oOOO0O0O.o0o00oo0.o0O0O00;

/* renamed from: com.google.protobuf.OooOoO  reason: case insensitive filesystem */
public final class C5700OooOoO {
    private final Iterator<Map.Entry<C5704OooOoo0, Object>> iter;
    private final boolean messageSetWireFormat;
    private Map.Entry<C5704OooOoo0, Object> next;
    final /* synthetic */ C5702OooOoOO this$0;

    public /* synthetic */ C5700OooOoO(C5702OooOoOO oooOoOO, boolean z, C5701OooOoO0 oooOoO0) {
        this(oooOoOO, z);
    }

    public void writeUntil(int i, OooO oooO) throws IOException {
        while (true) {
            Map.Entry<C5704OooOoo0, Object> entry = this.next;
            if (entry != null && entry.getKey().getNumber() < i) {
                C5704OooOoo0 key = this.next.getKey();
                if (!this.messageSetWireFormat || key.getLiteJavaType() != WireFormat$JavaType.MESSAGE || key.isRepeated()) {
                    C5699OooOo0o.writeField(key, this.next.getValue(), oooO);
                } else {
                    oooO.writeMessageSetExtension(key.getNumber(), (o0O0O00) this.next.getValue());
                }
                if (this.iter.hasNext()) {
                    this.next = this.iter.next();
                } else {
                    this.next = null;
                }
            } else {
                return;
            }
        }
    }

    private C5700OooOoO(C5702OooOoOO oooOoOO, boolean z) {
        this.this$0 = oooOoOO;
        Iterator<Map.Entry<C6133Oooo00O, Object>> it2 = oooOoOO.extensions.iterator();
        this.iter = it2;
        if (it2.hasNext()) {
            this.next = it2.next();
        }
        this.messageSetWireFormat = z;
    }
}
