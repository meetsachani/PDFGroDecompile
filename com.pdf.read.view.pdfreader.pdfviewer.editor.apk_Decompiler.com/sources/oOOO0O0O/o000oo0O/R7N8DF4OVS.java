package oOOO0O0O.o000oo0O;

import android.view.View;

public final class R7N8DF4OVS extends OyIbF7L6XB {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ R7N8DF4OVS(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final float HISPj7KHQ7(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ((View) obj).getAlpha();
            case 1:
                return ((View) obj).getScaleX();
            case 2:
                return ((View) obj).getScaleY();
            case 3:
                return ((View) obj).getRotation();
            case 4:
                return ((View) obj).getRotationX();
            default:
                return ((View) obj).getRotationY();
        }
    }

    public final void Wja3o2vx62(Object obj, float f) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((View) obj).setAlpha(f);
                return;
            case 1:
                ((View) obj).setScaleX(f);
                return;
            case 2:
                ((View) obj).setScaleY(f);
                return;
            case 3:
                ((View) obj).setRotation(f);
                return;
            case 4:
                ((View) obj).setRotationX(f);
                return;
            default:
                ((View) obj).setRotationY(f);
                return;
        }
    }
}
