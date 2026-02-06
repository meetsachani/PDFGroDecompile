package oOOO0O0O.o0OOOOo;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.five_corp.ad.internal.layouter.k;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OO0ooo.C4012Wja3o2vx62;
import oOOO0O0O.o0OOO0oO.DxDJysLV5r;

/* renamed from: oOOO0O0O.o0OOOOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4031OyIbF7L6XB extends FrameLayout implements k {
    public final C4012Wja3o2vx62 o0000OO0;

    public C4031OyIbF7L6XB(Context context, Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        super(context);
        C4012Wja3o2vx62 OooO0O0 = wja3o2vx62.OooO0O0(context, (C3979cWbN6pumKk) wja3o2vx622.o0000OOO);
        C4012Wja3o2vx62 OooO0O02 = wja3o2vx62.OooO0O0(context, (C3979cWbN6pumKk) wja3o2vx622.o0000OO);
        this.o0000OO0 = OooO0O02;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        OooO0O0.setScaleType(scaleType);
        OooO0O02.setScaleType(scaleType);
        addView(OooO0O0, new FrameLayout.LayoutParams(-1, -1));
        addView(OooO0O02, new FrameLayout.LayoutParams(0, -1));
    }

    public final void a(DxDJysLV5r dxDJysLV5r) {
        C4012Wja3o2vx62 wja3o2vx62 = this.o0000OO0;
        ViewGroup.LayoutParams layoutParams = wja3o2vx62.getLayoutParams();
        layoutParams.width = (int) (((float) getWidth()) * dxDJysLV5r.DxDJysLV5r);
        wja3o2vx62.setLayoutParams(layoutParams);
    }
}
