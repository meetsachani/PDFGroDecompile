package oOOO0O0O.o0oO0O0o;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.bumptech.glide.HISPj7KHQ7;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OooO0oo.OyIbF7L6XB;
import oOOO0O0O.o0O000oo.C3599OooO0OO;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.o0O00O0.R7N8DF4OVS;
import oOOO0O0O.o0O00O0.Wja3o2vx62;
import oOOO0O0O.o0O00OO.OooO;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00o0O.C3717eyd3OXAZgV;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooO0OO {
    public final C3601OooO0o0 HISPj7KHQ7;
    private final DxDJysLV5r bitmapPool;
    private final List<C4804OooO00o> callbacks = new ArrayList();
    private C4808OyIbF7L6XB current;
    private Bitmap firstFrame;
    private int firstFrameSize;
    private final Wja3o2vx62 gifDecoder;
    private final Handler handler;
    private int height;
    private boolean isCleared;
    private boolean isLoadPending;
    private boolean isRunning;
    private C4808OyIbF7L6XB next;
    @Nullable
    private C4805OooO0O0 onEveryFrameListener;
    private C4808OyIbF7L6XB pendingTarget;
    private C3599OooO0OO requestBuilder;
    private boolean startFromFirstFrame;
    private C4728OooO0O0 transformation;
    private int width;

    public OooO0OO(HISPj7KHQ7 hISPj7KHQ7, R7N8DF4OVS r7n8df4ovs, int i, int i2, C3717eyd3OXAZgV eyd3oxazgv, Bitmap bitmap) {
        DxDJysLV5r eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
        C3601OooO0o0 OooO0OO = HISPj7KHQ7.OooO0OO(hISPj7KHQ7.BsUTWEAMAI());
        C3599OooO0OO o000oOoO = HISPj7KHQ7.OooO0OO(hISPj7KHQ7.BsUTWEAMAI()).eyd3OXAZgV().HISPj7KHQ7(((C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) new C3763HISPj7KHQ7().BsUTWEAMAI(OooO.Wja3o2vx62)).OoooO()).Oooo0oo()).OooOoo(i, i2));
        this.HISPj7KHQ7 = OooO0OO;
        Handler handler2 = new Handler(Looper.getMainLooper(), new OyIbF7L6XB(this, 2));
        this.bitmapPool = eyd3OXAZgV;
        this.handler = handler2;
        this.requestBuilder = o000oOoO;
        this.gifDecoder = r7n8df4ovs;
        OooO0OO(eyd3oxazgv, bitmap);
    }

    public final Bitmap BsUTWEAMAI() {
        return this.firstFrame;
    }

    public final int DxDJysLV5r() {
        C4808OyIbF7L6XB oyIbF7L6XB = this.current;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.o0000OO0;
        }
        return -1;
    }

    public final void HISPj7KHQ7() {
        this.callbacks.clear();
        Bitmap bitmap = this.firstFrame;
        if (bitmap != null) {
            this.bitmapPool.DxDJysLV5r(bitmap);
            this.firstFrame = null;
        }
        this.isRunning = false;
        C4808OyIbF7L6XB oyIbF7L6XB = this.current;
        C3601OooO0o0 oooO0o0 = this.HISPj7KHQ7;
        if (oyIbF7L6XB != null) {
            oooO0o0.BsUTWEAMAI(oyIbF7L6XB);
            this.current = null;
        }
        C4808OyIbF7L6XB oyIbF7L6XB2 = this.next;
        if (oyIbF7L6XB2 != null) {
            oooO0o0.BsUTWEAMAI(oyIbF7L6XB2);
            this.next = null;
        }
        C4808OyIbF7L6XB oyIbF7L6XB3 = this.pendingTarget;
        if (oyIbF7L6XB3 != null) {
            oooO0o0.BsUTWEAMAI(oyIbF7L6XB3);
            this.pendingTarget = null;
        }
        ((R7N8DF4OVS) this.gifDecoder).Wja3o2vx62();
        this.isCleared = true;
    }

    public final void OooO00o() {
        if (this.isRunning && !this.isLoadPending) {
            if (this.startFromFirstFrame) {
                C8368OooOo0o.OooOOOO(this.pendingTarget == null, "Pending target must be null when starting from the first frame");
                ((R7N8DF4OVS) this.gifDecoder).OooO00o();
                this.startFromFirstFrame = false;
            }
            C4808OyIbF7L6XB oyIbF7L6XB = this.pendingTarget;
            if (oyIbF7L6XB != null) {
                this.pendingTarget = null;
                OooO0O0(oyIbF7L6XB);
                return;
            }
            this.isLoadPending = true;
            long uptimeMillis = SystemClock.uptimeMillis() + ((long) ((R7N8DF4OVS) this.gifDecoder).SJowARcXwM());
            ((R7N8DF4OVS) this.gifDecoder).HISPj7KHQ7();
            this.next = new C4808OyIbF7L6XB(this.handler, ((R7N8DF4OVS) this.gifDecoder).DxDJysLV5r(), uptimeMillis);
            C3599OooO0OO OooooO0 = this.requestBuilder.HISPj7KHQ7((C3764R7N8DF4OVS) new C3763HISPj7KHQ7().Oooo0o(new oOOO0O0O.o0O0OO0.DxDJysLV5r(Double.valueOf(Math.random())))).OooooO0(this.gifDecoder);
            OooooO0.Ooooo00(this.next, OooooO0, oOOO0O0O.o0O0OO0O.R7N8DF4OVS.Wja3o2vx62());
        }
    }

    public final void OooO0O0(C4808OyIbF7L6XB oyIbF7L6XB) {
        this.isLoadPending = false;
        if (this.isCleared) {
            this.handler.obtainMessage(2, oyIbF7L6XB).sendToTarget();
        } else if (this.isRunning) {
            if (oyIbF7L6XB.HISPj7KHQ7() != null) {
                Bitmap bitmap = this.firstFrame;
                if (bitmap != null) {
                    this.bitmapPool.DxDJysLV5r(bitmap);
                    this.firstFrame = null;
                }
                C4808OyIbF7L6XB oyIbF7L6XB2 = this.current;
                this.current = oyIbF7L6XB;
                for (int size = this.callbacks.size() - 1; size >= 0; size--) {
                    ((C4809R7N8DF4OVS) this.callbacks.get(size)).DxDJysLV5r();
                }
                if (oyIbF7L6XB2 != null) {
                    this.handler.obtainMessage(2, oyIbF7L6XB2).sendToTarget();
                }
            }
            OooO00o();
        } else if (this.startFromFirstFrame) {
            this.handler.obtainMessage(2, oyIbF7L6XB).sendToTarget();
        } else {
            this.pendingTarget = oyIbF7L6XB;
        }
    }

    public final void OooO0OO(C4728OooO0O0 oooO0O0, Bitmap bitmap) {
        C8368OooOo0o.OooOOo0(oooO0O0, "Argument must not be null");
        this.transformation = oooO0O0;
        C8368OooOo0o.OooOOo0(bitmap, "Argument must not be null");
        this.firstFrame = bitmap;
        this.requestBuilder = this.requestBuilder.HISPj7KHQ7(new C3763HISPj7KHQ7().OoooO0O(oooO0O0, true));
        this.firstFrameSize = OooO0o.eyd3OXAZgV(bitmap);
        this.width = bitmap.getWidth();
        this.height = bitmap.getHeight();
    }

    public final void OooO0Oo(C4804OooO00o oooO00o) {
        if (this.isCleared) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        } else if (!this.callbacks.contains(oooO00o)) {
            boolean isEmpty = this.callbacks.isEmpty();
            this.callbacks.add(oooO00o);
            if (isEmpty && !this.isRunning) {
                this.isRunning = true;
                this.isCleared = false;
                OooO00o();
            }
        } else {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
    }

    public final void OooO0o0(C4804OooO00o oooO00o) {
        this.callbacks.remove(oooO00o);
        if (this.callbacks.isEmpty()) {
            this.isRunning = false;
        }
    }

    public final int OyIbF7L6XB() {
        return this.width;
    }

    public final int R7N8DF4OVS() {
        return ((R7N8DF4OVS) this.gifDecoder).R7N8DF4OVS();
    }

    public final int SJowARcXwM() {
        return ((R7N8DF4OVS) this.gifDecoder).eyd3OXAZgV() + this.firstFrameSize;
    }

    public final ByteBuffer Wja3o2vx62() {
        return ((R7N8DF4OVS) this.gifDecoder).BsUTWEAMAI().asReadOnlyBuffer();
    }

    public final int cWbN6pumKk() {
        return this.height;
    }

    public final Bitmap eyd3OXAZgV() {
        C4808OyIbF7L6XB oyIbF7L6XB = this.current;
        return oyIbF7L6XB != null ? oyIbF7L6XB.HISPj7KHQ7() : this.firstFrame;
    }
}
