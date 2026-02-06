package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.C0347OooO0o0;
import androidx.compose.runtime.OooO0O0;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.oo0o0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooOO0 implements LifecycleEventObserver {
    public final /* synthetic */ OooO0O0 o0000OO;
    public final /* synthetic */ C8365OooOo0 o0000OO0;
    public final /* synthetic */ C0347OooO0o0 o0000OOO;
    public final /* synthetic */ Ref$ObjectRef o0000OOo;
    public final /* synthetic */ View o0000Oo0;

    public OooOO0(C8577R7N8DF4OVS r7n8df4ovs, OooO0O0 oooO0O0, C0347OooO0o0 oooO0o0, Ref$ObjectRef ref$ObjectRef, View view) {
        this.o0000OO0 = r7n8df4ovs;
        this.o0000OO = oooO0O0;
        this.o0000OOO = oooO0o0;
        this.o0000OOo = ref$ObjectRef;
        this.o0000Oo0 = view;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "lifecycleOwner");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        int i = oo0o0Oo.HISPj7KHQ7[event.ordinal()];
        if (i != 1) {
            OooO0O0 oooO0O0 = this.o0000OO;
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.o0000OOO.Oooo0oO();
                    }
                } else if (oooO0O0 != null) {
                    oooO0O0.HISPj7KHQ7();
                }
            } else if (oooO0O0 != null) {
                oooO0O0.eyd3OXAZgV();
            }
        } else {
            HISPj7KHQ7.SJowARcXwM(this.o0000OO0, (C9869SJowARcXwM) null, CoroutineStart.UNDISPATCHED, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.o0000OOo, this.o0000OOO, lifecycleOwner, this, this.o0000Oo0, (C9872eyd3OXAZgV<? super WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1>) null), 1);
        }
    }
}
