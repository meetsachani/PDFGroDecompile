package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements LifecycleEventObserver {
    final /* synthetic */ C8365OooOo0 $$this$coroutineScope;
    final /* synthetic */ Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> $block;
    final /* synthetic */ Lifecycle.Event $cancelWorkEvent;
    final /* synthetic */ C8346OooO00o $cont;
    final /* synthetic */ Ref$ObjectRef<C8395OoooOoO> $launchedJob;
    final /* synthetic */ C8593HISPj7KHQ7 $mutex;
    final /* synthetic */ Lifecycle.Event $startWorkEvent;

    @C8241eyd3OXAZgV(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {171, 110}, m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(hISPj7KHQ7, function2, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th;
            C8593HISPj7KHQ7 hISPj7KHQ7;
            C8593HISPj7KHQ7 hISPj7KHQ72;
            Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> function2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                hISPj7KHQ72 = hISPj7KHQ7;
                function2 = function2;
                this.L$0 = hISPj7KHQ72;
                this.L$1 = function2;
                this.label = 1;
                if (hISPj7KHQ72.Wja3o2vx62((Object) null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                function2 = (Function2) this.L$1;
                Wja3o2vx62.Wja3o2vx62(obj);
                hISPj7KHQ72 = (C8593HISPj7KHQ7) this.L$0;
            } else if (i == 2) {
                hISPj7KHQ7 = (C8593HISPj7KHQ7) this.L$0;
                try {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    Unit unit = Unit.INSTANCE;
                    hISPj7KHQ7.OyIbF7L6XB((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(function2, (C9872eyd3OXAZgV<? super RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1>) null);
                this.L$0 = hISPj7KHQ72;
                this.L$1 = null;
                this.label = 2;
                if (C6887OooO0oo.OooOo0O(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                hISPj7KHQ7 = hISPj7KHQ72;
                Unit unit2 = Unit.INSTANCE;
                hISPj7KHQ7.OyIbF7L6XB((Object) null);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                Throwable th4 = th3;
                hISPj7KHQ7 = hISPj7KHQ72;
                th = th4;
                hISPj7KHQ7.OyIbF7L6XB((Object) null);
                throw th;
            }
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1(Lifecycle.Event event, Ref$ObjectRef<C8395OoooOoO> ref$ObjectRef, C8365OooOo0 oooOo0, Lifecycle.Event event2, C8346OooO00o oooO00o, C8593HISPj7KHQ7 hISPj7KHQ7, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        this.$startWorkEvent = event;
        this.$launchedJob = ref$ObjectRef;
        this.$$this$coroutineScope = oooOo0;
        this.$cancelWorkEvent = event2;
        this.$cont = oooO00o;
        this.$mutex = hISPj7KHQ7;
        this.$block = function2;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (event == this.$startWorkEvent) {
            Ref$ObjectRef<C8395OoooOoO> ref$ObjectRef = this.$launchedJob;
            C8365OooOo0 oooOo0 = this.$$this$coroutineScope;
            final C8593HISPj7KHQ7 hISPj7KHQ7 = this.$mutex;
            final Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$block;
            ref$ObjectRef.element = HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
            return;
        }
        if (event == this.$cancelWorkEvent) {
            C8395OoooOoO ooooOoO = (C8395OoooOoO) this.$launchedJob.element;
            if (ooooOoO != null) {
                ooooOoO.Wja3o2vx62((CancellationException) null);
            }
            this.$launchedJob.element = null;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.$cont.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }
}
