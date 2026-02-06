package androidx.datastore.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import oOOO0O0O.o000o0OO.C1608HISPj7KHQ7;
import oOOO0O0O.o000o0OO.C1614OooO0oO;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;
import oOOO0O0O.oO0oOooo.C8530SJowARcXwM;
import oOOO0O0O.oO0oOooo.C8532cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO00o {
    /* access modifiers changed from: private */
    public final Function2<Object, C9872eyd3OXAZgV<? super Unit>, Object> consumeMessage;
    /* access modifiers changed from: private */
    public final C8515BsUTWEAMAI messageQueue = C4651Wja3o2vx62.HISPj7KHQ7(Integer.MAX_VALUE, 6, (BufferOverflow) null);
    /* access modifiers changed from: private */
    public final C1608HISPj7KHQ7 remainingMessages = new C1608HISPj7KHQ7();
    /* access modifiers changed from: private */
    public final C8365OooOo0 scope;

    public OooO00o(C8365OooOo0 oooOo0, Function1 function1, Function2 function2, Function2 function22) {
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        C8255OooO0o0.OooOOO0(function2, "onUndeliveredElement");
        this.scope = oooOo0;
        this.consumeMessage = function22;
        C8395OoooOoO ooooOoO = (C8395OoooOoO) oooOo0.getCoroutineContext().get(C8362OooOOo0.o0000OO);
        if (ooooOoO != null) {
            ooooOoO.Oooo000(new SimpleActor$1(function1, this, function2));
        }
    }

    public final void BsUTWEAMAI(C1614OooO0oO oooO0oO) {
        Object SJowARcXwM = this.messageQueue.SJowARcXwM(oooO0oO);
        if (SJowARcXwM instanceof C8532cWbN6pumKk) {
            Throwable Wja3o2vx62 = C8528OyIbF7L6XB.Wja3o2vx62((C8530SJowARcXwM) SJowARcXwM);
            if (Wja3o2vx62 == null) {
                Wja3o2vx62 = new ClosedSendChannelException("Channel was closed normally");
            }
            throw Wja3o2vx62;
        } else if (!(!(SJowARcXwM instanceof C8530SJowARcXwM))) {
            throw new IllegalStateException("Check failed.".toString());
        } else if (this.remainingMessages.eyd3OXAZgV() == 0) {
            HISPj7KHQ7.SJowARcXwM(this.scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new SimpleActor$offer$2(this, (C9872eyd3OXAZgV<? super SimpleActor$offer$2>) null), 3);
        }
    }
}
