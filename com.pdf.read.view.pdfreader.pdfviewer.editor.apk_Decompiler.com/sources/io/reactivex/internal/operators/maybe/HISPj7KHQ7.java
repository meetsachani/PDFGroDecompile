package io.reactivex.internal.operators.maybe;

import com.facebook.login.BsUTWEAMAI;
import com.google.android.gms.tasks.Task;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import java.util.concurrent.Executor;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;

public final class HISPj7KHQ7 extends C7798OyIbF7L6XB {
    public final BsUTWEAMAI o0000OO0;

    public HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI) {
        this.o0000OO0 = bsUTWEAMAI;
    }

    public final void eyd3OXAZgV(C7783OooO0O0 oooO0O0) {
        MaybeCreate$Emitter maybeCreate$Emitter = new MaybeCreate$Emitter(oooO0O0);
        oooO0O0.onSubscribe(maybeCreate$Emitter);
        try {
            BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
            InAppMessageStreamManager.lambda$taskToMaybe$30((Task) bsUTWEAMAI.o0000OO, (Executor) bsUTWEAMAI.o0000OOO, maybeCreate$Emitter);
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            maybeCreate$Emitter.onError(th);
        }
    }
}
