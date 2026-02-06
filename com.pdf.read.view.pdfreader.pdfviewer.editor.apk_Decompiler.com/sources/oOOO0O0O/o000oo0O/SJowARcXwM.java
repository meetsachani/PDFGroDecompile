package oOOO0O0O.o000oo0O;

import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class SJowARcXwM {
    public static final R7N8DF4OVS OooO00o = new R7N8DF4OVS(3);
    public static final R7N8DF4OVS OooO0O0 = new R7N8DF4OVS(4);
    public static final R7N8DF4OVS OooO0OO = new R7N8DF4OVS(5);
    public static final R7N8DF4OVS OooO0Oo = new R7N8DF4OVS(0);
    public static final R7N8DF4OVS OyIbF7L6XB = new R7N8DF4OVS(2);
    public static final R7N8DF4OVS SJowARcXwM = new R7N8DF4OVS(1);
    private static final float THRESHOLD_MULTIPLIER = 0.75f;
    private static final float UNSET = Float.MAX_VALUE;
    public final OyIbF7L6XB BsUTWEAMAI;
    public final Object DxDJysLV5r;
    public float HISPj7KHQ7 = 0.0f;
    public boolean R7N8DF4OVS = false;
    public float Wja3o2vx62 = UNSET;
    public final float cWbN6pumKk = -3.4028235E38f;
    public boolean eyd3OXAZgV = false;
    private final ArrayList<Object> mEndListeners = new ArrayList<>();
    private long mLastFrameTime = 0;
    private float mMinVisibleChange;
    private final ArrayList<Object> mUpdateListeners = new ArrayList<>();

    public SJowARcXwM(Object obj, OyIbF7L6XB oyIbF7L6XB) {
        this.DxDJysLV5r = obj;
        this.BsUTWEAMAI = oyIbF7L6XB;
        if (oyIbF7L6XB == OooO00o || oyIbF7L6XB == OooO0O0 || oyIbF7L6XB == OooO0OO) {
            this.mMinVisibleChange = 0.1f;
        } else if (oyIbF7L6XB == OooO0Oo) {
            this.mMinVisibleChange = 0.00390625f;
        } else if (oyIbF7L6XB == SJowARcXwM || oyIbF7L6XB == OyIbF7L6XB) {
            this.mMinVisibleChange = 0.00390625f;
        } else {
            this.mMinVisibleChange = 1.0f;
        }
    }

    public abstract boolean DxDJysLV5r(long j);

    public final boolean HISPj7KHQ7(long j) {
        long j2 = this.mLastFrameTime;
        int i = 0;
        if (j2 == 0) {
            this.mLastFrameTime = j;
            eyd3OXAZgV(this.Wja3o2vx62);
            return false;
        }
        this.mLastFrameTime = j;
        boolean DxDJysLV5r2 = DxDJysLV5r(j - j2);
        float min = Math.min(this.Wja3o2vx62, UNSET);
        this.Wja3o2vx62 = min;
        float max = Math.max(min, this.cWbN6pumKk);
        this.Wja3o2vx62 = max;
        eyd3OXAZgV(max);
        if (DxDJysLV5r2) {
            this.R7N8DF4OVS = false;
            ThreadLocal threadLocal = BsUTWEAMAI.Wja3o2vx62;
            if (threadLocal.get() == null) {
                threadLocal.set(new BsUTWEAMAI());
            }
            ((BsUTWEAMAI) threadLocal.get()).DxDJysLV5r(this);
            this.mLastFrameTime = 0;
            this.eyd3OXAZgV = false;
            while (i < this.mEndListeners.size()) {
                if (this.mEndListeners.get(i) == null) {
                    i++;
                } else {
                    C2371HISPj7KHQ7.OooOo00(this.mEndListeners.get(i));
                    throw null;
                }
            }
            ArrayList<Object> arrayList = this.mEndListeners;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size) == null) {
                    arrayList.remove(size);
                }
            }
        }
        return DxDJysLV5r2;
    }

    public final float Wja3o2vx62() {
        return this.mMinVisibleChange * 0.75f;
    }

    public final void eyd3OXAZgV(float f) {
        this.BsUTWEAMAI.Wja3o2vx62(this.DxDJysLV5r, f);
        int i = 0;
        while (i < this.mUpdateListeners.size()) {
            if (this.mUpdateListeners.get(i) == null) {
                i++;
            } else {
                C2371HISPj7KHQ7.OooOo00(this.mUpdateListeners.get(i));
                throw null;
            }
        }
        ArrayList<Object> arrayList = this.mUpdateListeners;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }
}
