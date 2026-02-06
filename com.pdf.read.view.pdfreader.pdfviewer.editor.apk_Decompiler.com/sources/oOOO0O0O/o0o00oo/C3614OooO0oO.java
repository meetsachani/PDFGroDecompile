package oOOO0O0O.o0O00OO;

import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o0O00O0o.cWbN6pumKk;
import oOOO0O0O.o0O0oo0o.C3947DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00OO.OooO0oO  reason: case insensitive filesystem */
public final class C3614OooO0oO {
    private static final String TAG = "DecodePath";
    private final Class<Object> dataClass;
    private final List<? extends C4729OyIbF7L6XB> decoders;
    private final String failureMessage;
    private final C1502DxDJysLV5r listPool;
    private final C3947DxDJysLV5r transcoder;

    public C3614OooO0oO(Class cls, Class cls2, Class cls3, List list, C3947DxDJysLV5r dxDJysLV5r, C1502DxDJysLV5r dxDJysLV5r2) {
        this.dataClass = cls;
        this.decoders = list;
        this.transcoder = dxDJysLV5r;
        this.listPool = dxDJysLV5r2;
        this.failureMessage = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: finally extract failed */
    public final C3627OooOoo HISPj7KHQ7(int i, int i2, cWbN6pumKk cwbn6pumkk, OooO0OO oooO0OO, C4731SJowARcXwM sJowARcXwM) {
        Object Wja3o2vx62 = this.listPool.Wja3o2vx62();
        C8368OooOo0o.OooOOo0(Wja3o2vx62, "Argument must not be null");
        List list = (List) Wja3o2vx62;
        try {
            C3627OooOoo Wja3o2vx622 = Wja3o2vx62(cwbn6pumkk, i, i2, sJowARcXwM, list);
            this.listPool.HISPj7KHQ7(list);
            return this.transcoder.SJowARcXwM(oooO0OO.HISPj7KHQ7(Wja3o2vx622), sJowARcXwM);
        } catch (Throwable th) {
            this.listPool.HISPj7KHQ7(list);
            throw th;
        }
    }

    public final C3627OooOoo Wja3o2vx62(cWbN6pumKk cwbn6pumkk, int i, int i2, C4731SJowARcXwM sJowARcXwM, List list) {
        int size = this.decoders.size();
        C3627OooOoo oooOoo = null;
        for (int i3 = 0; i3 < size; i3++) {
            C4729OyIbF7L6XB oyIbF7L6XB = (C4729OyIbF7L6XB) this.decoders.get(i3);
            try {
                if (oyIbF7L6XB.Wja3o2vx62(cwbn6pumkk.HISPj7KHQ7(), sJowARcXwM)) {
                    oooOoo = oyIbF7L6XB.HISPj7KHQ7(cwbn6pumkk.HISPj7KHQ7(), i, i2, sJowARcXwM);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable(TAG, 2)) {
                    Log.v(TAG, "Failed to decode data for " + oyIbF7L6XB, e);
                }
                list.add(e);
            }
            if (oooOoo != null) {
                break;
            }
        }
        if (oooOoo != null) {
            return oooOoo;
        }
        throw new GlideException(this.failureMessage, (List<Throwable>) new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.dataClass + ", decoders=" + this.decoders + ", transcoder=" + this.transcoder + '}';
    }
}
