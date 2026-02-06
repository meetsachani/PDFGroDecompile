package oOOO0O0O.o00o0000;

import android.animation.ObjectAnimator;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

public final class SJowARcXwM extends C2689Oooo0o0 {
    private static final String LOG_TAG = "Fade";
    private static final String PROPNAME_TRANSITION_ALPHA = "android:fade:transitionAlpha";

    public SJowARcXwM(int i) {
        Oooo0o0(i);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r1 = (java.lang.Float) r1.HISPj7KHQ7.get(PROPNAME_TRANSITION_ALPHA);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static float Oooo0oO(oOOO0O0O.o00o0000.C2676OooOo0O r1, float r2) {
        /*
            if (r1 == 0) goto L_0x0012
            java.util.HashMap r1 = r1.HISPj7KHQ7
            java.lang.String r0 = "android:fade:transitionAlpha"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Float r1 = (java.lang.Float) r1
            if (r1 == 0) goto L_0x0012
            float r2 = r1.floatValue()
        L_0x0012:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0000.SJowARcXwM.Oooo0oO(oOOO0O0O.o00o0000.OooOo0O, float):float");
    }

    public final ObjectAnimator Oooo0o(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C2678OooOoO.BsUTWEAMAI(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C2678OooOoO.HISPj7KHQ7, new float[]{f2});
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(view);
        ofFloat.addListener(cwbn6pumkk);
        OooO().HISPj7KHQ7(cwbn6pumkk);
        return ofFloat;
    }

    public final void cWbN6pumKk(C2676OooOo0O oooOo0O) {
        C2689Oooo0o0.Oooo0O0(oooOo0O);
        View view = oooOo0O.Wja3o2vx62;
        Float f = (Float) view.getTag(R.id.transition_pause_alpha);
        if (f == null) {
            f = view.getVisibility() == 0 ? Float.valueOf(C2678OooOoO.Wja3o2vx62(view)) : Float.valueOf(0.0f);
        }
        oooOo0O.HISPj7KHQ7.put(PROPNAME_TRANSITION_ALPHA, f);
    }
}
