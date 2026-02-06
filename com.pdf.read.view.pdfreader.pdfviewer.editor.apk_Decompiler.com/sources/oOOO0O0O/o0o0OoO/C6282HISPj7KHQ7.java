package oOOO0O0O.o0o0OOO;

import android.content.res.TypedArray;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0o0OOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6282HISPj7KHQ7 extends C0501eyd3OXAZgV {
    public final /* synthetic */ int o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6282HISPj7KHQ7(int i) {
        super(7);
        this.o0000OOO = i;
        switch (i) {
            case 1:
                super(7);
                return;
            default:
                ((C6283Wja3o2vx62) this.o0000OO).OooO0oO = true;
                return;
        }
    }

    public final C0501eyd3OXAZgV OooO() {
        int i = this.o0000OOO;
        return this;
    }

    public C0501eyd3OXAZgV OooO0O0(TypedArray typedArray) {
        switch (this.o0000OOO) {
            case 1:
                super.OooO0O0(typedArray);
                boolean hasValue = typedArray.hasValue(2);
                C6283Wja3o2vx62 wja3o2vx62 = (C6283Wja3o2vx62) this.o0000OO;
                if (hasValue) {
                    wja3o2vx62.BsUTWEAMAI = (typedArray.getColor(2, wja3o2vx62.BsUTWEAMAI) & 16777215) | (wja3o2vx62.BsUTWEAMAI & -16777216);
                }
                if (typedArray.hasValue(12)) {
                    wja3o2vx62.DxDJysLV5r = typedArray.getColor(12, wja3o2vx62.DxDJysLV5r);
                }
                return this;
            default:
                return super.OooO0O0(typedArray);
        }
    }
}
