package oOOO0O0O.o0Ooo;

import com.google.common.collect.MutableClassToInstanceMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.o0Ooo.OooO0oO  reason: case insensitive filesystem */
public final class C5174OooO0oO extends o00O0000 {
    public final /* synthetic */ int o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5174OooO0oO(Iterator it2, int i) {
        super(it2, 0);
        this.o0000OOO = i;
    }

    public final Object HISPj7KHQ7(Object obj) {
        switch (this.o0000OOO) {
            case 0:
                return ((C5280o000oo0O) obj).getValue();
            case 1:
                return ((Map.Entry) obj).getValue();
            case 2:
                return new o000OO00((Map.Entry) obj);
            case 3:
                return ((C5250o000OO0o) obj).getElement();
            default:
                return MutableClassToInstanceMap.checkedEntry((Map.Entry) obj);
        }
    }
}
