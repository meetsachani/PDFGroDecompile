package oOOO0O0O.o0O00OO;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o0O00O0o.cWbN6pumKk;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00OO.OooOoOO  reason: case insensitive filesystem */
public final class C3626OooOoOO {
    private final Class<Object> dataClass;
    private final List<? extends C3614OooO0oO> decodePaths;
    private final String failureMessage;
    private final C1502DxDJysLV5r listPool;

    public C3626OooOoOO(Class cls, Class cls2, Class cls3, List list, C1502DxDJysLV5r dxDJysLV5r) {
        this.dataClass = cls;
        this.listPool = dxDJysLV5r;
        if (!list.isEmpty()) {
            this.decodePaths = list;
            this.failureMessage = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final C3627OooOoo HISPj7KHQ7(int i, int i2, cWbN6pumKk cwbn6pumkk, OooO0OO oooO0OO, C4731SJowARcXwM sJowARcXwM) {
        C3627OooOoo oooOoo;
        Object Wja3o2vx62 = this.listPool.Wja3o2vx62();
        C8368OooOo0o.OooOOo0(Wja3o2vx62, "Argument must not be null");
        List list = (List) Wja3o2vx62;
        try {
            int size = this.decodePaths.size();
            oooOoo = null;
            for (int i3 = 0; i3 < size; i3++) {
                oooOoo = ((C3614OooO0oO) this.decodePaths.get(i3)).HISPj7KHQ7(i, i2, cwbn6pumkk, oooO0OO, sJowARcXwM);
                if (oooOoo != null) {
                    break;
                }
            }
        } catch (GlideException e) {
            list.add(e);
        } catch (Throwable th) {
            this.listPool.HISPj7KHQ7(list);
            throw th;
        }
        if (oooOoo != null) {
            this.listPool.HISPj7KHQ7(list);
            return oooOoo;
        }
        throw new GlideException(this.failureMessage, (List<Throwable>) new ArrayList(list));
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.decodePaths.toArray()) + '}';
    }
}
