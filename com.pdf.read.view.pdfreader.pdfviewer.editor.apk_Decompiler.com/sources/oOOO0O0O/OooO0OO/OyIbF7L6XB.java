package oOOO0O0O.OooO0oo;

import android.os.Handler;
import android.os.Message;
import oOOO0O0O.o0Ooo00.C5312OooO0oo;
import oOOO0O0O.o0Ooo00.OooO;
import oOOO0O0O.o0oO0O0o.C4808OyIbF7L6XB;
import oOOO0O0O.o0oO0O0o.OooO0OO;

public final class OyIbF7L6XB implements Handler.Callback {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OyIbF7L6XB(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final boolean handleMessage(Message message) {
        switch (this.o0000OO0) {
            case 0:
                if (message.what != 0) {
                    return false;
                }
                ((OooO0O0) this.o0000OO).DxDJysLV5r((OooO00o) message.obj);
                return true;
            case 1:
                if (message.what != 0) {
                    return false;
                }
                ((OooO) this.o0000OO).DxDJysLV5r((C5312OooO0oo) message.obj);
                return true;
            default:
                int i = message.what;
                OooO0OO oooO0OO = (OooO0OO) this.o0000OO;
                if (i == 1) {
                    oooO0OO.OooO0O0((C4808OyIbF7L6XB) message.obj);
                    return true;
                }
                if (i == 2) {
                    oooO0OO.HISPj7KHQ7.BsUTWEAMAI((C4808OyIbF7L6XB) message.obj);
                }
                return false;
        }
    }
}
