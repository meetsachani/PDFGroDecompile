package oOOO0O0O.o00OoO;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.five_corp.ad.internal.n;
import java.util.List;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0o0o.C3990DxDJysLV5r;
import oOOO0O0O.o0OOO0oO.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00OoO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2440R7N8DF4OVS implements Runnable {
    public int o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;

    public C2440R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, C3990DxDJysLV5r dxDJysLV5r, FrameLayout frameLayout) {
        this.o0000Oo = wja3o2vx62;
        this.o0000OOo = dxDJysLV5r;
        this.o0000Oo0 = frameLayout;
        this.o0000OOO = new ImageView[dxDJysLV5r.Wja3o2vx62.size()];
        this.o0000OO = 0;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((C2439OyIbF7L6XB) this.o0000Oo).Wja3o2vx62.execute(new R7N8DF4OVS(this, 4, C2400OooOo0O.HISPj7KHQ7(new C2375BsUTWEAMAI(this)), false));
                return;
            default:
                ImageView[] imageViewArr = (ImageView[]) this.o0000OOO;
                FrameLayout frameLayout = (FrameLayout) this.o0000Oo0;
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.o0000Oo;
                try {
                    ImageView imageView = imageViewArr[this.o0000OO];
                    C3990DxDJysLV5r dxDJysLV5r = (C3990DxDJysLV5r) this.o0000OOo;
                    if (imageView == null) {
                        int size = dxDJysLV5r.Wja3o2vx62.size();
                        int i = this.o0000OO;
                        if (size > i) {
                            imageViewArr[this.o0000OO] = wja3o2vx62.OooO0O0.cWbN6pumKk.OooO0O0(wja3o2vx62.Wja3o2vx62, (C3979cWbN6pumKk) dxDJysLV5r.Wja3o2vx62.get(i));
                        }
                    }
                    for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
                        oOOO0O0O.oOOO0OO0.Wja3o2vx62.cWbN6pumKk(frameLayout.getChildAt(i2));
                    }
                    frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                    int i3 = this.o0000OO + 1;
                    this.o0000OO = i3;
                    if (i3 >= dxDJysLV5r.Wja3o2vx62.size() && dxDJysLV5r.HISPj7KHQ7) {
                        this.o0000OO = 0;
                    }
                    if (this.o0000OO < dxDJysLV5r.Wja3o2vx62.size()) {
                        wja3o2vx62.eyd3OXAZgV.postDelayed(this, (long) dxDJysLV5r.eyd3OXAZgV);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    wja3o2vx62.SJowARcXwM.a(new cWbN6pumKk(n.RESIZABLE_CUSTOM_LAYOUT_CREATE_ANIMATED_IMAGE, (String) null, e));
                    return;
                }
        }
    }

    public C2440R7N8DF4OVS(C2439OyIbF7L6XB oyIbF7L6XB, List list, List list2, int i) {
        this.o0000Oo = oyIbF7L6XB;
        this.o0000OOO = list;
        this.o0000OOo = list2;
        this.o0000OO = i;
        this.o0000Oo0 = null;
    }
}
