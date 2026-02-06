package oOOO0O0O.oO0oO0;

/* renamed from: oOOO0O0O.oO0oO0.OooOoo0  reason: case insensitive filesystem */
public final class C8193OooOoo0 extends C8195Wja3o2vx62 {
    private int count;
    private int index;
    public final /* synthetic */ C8192OooOoo o0000OO0;

    public C8193OooOoo0(C8192OooOoo oooOoo) {
        this.o0000OO0 = oooOoo;
        this.count = oooOoo.size();
        this.index = oooOoo.startIndex;
    }

    public final void HISPj7KHQ7() {
        if (this.count == 0) {
            DxDJysLV5r();
            return;
        }
        C8192OooOoo oooOoo = this.o0000OO0;
        BsUTWEAMAI(oooOoo.buffer[this.index]);
        this.index = (this.index + 1) % oooOoo.capacity;
        this.count--;
    }
}
