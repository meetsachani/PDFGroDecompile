package com.moloco.sdk.internal.ilrd;

import androidx.lifecycle.Lifecycle;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$1", f = "IlrdEventsRepository.kt", l = {436, 113, 115}, m = "invokeSuspend")
public final class IlrdEventsRepository$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6281b;
    public int c;
    public final /* synthetic */ HISPj7KHQ7 d;
    public final /* synthetic */ Lifecycle e;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.ilrd.IlrdEventsRepository$1$2", f = "IlrdEventsRepository.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Lifecycle f6282b;
        public final /* synthetic */ HISPj7KHQ7 c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Lifecycle lifecycle, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6282b = lifecycle;
            this.c = hISPj7KHQ7;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6282b, this.c, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.a == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                this.f6282b.addObserver(this.c);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IlrdEventsRepository$a(HISPj7KHQ7 hISPj7KHQ7, Lifecycle lifecycle, C9872eyd3OXAZgV<? super IlrdEventsRepository$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.d = hISPj7KHQ7;
        this.e = lifecycle;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((IlrdEventsRepository$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new IlrdEventsRepository$a(this.d, this.e, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0071 A[RETURN] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.c
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0033
            if (r1 == r4) goto L_0x0026
            if (r1 == r3) goto L_0x001c
            if (r1 != r2) goto L_0x0014
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0072
        L_0x0014:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001c:
            java.lang.Object r1 = r6.a
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r1 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x0024 }
            goto L_0x0055
        L_0x0024:
            r7 = move-exception
            goto L_0x0075
        L_0x0026:
            java.lang.Object r1 = r6.f6281b
            com.moloco.sdk.internal.ilrd.HISPj7KHQ7 r1 = (com.moloco.sdk.internal.ilrd.HISPj7KHQ7) r1
            java.lang.Object r4 = r6.a
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r4 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r7 = r4
            goto L_0x0047
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            com.moloco.sdk.internal.ilrd.HISPj7KHQ7 r1 = r6.d
            kotlinx.coroutines.sync.Wja3o2vx62 r7 = r1.o0000ooO
            r6.a = r7
            r6.f6281b = r1
            r6.c = r4
            java.lang.Object r4 = r7.Wja3o2vx62(r5, r6)
            if (r4 != r0) goto L_0x0047
            return r0
        L_0x0047:
            r6.a = r7     // Catch:{ all -> 0x0078 }
            r6.f6281b = r5     // Catch:{ all -> 0x0078 }
            r6.c = r3     // Catch:{ all -> 0x0078 }
            java.lang.Object r1 = com.moloco.sdk.internal.ilrd.HISPj7KHQ7.Wja3o2vx62(r1, r6)     // Catch:{ all -> 0x0078 }
            if (r1 != r0) goto L_0x0054
            return r0
        L_0x0054:
            r1 = r7
        L_0x0055:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0024 }
            r1.OyIbF7L6XB(r5)
            int r7 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r7 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7
            com.moloco.sdk.internal.ilrd.IlrdEventsRepository$a$a r1 = new com.moloco.sdk.internal.ilrd.IlrdEventsRepository$a$a
            androidx.lifecycle.Lifecycle r3 = r6.e
            com.moloco.sdk.internal.ilrd.HISPj7KHQ7 r4 = r6.d
            r1.<init>(r3, r4, r5)
            r6.a = r5
            r6.c = r2
            java.lang.Object r7 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r7, r1, r6)
            if (r7 != r0) goto L_0x0072
            return r0
        L_0x0072:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0075:
            r0 = r7
            r7 = r1
            goto L_0x0079
        L_0x0078:
            r0 = move-exception
        L_0x0079:
            r7.OyIbF7L6XB(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.ilrd.IlrdEventsRepository$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
