package io.ktor.util.cio;

import java.io.InputStream;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.OooOO0;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.util.cio.InputStreamAdaptersKt$toByteReadChannel$1", f = "InputStreamAdapters.kt", l = {34}, m = "invokeSuspend")
final class InputStreamAdaptersKt$toByteReadChannel$1 extends SuspendLambda implements Function2<OooOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ BsUTWEAMAI $pool;
    final /* synthetic */ InputStream $this_toByteReadChannel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InputStreamAdaptersKt$toByteReadChannel$1(BsUTWEAMAI bsUTWEAMAI, InputStream inputStream, C9872eyd3OXAZgV<? super InputStreamAdaptersKt$toByteReadChannel$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$pool = bsUTWEAMAI;
        this.$this_toByteReadChannel = inputStream;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        InputStreamAdaptersKt$toByteReadChannel$1 inputStreamAdaptersKt$toByteReadChannel$1 = new InputStreamAdaptersKt$toByteReadChannel$1(this.$pool, this.$this_toByteReadChannel, eyd3oxazgv);
        inputStreamAdaptersKt$toByteReadChannel$1.L$0 = obj;
        return inputStreamAdaptersKt$toByteReadChannel$1;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b A[Catch:{ all -> 0x0015 }, LOOP:0: B:11:0x002f->B:14:0x004b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0073 A[EDGE_INSN: B:30:0x0073->B:22:0x0073 ?: BREAK  , SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            java.lang.Object r1 = r7.L$1
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            java.lang.Object r3 = r7.L$0
            oOOO0O0O.oO0O0oo0.OooOO0 r3 = (oOOO0O0O.oO0O0oo0.OooOO0) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0015 }
            goto L_0x002f
        L_0x0015:
            r8 = move-exception
            goto L_0x007e
        L_0x0017:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x001f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.L$0
            oOOO0O0O.oO0O0oo0.OooOO0 r8 = (oOOO0O0O.oO0O0oo0.OooOO0) r8
            oOOO0O0O.oO0OO00.BsUTWEAMAI r1 = r7.$pool
            java.lang.Object r1 = r1.OooooO0()
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
        L_0x002e:
            r3 = r8
        L_0x002f:
            r1.clear()     // Catch:{ all -> 0x0015 }
            java.io.InputStream r8 = r7.$this_toByteReadChannel     // Catch:{ all -> 0x0015 }
            byte[] r4 = r1.array()     // Catch:{ all -> 0x0015 }
            int r5 = r1.arrayOffset()     // Catch:{ all -> 0x0015 }
            int r6 = r1.position()     // Catch:{ all -> 0x0015 }
            int r5 = r5 + r6
            int r6 = r1.remaining()     // Catch:{ all -> 0x0015 }
            int r8 = r8.read(r4, r5, r6)     // Catch:{ all -> 0x0015 }
            if (r8 < 0) goto L_0x0073
            if (r8 == 0) goto L_0x002f
            int r4 = r1.position()     // Catch:{ all -> 0x0015 }
            int r4 = r4 + r8
            r1.position(r4)     // Catch:{ all -> 0x0015 }
            r1.flip()     // Catch:{ all -> 0x0015 }
            r8 = r3
            oOOO0O0O.oO0O0oo0.OooO00o r8 = (oOOO0O0O.oO0O0oo0.OooO00o) r8     // Catch:{ all -> 0x0015 }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r3 = r8.HISPj7KHQ7()     // Catch:{ all -> 0x0015 }
            r7.L$0 = r8     // Catch:{ all -> 0x0071 }
            r7.L$1 = r1     // Catch:{ all -> 0x0071 }
            r7.label = r2     // Catch:{ all -> 0x0071 }
            io.ktor.utils.io.HISPj7KHQ7 r3 = (io.ktor.utils.io.HISPj7KHQ7) r3     // Catch:{ all -> 0x0071 }
            java.lang.Object r3 = r3.o00000oo(r1, r7)     // Catch:{ all -> 0x0071 }
            if (r3 != r0) goto L_0x002e
            return r0
        L_0x006e:
            r3 = r8
            r8 = r0
            goto L_0x007e
        L_0x0071:
            r0 = move-exception
            goto L_0x006e
        L_0x0073:
            oOOO0O0O.oO0OO00.BsUTWEAMAI r8 = r7.$pool
            r8.o00000O0(r1)
            java.io.InputStream r8 = r7.$this_toByteReadChannel
            r8.close()
            goto L_0x0088
        L_0x007e:
            oOOO0O0O.oO0O0oo0.OooO00o r3 = (oOOO0O0O.oO0O0oo0.OooO00o) r3     // Catch:{ all -> 0x008b }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r0 = r3.HISPj7KHQ7()     // Catch:{ all -> 0x008b }
            r0.BsUTWEAMAI(r8)     // Catch:{ all -> 0x008b }
            goto L_0x0073
        L_0x0088:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x008b:
            r8 = move-exception
            oOOO0O0O.oO0OO00.BsUTWEAMAI r0 = r7.$pool
            r0.o00000O0(r1)
            java.io.InputStream r0 = r7.$this_toByteReadChannel
            r0.close()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.cio.InputStreamAdaptersKt$toByteReadChannel$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull OooOO0 oooOO0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((InputStreamAdaptersKt$toByteReadChannel$1) create(oooOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
