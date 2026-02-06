package oOOO0O0O.o000ooo0;

import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import androidx.fragment.app.DxDJysLV5r;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.R7N8DF4OVS;
import com.facebook.bolts.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000ooo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1826DxDJysLV5r implements Animation.AnimationListener {
    public final /* synthetic */ R7N8DF4OVS o0000OO;
    public final /* synthetic */ Oooo0 o0000OO0;
    public final /* synthetic */ View o0000OOO;
    public final /* synthetic */ DxDJysLV5r o0000OOo;

    public C1826DxDJysLV5r(Oooo0 oooo0, R7N8DF4OVS r7n8df4ovs, View view, DxDJysLV5r dxDJysLV5r) {
        this.o0000OO0 = oooo0;
        this.o0000OO = r7n8df4ovs;
        this.o0000OOO = view;
        this.o0000OOo = dxDJysLV5r;
    }

    public final void onAnimationEnd(Animation animation) {
        C8255OooO0o0.OooOOO0(animation, "animation");
        R7N8DF4OVS r7n8df4ovs = this.o0000OO;
        r7n8df4ovs.OooO0o0().post(new SJowARcXwM(r7n8df4ovs, 7, this.o0000OOO, this.o0000OOo));
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.o0000OO0 + " has ended.");
        }
    }

    public final void onAnimationRepeat(Animation animation) {
        C8255OooO0o0.OooOOO0(animation, "animation");
    }

    public final void onAnimationStart(Animation animation) {
        C8255OooO0o0.OooOOO0(animation, "animation");
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.o0000OO0 + " has reached onAnimationStart.");
        }
    }
}
