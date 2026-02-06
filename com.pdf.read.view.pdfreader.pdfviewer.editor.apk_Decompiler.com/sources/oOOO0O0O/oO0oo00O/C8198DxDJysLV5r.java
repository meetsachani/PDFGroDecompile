package oOOO0O0O.oO0oO00o;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oO00o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8198DxDJysLV5r extends C8221eyd3OXAZgV implements C9872eyd3OXAZgV {
    @Nullable
    private C9872eyd3OXAZgV<Object> cont = this;
    @NotNull
    private Function3<? super C8221eyd3OXAZgV, Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function;
    @NotNull
    private Object result = C8219Wja3o2vx62.UNDEFINED_RESULT;
    @Nullable
    private Object value;

    public C8198DxDJysLV5r(Function3 function3, Object obj) {
        C8255OooO0o0.OooOOO0(function3, "block");
        this.function = function3;
        this.value = obj;
    }

    public final CoroutineSingletons HISPj7KHQ7(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        this.cont = eyd3oxazgv;
        this.value = obj;
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final Object Wja3o2vx62() {
        Object obj;
        while (true) {
            Object obj2 = this.result;
            C9872eyd3OXAZgV<Object> eyd3oxazgv = this.cont;
            if (eyd3oxazgv == null) {
                Wja3o2vx62.Wja3o2vx62(obj2);
                return obj2;
            } else if (Result.m4393equalsimpl0(C8219Wja3o2vx62.UNDEFINED_RESULT, obj2)) {
                try {
                    Function3<? super C8221eyd3OXAZgV, Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function3 = this.function;
                    Object obj3 = this.value;
                    if (!(function3 instanceof BaseContinuationImpl)) {
                        C8255OooO0o0.OooOOO0(function3, "<this>");
                        C9869SJowARcXwM context = eyd3oxazgv.getContext();
                        Object intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1 = context == EmptyCoroutineContext.INSTANCE ? new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1(eyd3oxazgv) : new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2(eyd3oxazgv, context);
                        C8259OooOO0O.OooO0OO(3, function3);
                        obj = function3.invoke(this, obj3, intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1);
                    } else {
                        C8259OooOO0O.OooO0OO(3, function3);
                        obj = function3.invoke(this, obj3, eyd3oxazgv);
                    }
                    if (obj != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        eyd3oxazgv.resumeWith(Result.m4391constructorimpl(obj));
                    }
                } catch (Throwable th) {
                    eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
                }
            } else {
                this.result = C8219Wja3o2vx62.UNDEFINED_RESULT;
                eyd3oxazgv.resumeWith(obj2);
            }
        }
    }

    public final C9869SJowARcXwM getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final void resumeWith(Object obj) {
        this.cont = null;
        this.result = obj;
    }
}
