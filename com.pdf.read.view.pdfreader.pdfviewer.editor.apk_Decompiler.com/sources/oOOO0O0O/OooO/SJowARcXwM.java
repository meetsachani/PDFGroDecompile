package oOOO0O0O.OooO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.balysv.materialripple.MaterialRippleLayout;
import com.grow.pdfpro.ui.activities.ReorderPhotoActivity;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1553Ooooo00;
import oOOO0O0O.o000Oooo.C1558Oooooo;
import oOOO0O0O.o000Oooo.C1574ooOO;
import oOOO0O0O.o00o0000.OooOOO;
import oOOO0O0O.o0oOoOOo.C6377DxDJysLV5r;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6392BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM extends AnimatorListenerAdapter {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ SJowARcXwM(int i, KeyEvent.Callback callback, Object obj) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = callback;
    }

    public void onAnimationCancel(Animator animator) {
        switch (this.o0000OO0) {
            case 2:
                ((oOOO0O0O.OooOo0O.SJowARcXwM) this.o0000OO).Wja3o2vx62((View) this.o0000OOO);
                return;
            case 3:
                ((C1553Ooooo00) this.o0000OO).Wja3o2vx62();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                ((Oooo0) this.o0000OO).Wja3o2vx62((View) this.o0000OOO);
                return;
            case 1:
                ((C0450Wja3o2vx62) this.o0000OO).remove(animator);
                ((C0387OooOoO) this.o0000OOO).o0000Oo.remove(animator);
                return;
            case 2:
                ((oOOO0O0O.OooOo0O.SJowARcXwM) this.o0000OO).eyd3OXAZgV();
                return;
            case 3:
                ((C1553Ooooo00) this.o0000OO).eyd3OXAZgV((View) this.o0000OOO);
                return;
            case 4:
                C1574ooOO oooo = (C1574ooOO) this.o0000OO;
                oooo.DxDJysLV5r(1.0f);
                C1558Oooooo.R7N8DF4OVS((View) this.o0000OOO, oooo);
                return;
            case 5:
                ((C0798eyd3OXAZgV) this.o0000OO).remove(animator);
                ((OooOOO) this.o0000OOO).o0000Oo0.remove(animator);
                return;
            case 6:
                MaterialRippleLayout materialRippleLayout = (MaterialRippleLayout) this.o0000OOO;
                if (!materialRippleLayout.ripplePersistent) {
                    materialRippleLayout.setRadius(0.0f);
                    materialRippleLayout.setRippleAlpha(Integer.valueOf(materialRippleLayout.rippleAlpha));
                }
                Runnable runnable = (Runnable) this.o0000OO;
                if (runnable != null && materialRippleLayout.rippleDelayClick) {
                    runnable.run();
                }
                materialRippleLayout.childView.setPressed(false);
                return;
            case 7:
                DrawerLayout drawerLayout = (DrawerLayout) this.o0000OO;
                drawerLayout.DxDJysLV5r((View) this.o0000OOO, false);
                drawerLayout.setScrimColor(-1728053248);
                return;
            default:
                C8255OooO0o0.OooOOO0(animator, "animation");
                super.onAnimationEnd(animator);
                ((C6392BsUTWEAMAI) this.o0000OO).cWbN6pumKk.setVisibility(8);
                ReorderPhotoActivity reorderPhotoActivity = (ReorderPhotoActivity) this.o0000OOO;
                C8255OooO0o0.OooOOO0(reorderPhotoActivity, "context");
                if (C6377DxDJysLV5r.instance == null) {
                    C6377DxDJysLV5r.instance = new C6377DxDJysLV5r(reorderPhotoActivity);
                }
                C6377DxDJysLV5r HISPj7KHQ7 = C6377DxDJysLV5r.instance;
                C8255OooO0o0.OooOO0(HISPj7KHQ7);
                HISPj7KHQ7.BsUTWEAMAI(C6378HISPj7KHQ7.BsUTWEAMAI());
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 1:
                ((C0387OooOoO) this.o0000OOO).o0000Oo.add(animator);
                return;
            case 2:
                ((oOOO0O0O.OooOo0O.SJowARcXwM) this.o0000OO).HISPj7KHQ7();
                return;
            case 3:
                ((C1553Ooooo00) this.o0000OO).HISPj7KHQ7();
                return;
            case 5:
                ((OooOOO) this.o0000OOO).o0000Oo0.add(animator);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public /* synthetic */ SJowARcXwM(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = obj2;
    }
}
