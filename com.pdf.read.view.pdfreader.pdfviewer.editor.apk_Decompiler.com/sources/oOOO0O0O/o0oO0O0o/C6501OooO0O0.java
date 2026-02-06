package oOOO0O0O.o0oo0O0o;

import android.graphics.Rect;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0oo0O0o.OooO0O0  reason: case insensitive filesystem */
public final class C6501OooO0O0 {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final Rect R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final long eyd3OXAZgV;

    public C6501OooO0O0(C0372OooOO0o oooOO0o, int i, int i2) {
        this.HISPj7KHQ7 = oooOO0o.itemView.getWidth();
        this.Wja3o2vx62 = oooOO0o.itemView.getHeight();
        this.eyd3OXAZgV = oooOO0o.getItemId();
        int left = oooOO0o.itemView.getLeft();
        int top = oooOO0o.itemView.getTop();
        this.DxDJysLV5r = i - left;
        this.BsUTWEAMAI = i2 - top;
        Rect rect = new Rect();
        this.R7N8DF4OVS = rect;
        C8368OooOo0o.Oooo000(rect, oooOO0o.itemView);
        C8368OooOo0o.Oooo0O0(oooOO0o);
    }

    public C6501OooO0O0(C6501OooO0O0 oooO0O0, C0372OooOO0o oooOO0o) {
        this.eyd3OXAZgV = oooO0O0.eyd3OXAZgV;
        int width = oooOO0o.itemView.getWidth();
        this.HISPj7KHQ7 = width;
        int height = oooOO0o.itemView.getHeight();
        this.Wja3o2vx62 = height;
        this.R7N8DF4OVS = new Rect(oooO0O0.R7N8DF4OVS);
        C8368OooOo0o.Oooo0O0(oooOO0o);
        float f = (float) width;
        float f2 = f * 0.5f;
        float f3 = (float) height;
        float f4 = 0.5f * f3;
        float f5 = (float) oooO0O0.DxDJysLV5r;
        float f6 = (float) oooO0O0.BsUTWEAMAI;
        float f7 = (f5 - (((float) oooO0O0.HISPj7KHQ7) * 0.5f)) + f2;
        float f8 = (f6 - (((float) oooO0O0.Wja3o2vx62) * 0.5f)) + f4;
        if (f7 >= 0.0f && f7 < f) {
            f2 = f7;
        }
        this.DxDJysLV5r = (int) f2;
        if (f8 >= 0.0f && f8 < f3) {
            f4 = f8;
        }
        this.BsUTWEAMAI = (int) f4;
    }
}
