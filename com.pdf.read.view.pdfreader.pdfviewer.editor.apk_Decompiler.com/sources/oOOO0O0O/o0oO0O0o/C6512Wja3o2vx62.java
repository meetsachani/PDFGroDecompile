package oOOO0O0O.o0oo0O0o;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o00OoO.C2432OooooO0;

/* renamed from: oOOO0O0O.o0oo0O0o.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6512Wja3o2vx62 extends C2432OooooO0 {
    private static final int RETURN_TO_DEFAULT_POS_ANIMATE_THRESHOLD_DP = 2;
    private static final int RETURN_TO_DEFAULT_POS_ANIMATE_THRESHOLD_MSEC = 20;
    public final RecyclerView HISPj7KHQ7;
    public C0372OooOO0o Wja3o2vx62;
    private final int mReturnToDefaultPositionAnimateThreshold;
    private int mReturnToDefaultPositionDuration = 200;
    private Interpolator mReturnToDefaultPositionInterpolator;

    public C6512Wja3o2vx62(RecyclerView recyclerView, C0372OooOO0o oooOO0o) {
        this.HISPj7KHQ7 = recyclerView;
        this.Wja3o2vx62 = oooOO0o;
        this.mReturnToDefaultPositionAnimateThreshold = (int) ((recyclerView.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
    }

    public final void R7N8DF4OVS(View view, float f, float f2, float f3, float f4) {
        int i = C1550OoooOo0.HISPj7KHQ7;
        float cWbN6pumKk = C1545OoooO00.cWbN6pumKk(view);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int width = view.getWidth() / 2;
        int height = view.getHeight() / 2;
        float abs = width > 0 ? Math.abs(translationX / ((float) width)) : 0.0f;
        float abs2 = height > 0 ? Math.abs(translationY / ((float) height)) : 0.0f;
        int min = (int) (((float) this.mReturnToDefaultPositionDuration) * Math.min(Math.max(Math.max(Math.max(Math.max(Math.max(0.0f, abs), abs2), Math.abs(Math.max(f, f2) - 1.0f)), Math.abs(0.033333335f * f3)), Math.abs(f4 - 1.0f)), 1.0f));
        if (min > 20) {
            C1552OoooOoo Wja3o2vx622 = C1550OoooOo0.Wja3o2vx62(view);
            view.setScaleX(f);
            view.setScaleY(f2);
            view.setRotation(f3);
            view.setAlpha(f4);
            C1545OoooO00.OooO0o(view, cWbN6pumKk + 1.0f);
            Wja3o2vx622.Wja3o2vx62();
            Wja3o2vx622.cWbN6pumKk((long) min);
            Wja3o2vx622.SJowARcXwM(this.mReturnToDefaultPositionInterpolator);
            Wja3o2vx622.OooO0Oo(0.0f);
            Wja3o2vx622.OooO0o0(0.0f);
            Wja3o2vx622.OooO0o(cWbN6pumKk);
            Wja3o2vx622.HISPj7KHQ7(1.0f);
            Wja3o2vx622.DxDJysLV5r();
            Wja3o2vx622.BsUTWEAMAI();
            Wja3o2vx622.R7N8DF4OVS();
            Wja3o2vx622.OyIbF7L6XB(new C6499HISPj7KHQ7(cWbN6pumKk));
            Wja3o2vx622.OooO0OO();
            return;
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        C1545OoooO00.OooO0o(view, cWbN6pumKk);
        view.setAlpha(1.0f);
        view.setRotation(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    public final void SJowARcXwM(Interpolator interpolator) {
        this.mReturnToDefaultPositionInterpolator = interpolator;
    }

    public final void cWbN6pumKk(int i) {
        this.mReturnToDefaultPositionDuration = i;
    }
}
