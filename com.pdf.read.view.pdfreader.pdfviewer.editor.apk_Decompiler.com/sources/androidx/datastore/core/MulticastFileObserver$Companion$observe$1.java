package androidx.datastore.core;

import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.C1615OooO0oo;
import oOOO0O0O.o000o0OO.OooO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.MulticastFileObserver$Companion$observe$1", f = "MulticastFileObserver.android.kt", l = {84, 85}, m = "invokeSuspend")
final class MulticastFileObserver$Companion$observe$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ File $file;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MulticastFileObserver$Companion$observe$1(File file, C9872eyd3OXAZgV<? super MulticastFileObserver$Companion$observe$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$file = file;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        MulticastFileObserver$Companion$observe$1 multicastFileObserver$Companion$observe$1 = new MulticastFileObserver$Companion$observe$1(this.$file, eyd3oxazgv);
        multicastFileObserver$Companion$observe$1.L$0 = obj;
        return multicastFileObserver$Companion$observe$1;
    }

    public final Object invokeSuspend(Object obj) {
        C8524OooO0o0 oooO0o0;
        final C8378Oooo000 oooo000;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8524OooO0o0 oooO0o02 = (C8524OooO0o0) this.L$0;
            MulticastFileObserver$Companion$observe$1$flowObserver$1 multicastFileObserver$Companion$observe$1$flowObserver$1 = new MulticastFileObserver$Companion$observe$1$flowObserver$1(this.$file, oooO0o02);
            int i2 = OooO.HISPj7KHQ7;
            File parentFile = this.$file.getParentFile();
            C8255OooO0o0.OooOO0(parentFile);
            String path = parentFile.getCanonicalFile().getPath();
            synchronized (OooO.LOCK) {
                try {
                    Map Wja3o2vx62 = OooO.fileObservers;
                    C8255OooO0o0.OooOO0o(path, "key");
                    Object obj2 = Wja3o2vx62.get(path);
                    if (obj2 == null) {
                        obj2 = new OooO(path);
                        Wja3o2vx62.put(path, obj2);
                    }
                    OooO oooO = (OooO) obj2;
                    oooO.delegates.add(multicastFileObserver$Companion$observe$1$flowObserver$1);
                    if (oooO.delegates.size() == 1) {
                        oooO.startWatching();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C1615OooO0oo oooO0oo = new C1615OooO0oo(0, path, multicastFileObserver$Companion$observe$1$flowObserver$1);
            Unit unit = Unit.INSTANCE;
            this.L$0 = oooO0o02;
            this.L$1 = oooO0oo;
            this.label = 1;
            if (((C8529R7N8DF4OVS) oooO0o02).OooO0Oo(unit, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooO0o0 = oooO0o02;
            oooo000 = oooO0oo;
        } else if (i == 1) {
            oooo000 = (C8378Oooo000) this.L$1;
            oooO0o0 = (C8524OooO0o0) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AnonymousClass1 r9 = new Function0<Unit>() {
            public final void invoke() {
                oooo000.dispose();
            }
        };
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (kotlinx.coroutines.channels.Wja3o2vx62.eyd3OXAZgV(oooO0o0, r9, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MulticastFileObserver$Companion$observe$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
