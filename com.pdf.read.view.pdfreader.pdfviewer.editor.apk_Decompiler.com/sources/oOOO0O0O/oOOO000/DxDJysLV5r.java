package oOOO0O0O.Oooo000;

import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class DxDJysLV5r implements LifecycleEventObserver {
    public final /* synthetic */ ComponentActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ DxDJysLV5r(ComponentActivity componentActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = componentActivity;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Window window;
        View peekDecorView;
        ComponentActivity componentActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ComponentActivity.o0000OO0;
                C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
                C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
                if (event == Lifecycle.Event.ON_STOP && (window = componentActivity.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    return;
                }
                return;
            default:
                ComponentActivity.SJowARcXwM(componentActivity, lifecycleOwner, event);
                return;
        }
    }
}
