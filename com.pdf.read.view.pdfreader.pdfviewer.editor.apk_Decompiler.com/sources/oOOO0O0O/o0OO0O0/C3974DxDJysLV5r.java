package oOOO0O0O.o0OO0o0;

import android.os.HandlerThread;
import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OO0o0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3974DxDJysLV5r {
    public int HISPj7KHQ7;
    public final ArrayList Wja3o2vx62;

    public /* synthetic */ C3974DxDJysLV5r(int i, ArrayList arrayList) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = arrayList;
    }

    public C3974DxDJysLV5r() {
        this.Wja3o2vx62 = new ArrayList();
        for (int i = 0; i < 3; i++) {
            HandlerThread handlerThread = new HandlerThread(C2371HISPj7KHQ7.cWbN6pumKk(i, "com.five-corp.io-"));
            handlerThread.start();
            this.Wja3o2vx62.add(handlerThread);
        }
        this.HISPj7KHQ7 = 0;
    }
}
