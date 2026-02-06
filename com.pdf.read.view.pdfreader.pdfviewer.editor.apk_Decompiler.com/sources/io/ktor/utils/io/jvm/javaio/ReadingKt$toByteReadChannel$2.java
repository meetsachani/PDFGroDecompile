package io.ktor.utils.io.jvm.javaio;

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

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.jvm.javaio.ReadingKt$toByteReadChannel$2", f = "Reading.kt", l = {90}, m = "invokeSuspend")
final class ReadingKt$toByteReadChannel$2 extends SuspendLambda implements Function2<OooOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ BsUTWEAMAI $pool;
    final /* synthetic */ InputStream $this_toByteReadChannel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReadingKt$toByteReadChannel$2(BsUTWEAMAI bsUTWEAMAI, InputStream inputStream, C9872eyd3OXAZgV<? super ReadingKt$toByteReadChannel$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$pool = bsUTWEAMAI;
        this.$this_toByteReadChannel = inputStream;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ReadingKt$toByteReadChannel$2 readingKt$toByteReadChannel$2 = new ReadingKt$toByteReadChannel$2(this.$pool, this.$this_toByteReadChannel, eyd3oxazgv);
        readingKt$toByteReadChannel$2.L$0 = obj;
        return readingKt$toByteReadChannel$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0039 A[Catch:{ all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0054 A[SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            java.lang.Object r1 = r6.L$1
            byte[] r1 = (byte[]) r1
            java.lang.Object r3 = r6.L$0
            oOOO0O0O.oO0O0oo0.OooOO0 r3 = (oOOO0O0O.oO0O0oo0.OooOO0) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x0015 }
            goto L_0x002f
        L_0x0015:
            r7 = move-exception
            goto L_0x005f
        L_0x0017:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            oOOO0O0O.oO0O0oo0.OooOO0 r7 = (oOOO0O0O.oO0O0oo0.OooOO0) r7
            oOOO0O0O.oO0OO00.BsUTWEAMAI r1 = r6.$pool
            java.lang.Object r1 = r1.OooooO0()
            byte[] r1 = (byte[]) r1
            r3 = r7
        L_0x002f:
            java.io.InputStream r7 = r6.$this_toByteReadChannel     // Catch:{ all -> 0x0015 }
            int r4 = r1.length     // Catch:{ all -> 0x0015 }
            r5 = 0
            int r7 = r7.read(r1, r5, r4)     // Catch:{ all -> 0x0015 }
            if (r7 < 0) goto L_0x0054
            if (r7 == 0) goto L_0x002f
            r4 = r3
            oOOO0O0O.oO0O0oo0.OooO00o r4 = (oOOO0O0O.oO0O0oo0.OooO00o) r4     // Catch:{ all -> 0x0015 }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r3 = r4.HISPj7KHQ7()     // Catch:{ all -> 0x0015 }
            r6.L$0 = r4     // Catch:{ all -> 0x0051 }
            r6.L$1 = r1     // Catch:{ all -> 0x0051 }
            r6.label = r2     // Catch:{ all -> 0x0051 }
            java.lang.Object r7 = r3.OooO0o0(r1, r5, r7, r6)     // Catch:{ all -> 0x0051 }
            if (r7 != r0) goto L_0x004f
            return r0
        L_0x004f:
            r3 = r4
            goto L_0x002f
        L_0x0051:
            r7 = move-exception
            r3 = r4
            goto L_0x005f
        L_0x0054:
            oOOO0O0O.oO0OO00.BsUTWEAMAI r7 = r6.$pool
            r7.o00000O0(r1)
        L_0x0059:
            java.io.InputStream r7 = r6.$this_toByteReadChannel
            r7.close()
            goto L_0x006e
        L_0x005f:
            oOOO0O0O.oO0O0oo0.OooO00o r3 = (oOOO0O0O.oO0O0oo0.OooO00o) r3     // Catch:{ all -> 0x0071 }
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r0 = r3.HISPj7KHQ7()     // Catch:{ all -> 0x0071 }
            r0.BsUTWEAMAI(r7)     // Catch:{ all -> 0x0071 }
            oOOO0O0O.oO0OO00.BsUTWEAMAI r7 = r6.$pool
            r7.o00000O0(r1)
            goto L_0x0059
        L_0x006e:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0071:
            r7 = move-exception
            oOOO0O0O.oO0OO00.BsUTWEAMAI r0 = r6.$pool
            r0.o00000O0(r1)
            java.io.InputStream r0 = r6.$this_toByteReadChannel
            r0.close()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.javaio.ReadingKt$toByteReadChannel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull OooOO0 oooOO0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ReadingKt$toByteReadChannel$2) create(oooOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
