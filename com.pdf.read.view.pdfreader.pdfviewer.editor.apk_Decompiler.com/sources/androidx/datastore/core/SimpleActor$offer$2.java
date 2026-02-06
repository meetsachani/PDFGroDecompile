package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {121, 121}, m = "invokeSuspend")
final class SimpleActor$offer$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SimpleActor$offer$2(OooO00o oooO00o, C9872eyd3OXAZgV<? super SimpleActor$offer$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO00o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SimpleActor$offer$2(this.this$0, eyd3oxazgv);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x004e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x005a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0067  */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x005b
        L_0x0010:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0018:
            java.lang.Object r1 = r5.L$0
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x004f
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            androidx.datastore.core.OooO00o r6 = r5.this$0
            oOOO0O0O.o000o0OO.HISPj7KHQ7 r6 = r6.remainingMessages
            int r6 = r6.Wja3o2vx62()
            if (r6 <= 0) goto L_0x006a
        L_0x002f:
            androidx.datastore.core.OooO00o r6 = r5.this$0
            oOOO0O0O.oO0oOoO0.OooOo0 r6 = r6.scope
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r6)
            androidx.datastore.core.OooO00o r6 = r5.this$0
            kotlin.jvm.functions.Function2 r1 = r6.consumeMessage
            androidx.datastore.core.OooO00o r6 = r5.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r6.messageQueue
            r5.L$0 = r1
            r5.label = r3
            java.lang.Object r6 = r6.R7N8DF4OVS(r5)
            if (r6 != r0) goto L_0x004f
            return r0
        L_0x004f:
            r4 = 0
            r5.L$0 = r4
            r5.label = r2
            java.lang.Object r6 = r1.invoke(r6, r5)
            if (r6 != r0) goto L_0x005b
            return r0
        L_0x005b:
            androidx.datastore.core.OooO00o r6 = r5.this$0
            oOOO0O0O.o000o0OO.HISPj7KHQ7 r6 = r6.remainingMessages
            int r6 = r6.HISPj7KHQ7()
            if (r6 != 0) goto L_0x002f
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x006a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.SimpleActor$offer$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SimpleActor$offer$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
