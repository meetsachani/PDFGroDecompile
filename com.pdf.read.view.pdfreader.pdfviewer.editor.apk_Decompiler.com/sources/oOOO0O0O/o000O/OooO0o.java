package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

public final class OooO0o {
    public float DxDJysLV5r;
    public int HISPj7KHQ7;
    public int Wja3o2vx62;
    public float eyd3OXAZgV;

    public final void HISPj7KHQ7(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.cWbN6pumKk);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.eyd3OXAZgV = obtainStyledAttributes.getFloat(index, this.eyd3OXAZgV);
            } else if (index == 0) {
                this.HISPj7KHQ7 = obtainStyledAttributes.getInt(index, this.HISPj7KHQ7);
                this.HISPj7KHQ7 = C1403OooO0oo.VISIBILITY_FLAGS[this.HISPj7KHQ7];
            } else if (index == 4) {
                this.Wja3o2vx62 = obtainStyledAttributes.getInt(index, this.Wja3o2vx62);
            } else if (index == 3) {
                this.DxDJysLV5r = obtainStyledAttributes.getFloat(index, this.DxDJysLV5r);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
