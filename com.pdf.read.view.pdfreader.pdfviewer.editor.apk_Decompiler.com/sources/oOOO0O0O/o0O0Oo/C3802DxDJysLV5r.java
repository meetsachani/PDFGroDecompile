package oOOO0O0O.o0O0Oo;

import com.bytedance.sdk.openadsdk.core.eAq.EM.Eq;

/* renamed from: oOOO0O0O.o0O0Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3802DxDJysLV5r implements Runnable {
    private boolean Eq;
    public final /* synthetic */ C3801BsUTWEAMAI o0000OO0;
    private long vDE;

    public C3802DxDJysLV5r(Eq eq) {
        this.o0000OO0 = eq;
    }

    public final void HISPj7KHQ7() {
        this.Eq = true;
    }

    public final void Wja3o2vx62(long j) {
        this.vDE = j;
    }

    public final void run() {
        C3801BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        if (bsUTWEAMAI.nO != null) {
            try {
                if (!this.Eq) {
                    long unused = bsUTWEAMAI.sWS = Math.max(this.vDE, ((C3809OooO0oO) bsUTWEAMAI.nO).OooOo());
                }
                long unused2 = bsUTWEAMAI.sWS;
            } catch (Throwable th) {
                th.toString();
            }
        }
        if (bsUTWEAMAI.YWK != null) {
            bsUTWEAMAI.YWK.sendEmptyMessageDelayed(100, 0);
        }
    }
}
