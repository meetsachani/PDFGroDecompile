package oOOO0O0O.o0OOOOo;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.five_corp.ad.HISPj7KHQ7;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import oOOO0O0O.o00O000.Oooo000;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0o0.C3976R7N8DF4OVS;
import oOOO0O0O.o0OO0ooo.C4009HISPj7KHQ7;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOOo.OooO0o0  reason: case insensitive filesystem */
public final class C4028OooO0o0 extends C4029OooO0oO {
    public ImageView o0000o;
    public final Wja3o2vx62 o0000o0O;
    public C4009HISPj7KHQ7 o0000o0o;
    public final C3976R7N8DF4OVS o0000oO0;
    public final C3976R7N8DF4OVS o0000oOO;

    public C4028OooO0o0(Context context, DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7, C4017HISPj7KHQ7 hISPj7KHQ72) {
        super(context, dxDJysLV5r, hISPj7KHQ7, hISPj7KHQ72);
        this.o0000o0O = dxDJysLV5r.cWbN6pumKk;
        Oooo000 oooo000 = dxDJysLV5r.HISPj7KHQ7.OooOOoo;
        if (oooo000 != null && oooo000.o0000OO0 == 2) {
            C3976R7N8DF4OVS r7n8df4ovs = new C3976R7N8DF4OVS(getContext());
            this.o0000oO0 = r7n8df4ovs;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 48;
            r7n8df4ovs.setLayoutParams(layoutParams);
            r7n8df4ovs.setGravity(17);
            r7n8df4ovs.setTextColor(-16777216);
            r7n8df4ovs.setAutoSizeTextTypeWithDefaults(1);
            addView(r7n8df4ovs);
            C3976R7N8DF4OVS r7n8df4ovs2 = new C3976R7N8DF4OVS(getContext());
            this.o0000oOO = r7n8df4ovs2;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 80;
            r7n8df4ovs2.setLayoutParams(layoutParams2);
            r7n8df4ovs2.setGravity(17);
            r7n8df4ovs.setTextColor(-16777216);
            r7n8df4ovs2.setAutoSizeTextTypeWithDefaults(1);
            addView(r7n8df4ovs2);
        }
    }

    public final void BsUTWEAMAI() {
    }

    public final void DxDJysLV5r() {
        if (this.o0000o0o == null) {
            C4009HISPj7KHQ7 hISPj7KHQ7 = new C4009HISPj7KHQ7(1, this);
            this.o0000o0o = hISPj7KHQ7;
            this.o0000o0O.OooO0Oo(this.o0000OO.HISPj7KHQ7.OyIbF7L6XB, hISPj7KHQ7);
        }
    }

    public final void HISPj7KHQ7(oOOO0O0O.o0OO0oO0.HISPj7KHQ7 hISPj7KHQ7) {
        double floor = Math.floor(hISPj7KHQ7.HISPj7KHQ7 * 100.0d) / 100.0d;
        double floor2 = Math.floor(hISPj7KHQ7.Wja3o2vx62 * 100.0d) / 100.0d;
        C3976R7N8DF4OVS r7n8df4ovs = this.o0000oO0;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.setText(String.format("MA: %.2f, AC: %.2f", new Object[]{Double.valueOf(floor), Double.valueOf(floor2)}));
        }
        C3976R7N8DF4OVS r7n8df4ovs2 = this.o0000oOO;
        if (r7n8df4ovs2 != null) {
            r7n8df4ovs2.setText(String.format("MA: %.2f, AC: %.2f", new Object[]{Double.valueOf(floor), Double.valueOf(floor2)}));
        }
    }

    public final void R7N8DF4OVS() {
    }

    public final void Wja3o2vx62(boolean z) {
    }

    public final void cWbN6pumKk() {
    }

    public final boolean eyd3OXAZgV() {
        return false;
    }

    public final int getCurrentPositionMs() {
        return 0;
    }
}
