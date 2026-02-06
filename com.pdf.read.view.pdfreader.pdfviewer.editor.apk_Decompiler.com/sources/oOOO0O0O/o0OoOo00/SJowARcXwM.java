package oOOO0O0O.o0OOOO00;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.common.collect.ImmutableList;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O00OO.OooO00o;
import oOOO0O0O.o00O00o0.C1974OooOoOO;
import oOOO0O0O.o00O00o0.OooOOO0;
import oOOO0O0O.o00O0OO0.OooOO0;
import oOOO0O0O.o00O0OoO.C2180OooOO0O;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOOo.C4027OooO0Oo;
import oOOO0O0O.o0OOOOo.C4030OooO0oo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class SJowARcXwM {
    public final Object BsUTWEAMAI;
    public final Object DxDJysLV5r;
    public final TextureView HISPj7KHQ7;
    public final Object R7N8DF4OVS;
    public final Object Wja3o2vx62;
    public Object cWbN6pumKk;
    public final Object eyd3OXAZgV;

    public SJowARcXwM(Context context, C4030OooO0oo oooO0oo, ViewGroup viewGroup, Wja3o2vx62 wja3o2vx62, C3979cWbN6pumKk cwbn6pumkk, TextureView textureView, C4017HISPj7KHQ7 hISPj7KHQ7) {
        System.identityHashCode(this);
        this.Wja3o2vx62 = oooO0oo;
        this.eyd3OXAZgV = viewGroup;
        this.HISPj7KHQ7 = textureView;
        this.cWbN6pumKk = hISPj7KHQ7;
        Handler handler = new Handler(Looper.getMainLooper());
        this.DxDJysLV5r = handler;
        ImageView imageView = new ImageView(context);
        this.R7N8DF4OVS = imageView;
        imageView.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setAlpha(0.3f);
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageBitmap(C4027OooO0Oo.o0000OO0);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView2, View.ROTATION, new float[]{0.0f, 360.0f});
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(2000);
        ofFloat.start();
        frameLayout.addView(imageView2, new FrameLayout.LayoutParams(105, 105, 17));
        this.BsUTWEAMAI = frameLayout;
        frameLayout.setVisibility(8);
        if (cwbn6pumkk != null) {
            handler.post(new R7N8DF4OVS(this, 28, wja3o2vx62.OooO0O0(context, cwbn6pumkk), false));
        }
        handler.post(new R7N8DF4OVS(this, 28, textureView, false));
        handler.post(new R7N8DF4OVS(this, 28, imageView, false));
        handler.post(new R7N8DF4OVS(this, 28, frameLayout, false));
    }

    public OyIbF7L6XB HISPj7KHQ7() {
        if (((com.moloco.sdk.internal.publisher.R7N8DF4OVS) this.cWbN6pumKk) != null) {
            OooOOO0 oooOOO0 = new OooOOO0((Context) this.Wja3o2vx62);
            C8253OooO0Oo.OooOOO0(!oooOOO0.OooOOO0);
            OooOO0 oooOO0 = (OooOO0) this.eyd3OXAZgV;
            oooOO0.getClass();
            oooOOO0.DxDJysLV5r = new oOOO0O0O.o00O00o0.OooOO0(oooOO0, 0);
            C8253OooO0Oo.OooOOO0(!oooOOO0.OooOOO0);
            oooOOO0.OooOOO0 = true;
            C1974OooOoOO oooOoOO = new C1974OooOoOO(oooOOO0);
            oooOoOO.oo000o(ImmutableList.of((C1881OooOoo) this.BsUTWEAMAI));
            oooOoOO.o00oO0o(false);
            oooOoOO.o0ooOOo(this.HISPj7KHQ7);
            oOOO0O0O.o0OO.SJowARcXwM sJowARcXwM = (oOOO0O0O.o0OO.SJowARcXwM) this.R7N8DF4OVS;
            return new OyIbF7L6XB(oooOoOO, (SJowARcXwM) this.DxDJysLV5r, sJowARcXwM != null ? (Long) sJowARcXwM.o0000OO : null, (com.moloco.sdk.internal.publisher.R7N8DF4OVS) this.cWbN6pumKk);
        }
        throw new IllegalStateException("PlayerResourceBuilderImpl.registerCallback must be called.");
    }

    public SJowARcXwM(Context context, TextureView textureView, SJowARcXwM sJowARcXwM, C1881OooOoo oooOoo, oOOO0O0O.o0OO.SJowARcXwM sJowARcXwM2) {
        this.cWbN6pumKk = null;
        this.Wja3o2vx62 = context;
        this.eyd3OXAZgV = new OooOO0(new OooO00o(context), new C2180OooOO0O());
        this.HISPj7KHQ7 = textureView;
        this.DxDJysLV5r = sJowARcXwM;
        this.BsUTWEAMAI = oooOoo;
        this.R7N8DF4OVS = sJowARcXwM2;
    }
}
