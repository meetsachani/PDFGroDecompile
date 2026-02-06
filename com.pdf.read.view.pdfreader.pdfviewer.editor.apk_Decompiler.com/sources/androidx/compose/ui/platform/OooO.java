package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.compose.runtime.C0347OooO0o0;
import androidx.compose.runtime.OooO0O0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.OoooO00.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0OO;
import oOOO0O0O.o0000Oo0.C1249OoooO0;
import oOOO0O0O.o0000Oo0.C1271o0ooOoO;
import oOOO0O0O.o0000Oo0.o0OO00O;
import oOOO0O0O.o0000Oo0.o0OOO0o;
import oOOO0O0O.o0000Oo0.o0Oo0oo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO.C8341HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8390OoooO0O;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class OooO {
    private static final AtomicReference<o0Oo0oo> factory = new AtomicReference<>(o0OOO0o.HISPj7KHQ7());

    static {
        o0Oo0oo.HISPj7KHQ7.getClass();
    }

    public static C0347OooO0o0 HISPj7KHQ7(View view) {
        C9869SJowARcXwM sJowARcXwM;
        OooO0O0 oooO0O0;
        C9869SJowARcXwM sJowARcXwM2;
        ((C1271o0ooOoO) factory.get()).getClass();
        int i = OooOO0O.HISPj7KHQ7;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        C8255OooO0o0.OooOOO0(emptyCoroutineContext, "coroutineContext");
        C9868R7N8DF4OVS r7n8df4ovs = emptyCoroutineContext.get(C9864DxDJysLV5r.o0000OO0);
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000OO;
        if (r7n8df4ovs == null || emptyCoroutineContext.get(oooo00o) == null) {
            int i2 = cWbN6pumKk.o0000OO0;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                sJowARcXwM2 = (C9869SJowARcXwM) cWbN6pumKk.Main$delegate.getValue();
            } else {
                sJowARcXwM2 = (C9869SJowARcXwM) cWbN6pumKk.currentThread.get();
                if (sJowARcXwM2 == null) {
                    throw new IllegalStateException("no AndroidUiDispatcher for this thread".toString());
                }
            }
            sJowARcXwM = sJowARcXwM2.plus(emptyCoroutineContext);
        } else {
            sJowARcXwM = emptyCoroutineContext;
        }
        Oooo0 oooo0 = (Oooo0) sJowARcXwM.get(oooo00o);
        if (oooo0 != null) {
            OooO0O0 oooO0O02 = new OooO0O0(oooo0);
            oooO0O02.HISPj7KHQ7();
            oooO0O0 = oooO0O02;
        } else {
            oooO0O0 = null;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        T t = (C1249OoooO0) sJowARcXwM.get(OooO0OO.o0000OO0);
        if (t == null) {
            t = new C1249OoooO0();
            ref$ObjectRef.element = t;
        }
        if (oooO0O0 != null) {
            emptyCoroutineContext = oooO0O0;
        }
        C9869SJowARcXwM plus = sJowARcXwM.plus(emptyCoroutineContext).plus(t);
        C0347OooO0o0 oooO0o0 = new C0347OooO0o0(plus);
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(plus);
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(view);
        Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
        if (lifecycle != null) {
            view.addOnAttachStateChangeListener(new o0OO00O(view, oooO0o0));
            lifecycle.addObserver(new OooOO0(HISPj7KHQ7, oooO0O0, oooO0o0, ref$ObjectRef, view));
            view.setTag(R.id.androidx_compose_ui_view_composition_context, oooO0o0);
            C8390OoooO0O ooooO0O = C8390OoooO0O.o0000OO0;
            Handler handler = view.getHandler();
            C8255OooO0o0.OooOO0o(handler, "rootView.handler");
            int i3 = C8341HISPj7KHQ7.HISPj7KHQ7;
            view.addOnAttachStateChangeListener(new DxDJysLV5r(HISPj7KHQ7.SJowARcXwM(ooooO0O, new kotlinx.coroutines.android.HISPj7KHQ7(handler, "windowRecomposer cleanup", false).o000oOoO(), (CoroutineStart) null, new WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(oooO0o0, view, (C9872eyd3OXAZgV<? super WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1>) null), 2), 3));
            return oooO0o0;
        }
        throw new IllegalStateException(("ViewTreeLifecycleOwner not found from " + view).toString());
    }
}
