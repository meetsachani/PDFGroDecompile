package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9794Oooo0oo;

public final class HISPj7KHQ7 extends C9794Oooo0oo {
    public final /* synthetic */ Map.Entry o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Iterator o0000OOO;

    public /* synthetic */ HISPj7KHQ7(Iterator it2, Map.Entry entry, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = it2;
        this.o0000OO = entry;
    }

    public final Map.Entry HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public final Object delegate() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return this.o0000OO;
        }
    }

    public Object getValue() {
        switch (this.o0000OO0) {
            case 1:
                return o0ooOOo.Wja3o2vx62(((Synchronized$SynchronizedAsMapEntries) ((C7013o0ooOO0) this.o0000OOO).o0000OOO).mutex, (Collection) this.o0000OO.getValue());
            default:
                return super.getValue();
        }
    }

    public Object setValue(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000OOO;
                C6887OooO0oo.OooOOo(C6997OoooOOo.Wja3o2vx62(this, ((eyd3OXAZgV) wja3o2vx62.o0000OOo).o0000OOO), "entry no longer in map");
                if (C9591OooOO0o.OooO0oo(obj, getValue())) {
                    return obj;
                }
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) wja3o2vx62.o0000OOo;
                C6887OooO0oo.OooOO0O(!eyd3oxazgv.o0000OO.containsValue(obj), "value already present: %s", obj);
                Object value = this.o0000OO.setValue(obj);
                C6887OooO0oo.OooOOo(C9591OooOO0o.OooO0oo(obj, eyd3oxazgv.o0000OO.get(getKey())), "entry no longer in map");
                eyd3oxazgv.o0000OO.updateInverseMap(getKey(), true, value, obj);
                return value;
            default:
                return super.setValue(obj);
        }
    }
}
