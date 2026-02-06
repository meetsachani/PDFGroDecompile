package oOOO0O0O.o0Oo0O0;

import android.os.Bundle;
import android.os.Parcel;
import com.mbridge.msdk.foundation.controller.a;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Oo0O0.SJowARcXwM  reason: case insensitive filesystem */
public final class C4566SJowARcXwM implements OooO0O0 {
    private static final int INPUT_BUFFER_AVAILABLE = 0;
    private static final int INPUT_BUFFER_DEQUEUED = 1;
    private static final int INPUT_BUFFER_QUEUED = 2;
    private static final int OUTPUT_BUFFERS_COUNT = 2;
    private final Deque<OooO0o> availableOutputBuffers = new ArrayDeque();
    private final C4569eyd3OXAZgV cueDecoder = new Object();
    private final C4562OooO0o0 inputBuffer = new C4306cWbN6pumKk(1);
    private int inputBufferState;
    private boolean released;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Oo0O0.eyd3OXAZgV, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0Oo0O0.OooO0o0, oOOO0O0O.o0OOo0o0.cWbN6pumKk] */
    public C4566SJowARcXwM() {
        for (int i = 0; i < 2; i++) {
            this.availableOutputBuffers.addFirst(new C4565R7N8DF4OVS(this, 0));
        }
        this.inputBufferState = 0;
    }

    public static void Wja3o2vx62(C4566SJowARcXwM sJowARcXwM, OooO0o oooO0o) {
        C3607eyd3OXAZgV.OooO0Oo(sJowARcXwM.availableOutputBuffers.size() < 2);
        C3607eyd3OXAZgV.OooO00o(!sJowARcXwM.availableOutputBuffers.contains(oooO0o));
        oooO0o.Wja3o2vx62();
        sJowARcXwM.availableOutputBuffers.addFirst(oooO0o);
    }

    public final void HISPj7KHQ7(C4562OooO0o0 oooO0o0) {
        boolean z = true;
        C3607eyd3OXAZgV.OooO0Oo(!this.released);
        C3607eyd3OXAZgV.OooO0Oo(this.inputBufferState == 1);
        if (this.inputBuffer != oooO0o0) {
            z = false;
        }
        C3607eyd3OXAZgV.OooO00o(z);
        this.inputBufferState = 2;
    }

    public final Object dequeueInputBuffer() {
        C3607eyd3OXAZgV.OooO0Oo(!this.released);
        if (this.inputBufferState != 0) {
            return null;
        }
        this.inputBufferState = 1;
        return this.inputBuffer;
    }

    public final Object dequeueOutputBuffer() {
        C3607eyd3OXAZgV.OooO0Oo(!this.released);
        if (this.inputBufferState != 2 || this.availableOutputBuffers.isEmpty()) {
            return null;
        }
        OooO0o removeFirst = this.availableOutputBuffers.removeFirst();
        if (this.inputBuffer.DxDJysLV5r(4)) {
            removeFirst.HISPj7KHQ7(4);
        } else {
            C4562OooO0o0 oooO0o0 = this.inputBuffer;
            long j = oooO0o0.o0000OOo;
            C4569eyd3OXAZgV eyd3oxazgv = this.cueDecoder;
            ByteBuffer byteBuffer = oooO0o0.o0000OO;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            eyd3oxazgv.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.unmarshall(array, 0, array.length);
            obtain.setDataPosition(0);
            Bundle readBundle = obtain.readBundle(Bundle.class.getClassLoader());
            obtain.recycle();
            ArrayList parcelableArrayList = readBundle.getParcelableArrayList(a.q);
            parcelableArrayList.getClass();
            C4568cWbN6pumKk cwbn6pumkk = new C4568cWbN6pumKk(j, C4651Wja3o2vx62.OooOoO0(C4567Wja3o2vx62.o000OoO, parcelableArrayList));
            removeFirst.cWbN6pumKk(this.inputBuffer.o0000OOo, cwbn6pumkk, 0);
        }
        this.inputBuffer.Wja3o2vx62();
        this.inputBufferState = 0;
        return removeFirst;
    }

    public final void flush() {
        C3607eyd3OXAZgV.OooO0Oo(!this.released);
        this.inputBuffer.Wja3o2vx62();
        this.inputBufferState = 0;
    }

    public final void release() {
        this.released = true;
    }

    public final void setPositionUs(long j) {
    }
}
