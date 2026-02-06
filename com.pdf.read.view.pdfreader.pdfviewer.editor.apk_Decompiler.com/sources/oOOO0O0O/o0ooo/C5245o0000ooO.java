package oOOO0O0O.o0Ooo;

import com.google.common.collect.oo000o;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o00OO0O.C2245OooO0Oo;

/* renamed from: oOOO0O0O.o0Ooo.o0000ooO  reason: case insensitive filesystem */
public final class C5245o0000ooO extends o000O000 {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ Map o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5245o0000ooO(Map map, int i) {
        super(0);
        this.o0000OOO = i;
        this.o0000OOo = map;
    }

    public final Map HISPj7KHQ7() {
        switch (this.o0000OOO) {
            case 0:
                return (o000) this.o0000OOo;
            case 1:
                return (C5256o000OoO) this.o0000OOo;
            default:
                return (o000O) this.o0000OOo;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OOO) {
            case 0:
                return ((OooO0O0) ((o000) this.o0000OOo)).o0000OO0.DxDJysLV5r();
            case 1:
                return ((C5256o000OoO) this.o0000OOo).HISPj7KHQ7();
            default:
                Set keySet = ((o000O) this.o0000OOo).multimap.keySet();
                return new oo000o(keySet.iterator(), new C2245OooO0Oo(this, 2));
        }
    }

    public boolean remove(Object obj) {
        switch (this.o0000OOO) {
            case 2:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                ((o000O) this.o0000OOo).cWbN6pumKk(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }
}
