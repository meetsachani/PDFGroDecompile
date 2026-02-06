package oOOO0O0O.o0OoOo;

/* renamed from: oOOO0O0O.o0OoOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5096Wja3o2vx62 implements Runnable {
    public final /* synthetic */ C5084DxDJysLV5r o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5096Wja3o2vx62(C5084DxDJysLV5r dxDJysLV5r, int i) {
        this.o0000OO0 = i;
        this.o0000OO = dxDJysLV5r;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.R7N8DF4OVS();
                return;
            default:
                C5084DxDJysLV5r dxDJysLV5r = this.o0000OO;
                ((C5093OyIbF7L6XB) dxDJysLV5r.getCurrentDrawable()).OyIbF7L6XB(false, false, true);
                if ((dxDJysLV5r.getProgressDrawable() == null || !dxDJysLV5r.getProgressDrawable().isVisible()) && (dxDJysLV5r.getIndeterminateDrawable() == null || !dxDJysLV5r.getIndeterminateDrawable().isVisible())) {
                    dxDJysLV5r.setVisibility(4);
                }
                dxDJysLV5r.lastShowStartTime = -1;
                return;
        }
    }
}
