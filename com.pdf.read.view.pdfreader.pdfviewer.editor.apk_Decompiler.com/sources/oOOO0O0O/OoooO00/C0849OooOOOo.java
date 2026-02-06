package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.DxDJysLV5r;
import androidx.compose.runtime.BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOOOo  reason: case insensitive filesystem */
public final class C0849OooOOOo implements o00000O {
    private C0859OooOoOO animation;
    private C0832DxDJysLV5r animationSpec;
    private Object initialValue;
    private boolean isFinished;
    public final /* synthetic */ DxDJysLV5r o0000OO0;
    private long playTimeNanosOffset;
    private boolean startOnTheNextFrame;
    private Object targetValue;
    private final Oooo0 typeConverter;
    private final C3036Oooo0oO value$delegate;

    public C0849OooOOOo(DxDJysLV5r dxDJysLV5r, Number number, Number number2, Oooo0 oooo0, C0832DxDJysLV5r dxDJysLV5r2) {
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        this.o0000OO0 = dxDJysLV5r;
        this.initialValue = number;
        this.targetValue = number2;
        this.typeConverter = oooo0;
        this.animationSpec = dxDJysLV5r2;
        this.value$delegate = BsUTWEAMAI.cWbN6pumKk(number, C3031Oooo00o.o0000Oo);
        this.animation = new C0859OooOoOO(this.animationSpec, oooo0, this.initialValue, this.targetValue, (C0880OyIbF7L6XB) null);
    }

    public final void BsUTWEAMAI(long j) {
        this.o0000OO0.SJowARcXwM(false);
        if (this.startOnTheNextFrame) {
            this.startOnTheNextFrame = false;
            this.playTimeNanosOffset = j;
        }
        long j2 = j - this.playTimeNanosOffset;
        this.value$delegate.setValue(this.animation.R7N8DF4OVS(j2));
        this.isFinished = this.animation.eyd3OXAZgV(j2);
    }

    public final boolean DxDJysLV5r() {
        return this.isFinished;
    }

    public final void OyIbF7L6XB(Object obj, Object obj2, C0832DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "animationSpec");
        this.initialValue = obj;
        this.targetValue = obj2;
        this.animationSpec = dxDJysLV5r;
        this.animation = new C0859OooOoOO(dxDJysLV5r, this.typeConverter, obj, obj2, (C0880OyIbF7L6XB) null);
        this.o0000OO0.SJowARcXwM(true);
        this.isFinished = false;
        this.startOnTheNextFrame = true;
    }

    public final void R7N8DF4OVS() {
        this.startOnTheNextFrame = true;
    }

    public final Object Wja3o2vx62() {
        return this.initialValue;
    }

    public final void cWbN6pumKk() {
        this.value$delegate.setValue(this.animation.cWbN6pumKk());
        this.startOnTheNextFrame = true;
    }

    public final Object eyd3OXAZgV() {
        return this.targetValue;
    }

    public final Object getValue() {
        return this.value$delegate.getValue();
    }
}
