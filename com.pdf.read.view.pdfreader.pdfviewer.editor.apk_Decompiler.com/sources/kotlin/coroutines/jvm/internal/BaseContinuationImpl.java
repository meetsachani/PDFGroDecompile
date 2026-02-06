package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BaseContinuationImpl implements C9872eyd3OXAZgV<Object>, C8240Wja3o2vx62, Serializable {
    @Nullable
    private final C9872eyd3OXAZgV<Object> completion;

    public BaseContinuationImpl(@Nullable C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        this.completion = eyd3oxazgv;
    }

    @NotNull
    public C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Nullable
    public C8240Wja3o2vx62 getCallerFrame() {
        C9872eyd3OXAZgV<Object> eyd3oxazgv = this.completion;
        if (eyd3oxazgv instanceof C8240Wja3o2vx62) {
            return (C8240Wja3o2vx62) eyd3oxazgv;
        }
        return null;
    }

    @Nullable
    public final C9872eyd3OXAZgV<Object> getCompletion() {
        return this.completion;
    }

    @NotNull
    public abstract /* synthetic */ C9869SJowARcXwM getContext();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.StackTraceElement getStackTraceElement() {
        /*
            r6 = this;
            java.lang.Class r0 = r6.getClass()
            java.lang.Class<oOOO0O0O.oO0oO0Oo.eyd3OXAZgV> r1 = oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV.class
            java.lang.annotation.Annotation r0 = r0.getAnnotation(r1)
            oOOO0O0O.oO0oO0Oo.eyd3OXAZgV r0 = (oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV) r0
            r1 = 0
            if (r0 != 0) goto L_0x0010
            goto L_0x0075
        L_0x0010:
            int r2 = r0.v()
            r3 = 1
            if (r2 > r3) goto L_0x0076
            r2 = -1
            java.lang.Class r4 = r6.getClass()     // Catch:{ Exception -> 0x003a }
            java.lang.String r5 = "label"
            java.lang.reflect.Field r4 = r4.getDeclaredField(r5)     // Catch:{ Exception -> 0x003a }
            r4.setAccessible(r3)     // Catch:{ Exception -> 0x003a }
            java.lang.Object r4 = r4.get(r6)     // Catch:{ Exception -> 0x003a }
            boolean r5 = r4 instanceof java.lang.Integer     // Catch:{ Exception -> 0x003a }
            if (r5 == 0) goto L_0x0030
            r1 = r4
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ Exception -> 0x003a }
        L_0x0030:
            if (r1 == 0) goto L_0x0037
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x003a }
            goto L_0x0038
        L_0x0037:
            r1 = 0
        L_0x0038:
            int r1 = r1 - r3
            goto L_0x003b
        L_0x003a:
            r1 = r2
        L_0x003b:
            if (r1 >= 0) goto L_0x003e
            goto L_0x0044
        L_0x003e:
            int[] r2 = r0.l()
            r2 = r2[r1]
        L_0x0044:
            java.lang.String r1 = oOOO0O0O.oO0oO0Oo.C8237BsUTWEAMAI.HISPj7KHQ7(r6)
            if (r1 != 0) goto L_0x004f
            java.lang.String r1 = r0.c()
            goto L_0x0067
        L_0x004f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r1 = 47
            r3.append(r1)
            java.lang.String r1 = r0.c()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
        L_0x0067:
            java.lang.StackTraceElement r3 = new java.lang.StackTraceElement
            java.lang.String r4 = r0.m()
            java.lang.String r0 = r0.f()
            r3.<init>(r1, r4, r0, r2)
            r1 = r3
        L_0x0075:
            return r1
        L_0x0076:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Debug metadata version mismatch. Expected: 1, got "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = ". Please update the Kotlin standard library."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.BaseContinuationImpl.getStackTraceElement():java.lang.StackTraceElement");
    }

    @Nullable
    public abstract Object invokeSuspend(@NotNull Object obj);

    public void releaseIntercepted() {
    }

    public final void resumeWith(@NotNull Object obj) {
        C9872eyd3OXAZgV eyd3oxazgv = this;
        while (true) {
            BaseContinuationImpl baseContinuationImpl = (BaseContinuationImpl) eyd3oxazgv;
            C9872eyd3OXAZgV eyd3oxazgv2 = baseContinuationImpl.completion;
            C8255OooO0o0.OooOO0(eyd3oxazgv2);
            try {
                Object invokeSuspend = baseContinuationImpl.invokeSuspend(obj);
                if (invokeSuspend != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    obj = Result.m4391constructorimpl(invokeSuspend);
                    baseContinuationImpl.releaseIntercepted();
                    if (eyd3oxazgv2 instanceof BaseContinuationImpl) {
                        eyd3oxazgv = eyd3oxazgv2;
                    } else {
                        eyd3oxazgv2.resumeWith(obj);
                        return;
                    }
                } else {
                    return;
                }
            } catch (Throwable th) {
                obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
        }
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    @NotNull
    public C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
