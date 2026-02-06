package io.ktor.client.plugins.cache.storage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O00oo.C7695DxDJysLV5r;
import oOOO0O0O.oO0O00oo.C7697Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2", f = "FileCacheStorage.kt", l = {202, 102}, m = "invokeSuspend")
final class FileCacheStorage$writeCache$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Object>, Object> {
    final /* synthetic */ List<C7697Wja3o2vx62> $caches;
    final /* synthetic */ String $urlHex;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ C7695DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileCacheStorage$writeCache$2(C7695DxDJysLV5r dxDJysLV5r, String str, List<C7697Wja3o2vx62> list, C9872eyd3OXAZgV<? super FileCacheStorage$writeCache$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$urlHex = str;
        this.$caches = list;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FileCacheStorage$writeCache$2 fileCacheStorage$writeCache$2 = new FileCacheStorage$writeCache$2((C7695DxDJysLV5r) null, this.$urlHex, this.$caches, eyd3oxazgv);
        fileCacheStorage$writeCache$2.L$0 = obj;
        return fileCacheStorage$writeCache$2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: oOOO0O0O.oO0oo0OO.HISPj7KHQ7} */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0029, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7().trace("Exception during saving a cache to a file: ".concat(com.moloco.sdk.internal.publisher.C6887OooO0oo.OoooOO0(r7)));
        r7 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007a, code lost:
        r3.OyIbF7L6XB((java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x007d, code lost:
        throw r7;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:9:0x0025, B:26:0x005a] */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Exception during saving a cache to a file: "
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 0
            if (r1 == 0) goto L_0x007e
            r3 = 1
            if (r1 == r3) goto L_0x0041
            r3 = 2
            if (r1 != r3) goto L_0x0039
            java.lang.Object r1 = r6.L$1
            java.io.Closeable r1 = (java.io.Closeable) r1
            java.lang.Object r3 = r6.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r3 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x002d }
            java.lang.Number r7 = (java.lang.Number) r7     // Catch:{ all -> 0x002d }
            long r4 = r7.longValue()     // Catch:{ all -> 0x002d }
            java.lang.Long r7 = new java.lang.Long     // Catch:{ all -> 0x002d }
            r7.<init>(r4)     // Catch:{ all -> 0x002d }
            r1.close()     // Catch:{ Exception -> 0x002b }
            goto L_0x0076
        L_0x0029:
            r7 = move-exception
            goto L_0x007a
        L_0x002b:
            r7 = move-exception
            goto L_0x0065
        L_0x002d:
            r7 = move-exception
            r1.close()     // Catch:{ all -> 0x0032 }
            goto L_0x0036
        L_0x0032:
            r1 = move-exception
            io.ktor.utils.io.core.HISPj7KHQ7.HISPj7KHQ7(r7, r1)     // Catch:{ all -> 0x0037 }
        L_0x0036:
            throw r7     // Catch:{ all -> 0x0037 }
        L_0x0037:
            r7 = move-exception
            throw r7     // Catch:{ Exception -> 0x002b }
        L_0x0039:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0041:
            java.lang.Object r1 = r6.L$4
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = r6.L$3
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r6.L$2
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r1)
            java.lang.Object r1 = r6.L$1
            r3 = r1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r3 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r3
            java.lang.Object r1 = r6.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r1 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            io.ktor.utils.io.HISPj7KHQ7 r7 = new io.ktor.utils.io.HISPj7KHQ7     // Catch:{ all -> 0x0029 }
            r1 = 0
            r7.<init>((boolean) r1)     // Catch:{ all -> 0x0029 }
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x002b }
            java.io.File r7 = new java.io.File     // Catch:{ Exception -> 0x002b }
            throw r2     // Catch:{ Exception -> 0x002b }
        L_0x0065:
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r1 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()     // Catch:{ all -> 0x0029 }
            java.lang.String r7 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OoooOO0(r7)     // Catch:{ all -> 0x0029 }
            java.lang.String r7 = r0.concat(r7)     // Catch:{ all -> 0x0029 }
            r1.trace(r7)     // Catch:{ all -> 0x0029 }
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0029 }
        L_0x0076:
            r3.OyIbF7L6XB(r2)
            return r7
        L_0x007a:
            r3.OyIbF7L6XB(r2)
            throw r7
        L_0x007e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r7 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r7
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((FileCacheStorage$writeCache$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
