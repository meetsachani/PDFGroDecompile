package oOOO0O0O.OooO0oo;

import android.os.Handler;
import android.os.Message;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0Ooo00.C5308OooO0OO;

/* renamed from: oOOO0O0O.OooO0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0402HISPj7KHQ7 implements Handler.Callback {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0402HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    public final boolean handleMessage(Message message) {
        switch (this.o0000OO0) {
            case 0:
                int i = message.what;
                if (i == 0) {
                    ((DxDJysLV5r) message.obj).getClass();
                    throw null;
                } else if (i != 1) {
                    return false;
                } else {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) message.obj;
                    if (dxDJysLV5r.eyd3OXAZgV()) {
                        throw null;
                    }
                    dxDJysLV5r.Wja3o2vx62();
                    throw null;
                }
            case 1:
                if (message.what != 1) {
                    return false;
                }
                ((C3627OooOoo) message.obj).HISPj7KHQ7();
                return true;
            default:
                int i2 = message.what;
                if (i2 == 0) {
                    ((C5308OooO0OO) message.obj).OooOOO0();
                    return true;
                } else if (i2 != 1) {
                    return false;
                } else {
                    ((C5308OooO0OO) message.obj).OooO0oO(message.arg1);
                    return true;
                }
        }
    }
}
