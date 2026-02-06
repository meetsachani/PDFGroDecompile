package oOOO0O0O.oO0oOoo0;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7028OooOOoo;
import kotlinx.coroutines.flow.internal.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.oO0oOoo0.Ooooo00  reason: case insensitive filesystem */
public abstract class C8497Ooooo00 {
    public static final C8569OooOOOo HISPj7KHQ7 = new C8569OooOOOo("NO_VALUE");

    public static final C8507R7N8DF4OVS DxDJysLV5r(C8494OoooOo0 ooooOo0, C9869SJowARcXwM sJowARcXwM, int i, BufferOverflow bufferOverflow) {
        return ((i == 0 || i == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? ooooOo0 : new Wja3o2vx62(ooooOo0, sJowARcXwM, i, bufferOverflow);
    }

    public static final C7028OooOOoo HISPj7KHQ7(int i, int i2, BufferOverflow bufferOverflow) {
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "replay cannot be negative, but was ").toString());
        } else if (i2 < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "extraBufferCapacity cannot be negative, but was ").toString());
        } else if (i > 0 || i2 > 0 || bufferOverflow == BufferOverflow.SUSPEND) {
            int i3 = i2 + i;
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            return new C7028OooOOoo(i, i3, bufferOverflow);
        } else {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + bufferOverflow).toString());
        }
    }

    public static /* synthetic */ C7028OooOOoo Wja3o2vx62(int i, int i2, BufferOverflow bufferOverflow, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return HISPj7KHQ7(i, i2, bufferOverflow);
    }

    public static final void eyd3OXAZgV(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }
}
