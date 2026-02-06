package oOOO0O0O.o000o0OO;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.android.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;

/* renamed from: oOOO0O0O.o000o0OO.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C1615OooO0oo implements C8378Oooo000 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C1615OooO0oo(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void dispose() {
        switch (this.o0000OO0) {
            case 0:
                String str = (String) this.o0000OO;
                Function1 function1 = (Function1) this.o0000OOO;
                C8255OooO0o0.OooOOO0(function1, "$observer");
                synchronized (OooO.LOCK) {
                    try {
                        OooO oooO = (OooO) OooO.fileObservers.get(str);
                        if (oooO != null) {
                            oooO.delegates.remove(function1);
                            if (oooO.delegates.isEmpty()) {
                                OooO.fileObservers.remove(str);
                                oooO.stopWatching();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                HISPj7KHQ7.OooOoOO((HISPj7KHQ7) this.o0000OO, (Runnable) this.o0000OOO);
                return;
        }
    }
}
