package oOOO0O0O.oO0OOoO0;

import android.content.res.TypedArray;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0OOoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7881HISPj7KHQ7 extends C0501eyd3OXAZgV {
    public final /* synthetic */ int o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7881HISPj7KHQ7(int i) {
        super(8);
        this.o0000OOO = i;
        switch (i) {
            case 1:
                super(8);
                return;
            default:
                ((C7882Wja3o2vx62) this.o0000OO).OooO0oO = true;
                return;
        }
    }

    public C0501eyd3OXAZgV OooO0OO(TypedArray typedArray) {
        switch (this.o0000OOO) {
            case 1:
                super.OooO0OO(typedArray);
                boolean hasValue = typedArray.hasValue(2);
                C7882Wja3o2vx62 wja3o2vx62 = (C7882Wja3o2vx62) this.o0000OO;
                if (hasValue) {
                    wja3o2vx62.BsUTWEAMAI = (typedArray.getColor(2, wja3o2vx62.BsUTWEAMAI) & 16777215) | (wja3o2vx62.BsUTWEAMAI & -16777216);
                }
                if (typedArray.hasValue(12)) {
                    wja3o2vx62.DxDJysLV5r = typedArray.getColor(12, wja3o2vx62.DxDJysLV5r);
                }
                return this;
            default:
                return super.OooO0OO(typedArray);
        }
    }

    public final C0501eyd3OXAZgV OooOO0() {
        int i = this.o0000OOO;
        return this;
    }
}
