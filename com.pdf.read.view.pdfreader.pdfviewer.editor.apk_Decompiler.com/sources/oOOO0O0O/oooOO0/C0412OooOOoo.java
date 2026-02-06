package oOOO0O0O.OooOO0;

import android.graphics.Rect;
import android.transition.Transition;

/* renamed from: oOOO0O0O.OooOO0.OooOOoo  reason: case insensitive filesystem */
public final class C0412OooOOoo extends Transition.EpicenterCallback {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Rect Wja3o2vx62;

    public /* synthetic */ C0412OooOOoo(int i, Rect rect) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = rect;
    }

    public final Rect onGetEpicenter(Transition transition) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return this.Wja3o2vx62;
            case 1:
                Rect rect = this.Wja3o2vx62;
                if (rect == null || rect.isEmpty()) {
                    return null;
                }
                return rect;
            case 2:
                return this.Wja3o2vx62;
            default:
                Rect rect2 = this.Wja3o2vx62;
                if (rect2 == null || rect2.isEmpty()) {
                    return null;
                }
                return rect2;
        }
    }
}
