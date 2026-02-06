package oOOO0O0O.o00o0Oo;

import java.util.concurrent.ExecutionException;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class OyIbF7L6XB implements Runnable {
    private C2806DxDJysLV5r mExecutionListener;
    private C5537OooOoOO mFuture;
    private final C2904OyIbF7L6XB mWorkGenerationalId;

    public OyIbF7L6XB(C2806DxDJysLV5r dxDJysLV5r, C2904OyIbF7L6XB oyIbF7L6XB, C5537OooOoOO oooOoOO) {
        this.mExecutionListener = dxDJysLV5r;
        this.mWorkGenerationalId = oyIbF7L6XB;
        this.mFuture = oooOoOO;
    }

    public final void run() {
        boolean z;
        try {
            z = ((Boolean) this.mFuture.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            z = true;
        }
        this.mExecutionListener.Wja3o2vx62(this.mWorkGenerationalId, z);
    }
}
