package androidx.datastore.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;

final class SimpleActor$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Function1<Throwable, Unit> $onComplete;
    final /* synthetic */ Function2<Object, Throwable, Unit> $onUndeliveredElement;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SimpleActor$1(Function1<? super Throwable, Unit> function1, OooO00o oooO00o, Function2<Object, ? super Throwable, Unit> function2) {
        super(1);
        this.$onComplete = function1;
        this.this$0 = oooO00o;
        this.$onUndeliveredElement = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Unit unit;
        this.$onComplete.invoke(th);
        this.this$0.messageQueue.BsUTWEAMAI(th);
        do {
            Object eyd3OXAZgV = C8528OyIbF7L6XB.eyd3OXAZgV(this.this$0.messageQueue.OooO());
            if (eyd3OXAZgV != null) {
                this.$onUndeliveredElement.invoke(eyd3OXAZgV, th);
                unit = Unit.INSTANCE;
                continue;
            } else {
                unit = null;
                continue;
            }
        } while (unit != null);
    }
}
