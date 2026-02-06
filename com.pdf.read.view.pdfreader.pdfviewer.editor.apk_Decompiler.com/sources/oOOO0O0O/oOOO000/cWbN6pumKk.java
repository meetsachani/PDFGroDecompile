package oOOO0O0O.Oooo000;

import androidx.activity.ComponentActivity;
import androidx.activity.DxDJysLV5r;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleController;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.o000Oooo.C1520OooOOOo;
import oOOO0O0O.o000Oooo.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;

public final /* synthetic */ class cWbN6pumKk implements LifecycleEventObserver {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ cWbN6pumKk(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Object obj = this.o0000OOO;
        Object obj2 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ComponentActivity.o0000OO0;
                C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
                C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
                if (event == Lifecycle.Event.ON_CREATE) {
                    ((DxDJysLV5r) obj2).OooO00o(OyIbF7L6XB.HISPj7KHQ7((ComponentActivity) obj));
                    return;
                }
                return;
            case 1:
                LifecycleController.observer$lambda$0((LifecycleController) obj2, (C8395OoooOoO) obj, lifecycleOwner, event);
                return;
            default:
                OooOOOO oooOOOO = (OooOOOO) obj2;
                oooOOOO.getClass();
                if (event == Lifecycle.Event.ON_DESTROY) {
                    oooOOOO.OyIbF7L6XB((C1520OooOOOo) obj);
                    return;
                }
                return;
        }
    }
}
