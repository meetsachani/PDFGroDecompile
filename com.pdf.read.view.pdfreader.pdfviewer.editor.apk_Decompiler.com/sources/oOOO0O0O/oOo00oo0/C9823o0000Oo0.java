package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C7015ooOO;
import java.util.Map;
import oOOO0O0O.oO00OOoo.C7321DxDJysLV5r;

/* renamed from: oOOO0O0O.oOo00Oo0.o0000Oo0  reason: case insensitive filesystem */
public final class C9823o0000Oo0 extends BsUTWEAMAI {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C9823o0000Oo0(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final Object getKey() {
        switch (this.o0000OO0) {
            case 0:
                return ((Map.Entry) this.o0000OO).getKey();
            case 1:
                return ((Map.Entry) this.o0000OO).getKey();
            default:
                return this.o0000OOO;
        }
    }

    public final Object getValue() {
        switch (this.o0000OO0) {
            case 0:
                Map.Entry entry = (Map.Entry) this.o0000OO;
                entry.getKey();
                return ((C7321DxDJysLV5r) this.o0000OOO).o0000OO0.apply(entry.getValue());
            case 1:
                return ((Map) ((Map.Entry) this.o0000OO).getValue()).get(((C7015ooOO) this.o0000OOO).o0000OO.o0000OO0);
            default:
                return ((C9854o000o000) ((OooO) ((o0ooOOo) this.o0000OO).o0000OOo).o0000OOo).get(this.o0000OOO);
        }
    }

    public Object setValue(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                Object obj2 = ((C7015ooOO) this.o0000OOO).o0000OO.o0000OO0;
                obj.getClass();
                return ((Map) ((Map.Entry) this.o0000OO).getValue()).put(obj2, obj);
            case 2:
                return ((C9854o000o000) ((OooO) ((o0ooOOo) this.o0000OO).o0000OOo).o0000OOo).put(this.o0000OOO, obj);
            default:
                return super.setValue(obj);
        }
    }

    public C9823o0000Oo0(C7015ooOO oooo, Map.Entry entry) {
        this.o0000OO0 = 1;
        this.o0000OOO = oooo;
        this.o0000OO = entry;
    }
}
