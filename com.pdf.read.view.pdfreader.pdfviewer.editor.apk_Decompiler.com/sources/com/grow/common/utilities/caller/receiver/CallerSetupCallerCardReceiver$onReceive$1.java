package com.grow.common.utilities.caller.receiver;

import android.content.Context;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.caller.receiver.CallerSetupCallerCardReceiver$onReceive$1", f = "CallerSetupCallerCardReceiver.kt", l = {76, 77}, m = "invokeSuspend")
final class CallerSetupCallerCardReceiver$onReceive$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function0<Unit> $executeCallEndProcess;
    int label;
    final /* synthetic */ CallerSetupCallerCardReceiver this$0;

    @C8241eyd3OXAZgV(c = "com.grow.common.utilities.caller.receiver.CallerSetupCallerCardReceiver$onReceive$1$1", f = "CallerSetupCallerCardReceiver.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.grow.common.utilities.caller.receiver.CallerSetupCallerCardReceiver$onReceive$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(callerSetupCallerCardReceiver, context, function0, eyd3oxazgv);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
            if (r0.getPackageManager() != null) goto L_0x003b;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            /*
                r2 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r0 = r2.label
                if (r0 != 0) goto L_0x0061
                kotlin.Wja3o2vx62.Wja3o2vx62(r3)
                com.grow.common.utilities.caller.receiver.CallerSetupCallerCardReceiver r3 = r3
                android.content.Context r0 = r4
                int r1 = com.grow.common.utilities.caller.receiver.CallerSetupCallerCardReceiver.HISPj7KHQ7
                r3.getClass()
                if (r0 != 0) goto L_0x0015
                goto L_0x0041
            L_0x0015:
                boolean r3 = r0 instanceof android.app.Activity     // Catch:{ Exception -> 0x0041 }
                if (r3 == 0) goto L_0x002b
                r3 = r0
                android.app.Activity r3 = (android.app.Activity) r3     // Catch:{ Exception -> 0x0041 }
                boolean r3 = r3.isDestroyed()     // Catch:{ Exception -> 0x0041 }
                if (r3 != 0) goto L_0x0041
                android.app.Activity r0 = (android.app.Activity) r0     // Catch:{ Exception -> 0x0041 }
                boolean r3 = r0.isFinishing()     // Catch:{ Exception -> 0x0041 }
                if (r3 != 0) goto L_0x0041
                goto L_0x003b
            L_0x002b:
                boolean r3 = r0 instanceof android.app.Service     // Catch:{ Exception -> 0x0041 }
                if (r3 == 0) goto L_0x0030
                goto L_0x003b
            L_0x0030:
                boolean r3 = r0 instanceof android.app.Application     // Catch:{ Exception -> 0x0041 }
                if (r3 == 0) goto L_0x0035
                goto L_0x003b
            L_0x0035:
                android.content.pm.PackageManager r3 = r0.getPackageManager()     // Catch:{ Exception -> 0x0041 }
                if (r3 == 0) goto L_0x0041
            L_0x003b:
                kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r5
                r3.invoke()
                goto L_0x005e
            L_0x0041:
                r3 = 0
                oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV.BsUTWEAMAI(r3)
                com.grow.common.utilities.caller.receiver.CallerSetupCallerCardReceiver r3 = r3
                r3.getClass()
                android.os.Bundle r3 = new android.os.Bundle
                r3.<init>()
                java.lang.String r0 = "callerMain"
                java.lang.String r1 = "invalidContext"
                r3.putString(r0, r1)
                java.lang.String r0 = "caller_main"
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(r3, r0)
                com.grow.common.utilities.caller.receiver.HISPj7KHQ7.Wja3o2vx62()
            L_0x005e:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            L_0x0061:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r0)
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.caller.receiver.CallerSetupCallerCardReceiver$onReceive$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CallerSetupCallerCardReceiver$onReceive$1(CallerSetupCallerCardReceiver callerSetupCallerCardReceiver, Context context, Function0<Unit> function0, C9872eyd3OXAZgV<? super CallerSetupCallerCardReceiver$onReceive$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = callerSetupCallerCardReceiver;
        this.$context = context;
        this.$executeCallEndProcess = function0;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new CallerSetupCallerCardReceiver$onReceive$1(this.this$0, this.$context, this.$executeCallEndProcess, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.label = 1;
            if (HISPj7KHQ7.DxDJysLV5r(3000, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = C8374OooOooO.HISPj7KHQ7;
        o00O0O o00o0o = C8562OooO0oo.HISPj7KHQ7;
        final CallerSetupCallerCardReceiver callerSetupCallerCardReceiver = this.this$0;
        final Context context = this.$context;
        final Function0<Unit> function0 = this.$executeCallEndProcess;
        AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
        this.label = 2;
        if (HISPj7KHQ7.OooO0Oo(o00o0o, r1, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CallerSetupCallerCardReceiver$onReceive$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
