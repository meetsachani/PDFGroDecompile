package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch;

import androidx.compose.ui.input.pointer.DxDJysLV5r;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o000OO.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.TapKt$detectTapUnconsumed$2", f = "Tap.kt", l = {42}, m = "invokeSuspend")
public final class b$a extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6761b;
    public final /* synthetic */ HISPj7KHQ7 c;
    public final /* synthetic */ Function2<eyd3OXAZgV, eyd3OXAZgV, Unit> d;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.TapKt$detectTapUnconsumed$2$1", f = "Tap.kt", l = {44}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ HISPj7KHQ7 f6762b;
        public final /* synthetic */ OooOOOO c;
        public final /* synthetic */ Function2<eyd3OXAZgV, eyd3OXAZgV, Unit> d;

        @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.TapKt$detectTapUnconsumed$2$1$1", f = "Tap.kt", l = {45, 48}, m = "invokeSuspend")
        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$a$a$a  reason: collision with other inner class name */
        public static final class C0281a extends RestrictedSuspendLambda implements Function2<Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
            public int a;

            /* renamed from: b  reason: collision with root package name */
            public /* synthetic */ Object f6763b;
            public final /* synthetic */ HISPj7KHQ7 c;
            public final /* synthetic */ Function2<eyd3OXAZgV, eyd3OXAZgV, Unit> d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0281a(HISPj7KHQ7 hISPj7KHQ7, Function2<? super eyd3OXAZgV, ? super eyd3OXAZgV, Unit> function2, C9872eyd3OXAZgV<? super C0281a> eyd3oxazgv) {
                super(2, eyd3oxazgv);
                this.c = hISPj7KHQ7;
                this.d = function2;
            }

            @Nullable
            /* renamed from: a */
            public final Object invoke(@NotNull Wja3o2vx62 wja3o2vx62, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                return ((C0281a) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
                C0281a aVar = new C0281a(this.c, this.d, eyd3oxazgv);
                aVar.f6763b = obj;
                return aVar;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.lang.Object} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
            /* JADX WARNING: Multi-variable type inference failed */
            /* JADX WARNING: Removed duplicated region for block: B:20:0x005d  */
            /* JADX WARNING: Removed duplicated region for block: B:21:0x0067  */
            @org.jetbrains.annotations.Nullable
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                /*
                    r6 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r6.a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L_0x0024
                    if (r1 == r3) goto L_0x001c
                    if (r1 != r2) goto L_0x0014
                    java.lang.Object r0 = r6.f6763b
                    oOOO0O0O.o000OO.OooO0oO r0 = (oOOO0O0O.o000OO.C1415OooO0oO) r0
                    kotlin.Wja3o2vx62.Wja3o2vx62(r7)
                    goto L_0x0058
                L_0x0014:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L_0x001c:
                    java.lang.Object r1 = r6.f6763b
                    oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                    kotlin.Wja3o2vx62.Wja3o2vx62(r7)
                    goto L_0x003c
                L_0x0024:
                    kotlin.Wja3o2vx62.Wja3o2vx62(r7)
                    java.lang.Object r7 = r6.f6763b
                    r1 = r7
                    oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                    r6.f6763b = r1
                    r6.a = r3
                    int r7 = androidx.compose.foundation.gestures.C0293OooO0o0.HISPj7KHQ7
                    androidx.compose.ui.input.pointer.PointerEventPass r7 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                    r4 = 0
                    java.lang.Object r7 = androidx.compose.foundation.gestures.C0293OooO0o0.DxDJysLV5r(r1, r7, r4, r6)
                    if (r7 != r0) goto L_0x003c
                    return r0
                L_0x003c:
                    oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
                    boolean r4 = r7.R7N8DF4OVS()
                    boolean r5 = r7.SJowARcXwM()
                    if (r4 == r5) goto L_0x004b
                    r7.HISPj7KHQ7()
                L_0x004b:
                    r6.f6763b = r7
                    r6.a = r2
                    java.lang.Object r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooO00o(r1, r6)
                    if (r1 != r0) goto L_0x0056
                    return r0
                L_0x0056:
                    r0 = r7
                    r7 = r1
                L_0x0058:
                    oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
                    r1 = 0
                    if (r7 != 0) goto L_0x0067
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.HISPj7KHQ7 r7 = r6.c
                    r7.o0000OOO = r3
                    kotlinx.coroutines.sync.Wja3o2vx62 r7 = r7.o0000OOo
                    r7.OyIbF7L6XB(r1)
                    goto L_0x0087
                L_0x0067:
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.HISPj7KHQ7 r2 = r6.c
                    r2.o0000OO = r3
                    kotlinx.coroutines.sync.Wja3o2vx62 r2 = r2.o0000OOo
                    r2.OyIbF7L6XB(r1)
                    kotlin.jvm.functions.Function2<oOOO0O0O.o00000OO.eyd3OXAZgV, oOOO0O0O.o00000OO.eyd3OXAZgV, kotlin.Unit> r1 = r6.d
                    long r2 = r0.BsUTWEAMAI()
                    oOOO0O0O.o00000OO.eyd3OXAZgV r0 = new oOOO0O0O.o00000OO.eyd3OXAZgV
                    r0.<init>(r2)
                    long r2 = r7.BsUTWEAMAI()
                    oOOO0O0O.o00000OO.eyd3OXAZgV r7 = new oOOO0O0O.o00000OO.eyd3OXAZgV
                    r7.<init>(r2)
                    r1.invoke(r0, r7)
                L_0x0087:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$a.a.C0281a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(HISPj7KHQ7 hISPj7KHQ7, OooOOOO oooOOOO, Function2<? super eyd3OXAZgV, ? super eyd3OXAZgV, Unit> function2, C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f6762b = hISPj7KHQ7;
            this.c = oooOOOO;
            this.d = function2;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new a(this.f6762b, this.c, this.d, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
                HISPj7KHQ7 hISPj7KHQ7 = this.f6762b;
                hISPj7KHQ7.o0000OOo.eyd3OXAZgV((Object) null);
                hISPj7KHQ7.o0000OO = false;
                hISPj7KHQ7.o0000OOO = false;
                OooOOOO oooOOOO = this.c;
                C0281a aVar = new C0281a(this.f6762b, this.d, (C9872eyd3OXAZgV<? super C0281a>) null);
                this.a = 1;
                if (((DxDJysLV5r) oooOOOO).o00Oo0(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$a(HISPj7KHQ7 hISPj7KHQ7, Function2<? super eyd3OXAZgV, ? super eyd3OXAZgV, Unit> function2, C9872eyd3OXAZgV<? super b$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = hISPj7KHQ7;
        this.d = function2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull OooOOOO oooOOOO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((b$a) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        b$a b_a = new b$a(this.c, this.d, eyd3oxazgv);
        b_a.f6761b = obj;
        return b_a;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            a aVar = new a(this.c, (OooOOOO) this.f6761b, this.d, (C9872eyd3OXAZgV<? super a>) null);
            this.a = 1;
            if (C6887OooO0oo.OooOo0O(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
