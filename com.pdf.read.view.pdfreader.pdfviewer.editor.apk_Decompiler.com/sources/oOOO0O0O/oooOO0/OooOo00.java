package oOOO0O0O.OooOO0;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;

public final class OooOo00 implements Transition.TransitionListener {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ View Wja3o2vx62;
    public final /* synthetic */ ArrayList eyd3OXAZgV;

    public /* synthetic */ OooOo00(View view, ArrayList arrayList, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = view;
        this.eyd3OXAZgV = arrayList;
    }

    private final void BsUTWEAMAI(Transition transition) {
    }

    private final void DxDJysLV5r(Transition transition) {
    }

    private final void HISPj7KHQ7(Transition transition) {
    }

    private final void R7N8DF4OVS(Transition transition) {
    }

    private final void Wja3o2vx62(Transition transition) {
    }

    private final void cWbN6pumKk(Transition transition) {
    }

    private final void eyd3OXAZgV(Transition transition) {
    }

    public final void onTransitionCancel(Transition transition) {
        int i = this.HISPj7KHQ7;
    }

    public final void onTransitionEnd(Transition transition) {
        switch (this.HISPj7KHQ7) {
            case 0:
                transition.removeListener(this);
                this.Wja3o2vx62.setVisibility(8);
                ArrayList arrayList = this.eyd3OXAZgV;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((View) arrayList.get(i)).setVisibility(0);
                }
                return;
            default:
                transition.removeListener(this);
                this.Wja3o2vx62.setVisibility(8);
                ArrayList arrayList2 = this.eyd3OXAZgV;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((View) arrayList2.get(i2)).setVisibility(0);
                }
                return;
        }
    }

    public final void onTransitionPause(Transition transition) {
        int i = this.HISPj7KHQ7;
    }

    public final void onTransitionResume(Transition transition) {
        int i = this.HISPj7KHQ7;
    }

    public final void onTransitionStart(Transition transition) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return;
            default:
                transition.removeListener(this);
                transition.addListener(this);
                return;
        }
    }
}
