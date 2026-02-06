package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$getMediaFile$2", f = "MediaCacheRepository.kt", l = {373, 161}, m = "invokeSuspend")
public final class j$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super cWbN6pumKk>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6482b;
    public Object c;
    public Object d;
    public int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ SJowARcXwM g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j$b(String str, SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super j$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f = str;
        this.g = sJowARcXwM;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super cWbN6pumKk> eyd3oxazgv) {
        return ((j$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new j$b(this.f, this.g, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006c, code lost:
        r13 = oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV.HISPj7KHQ7();
     */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01a5 A[Catch:{ Exception -> 0x01dd }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01e9  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r24) {
        /*
            r23 = this;
            r1 = r23
            java.lang.String r2 = "Failed to fetch media from url: "
            java.lang.String r0 = "Renaming to dst file failed, dstFile exists: "
            java.lang.String r3 = "Asset not found in cache. Downloading to tmp file[already exists == "
            java.lang.String r4 = "TEMP"
            java.lang.String r5 = "Found asset in cache: "
            java.lang.String r6 = "Failed to retrieve storageDir with error code: "
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r8 = r1.e
            r9 = 2
            r10 = 1
            r11 = 0
            if (r8 == 0) goto L_0x0052
            if (r8 == r10) goto L_0x0042
            if (r8 != r9) goto L_0x003a
            java.lang.Object r3 = r1.d
            java.io.File r3 = (java.io.File) r3
            java.lang.Object r4 = r1.c
            java.io.File r4 = (java.io.File) r4
            java.lang.Object r5 = r1.f6482b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r1.a
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r6 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)     // Catch:{ Exception -> 0x0037 }
            r8 = r5
            r5 = r3
            r3 = r24
            goto L_0x019f
        L_0x0034:
            r0 = move-exception
            goto L_0x021f
        L_0x0037:
            r0 = move-exception
            goto L_0x01ed
        L_0x003a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0042:
            java.lang.Object r8 = r1.c
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r10 = r1.f6482b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM) r10
            java.lang.Object r12 = r1.a
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r12 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)
            goto L_0x0090
        L_0x0052:
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)
            java.lang.String r8 = r1.f
            int r8 = r8.length()
            if (r8 != 0) goto L_0x0060
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0O0
            return r0
        L_0x0060:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM r8 = r1.g
            java.util.concurrent.ConcurrentHashMap r8 = r8.R7N8DF4OVS
            java.lang.String r12 = r1.f
            java.lang.Object r13 = r8.get(r12)
            if (r13 != 0) goto L_0x0078
            kotlinx.coroutines.sync.Wja3o2vx62 r13 = oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV.HISPj7KHQ7()
            java.lang.Object r8 = r8.putIfAbsent(r12, r13)
            if (r8 != 0) goto L_0x0077
            goto L_0x0078
        L_0x0077:
            r13 = r8
        L_0x0078:
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r13 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r13
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM r8 = r1.g
            java.lang.String r12 = r1.f
            r1.a = r13
            r1.f6482b = r8
            r1.c = r12
            r1.e = r10
            java.lang.Object r10 = r13.Wja3o2vx62(r11, r1)
            if (r10 != r7) goto L_0x008d
            return r7
        L_0x008d:
            r10 = r8
            r8 = r12
            r12 = r13
        L_0x0090:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV r13 = r10.DxDJysLV5r     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            com.moloco.sdk.internal.OooOOO0 r14 = r13.HISPj7KHQ7()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            boolean r15 = r14 instanceof com.moloco.sdk.internal.OooOO0O     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r15 == 0) goto L_0x009f
            com.moloco.sdk.internal.OooOOO0 r14 = r13.DxDJysLV5r()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            goto L_0x00a3
        L_0x009f:
            boolean r13 = r14 instanceof com.moloco.sdk.internal.C6861OooOO0o     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r13 == 0) goto L_0x01f5
        L_0x00a3:
            boolean r13 = r14 instanceof com.moloco.sdk.internal.OooOO0O     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r13 == 0) goto L_0x00eb
            com.moloco.sdk.internal.MolocoLogger r15 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.String r16 = "MediaCacheRepository"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r0.<init>(r6)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r3 = r14
            com.moloco.sdk.internal.OooOO0O r3 = (com.moloco.sdk.internal.OooOO0O) r3     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.Object r3 = r3.HISPj7KHQ7     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            com.moloco.sdk.internal.OooO0o0 r3 = (com.moloco.sdk.internal.C6858OooO0o0) r3     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            int r3 = r3.Wja3o2vx62     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r0.append(r3)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.String r17 = r0.toString()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r18 = 0
            r19 = 0
            r20 = 12
            r21 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            com.moloco.sdk.internal.OooOO0O r14 = (com.moloco.sdk.internal.OooOO0O) r14     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.Object r0 = r14.HISPj7KHQ7     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            com.moloco.sdk.internal.OooO0o0 r0 = (com.moloco.sdk.internal.C6858OooO0o0) r0     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            int r0 = r0.Wja3o2vx62     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            switch(r0) {
                case 100: goto L_0x00e2;
                case 101: goto L_0x00df;
                case 102: goto L_0x00dc;
                default: goto L_0x00d6;
            }     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
        L_0x00d6:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.DxDJysLV5r     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            goto L_0x00e4
        L_0x00d9:
            r0 = move-exception
            goto L_0x01fb
        L_0x00dc:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.HISPj7KHQ7     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            goto L_0x00e4
        L_0x00df:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.Wja3o2vx62     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            goto L_0x00e4
        L_0x00e2:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.eyd3OXAZgV     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
        L_0x00e4:
            r12.OyIbF7L6XB(r11)
            return r0
        L_0x00e8:
            r0 = move-exception
            goto L_0x0220
        L_0x00eb:
            boolean r6 = r14 instanceof com.moloco.sdk.internal.C6861OooOO0o     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r6 == 0) goto L_0x01ef
            com.moloco.sdk.internal.OooOO0o r14 = (com.moloco.sdk.internal.C6861OooOO0o) r14     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.Object r6 = r14.HISPj7KHQ7     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.io.File r6 = (java.io.File) r6     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.String r13 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.OyIbF7L6XB(r8)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.io.File r14 = new java.io.File     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r14.<init>(r6, r13)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            boolean r15 = r14.exists()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r15 == 0) goto L_0x014a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r15 = r10.eyd3OXAZgV     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r15.getClass()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            boolean r15 = r14.exists()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r15 == 0) goto L_0x012e
            java.io.File r15 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.OyIbF7L6XB(r14)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            boolean r15 = r15.exists()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r15 == 0) goto L_0x012e
            com.moloco.sdk.internal.MolocoLogger r16 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.String r17 = "MediaCacheRepository"
            java.lang.String r18 = "Media file was partially downloaded by ChunkedMediaDownloader. Deleting the file and redownloading"
            r19 = 0
            r20 = 0
            r21 = 12
            r22 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r14.delete()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            goto L_0x014a
        L_0x012e:
            com.moloco.sdk.internal.MolocoLogger r15 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.String r16 = "MediaCacheRepository"
            java.lang.String r17 = r5.concat(r8)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r18 = 0
            r19 = 0
            r20 = 12
            r21 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r0.<init>(r14)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r12.OyIbF7L6XB(r11)
            return r0
        L_0x014a:
            java.io.File r5 = new java.io.File     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.String r4 = r13.concat(r4)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r5.<init>(r6, r4)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            com.moloco.sdk.internal.MolocoLogger r15 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.String r16 = "MediaCacheRepository"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r4.<init>(r3)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            boolean r3 = r5.exists()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r4.append(r3)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r3 = 93
            r4.append(r3)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.String r17 = r4.toString()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r20 = 0
            r18 = 0
            r19 = 4
            com.moloco.sdk.internal.MolocoLogger.debug$default(r15, r16, r17, r18, r19, r20)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            boolean r3 = r5.exists()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r3 == 0) goto L_0x017e
            r5.delete()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
        L_0x017e:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.Wja3o2vx62 r3 = r10.Wja3o2vx62     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r1.a = r12     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r1.f6482b = r8     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r1.c = r14     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r1.d = r5     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r1.e = r9     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r3.getClass()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            kotlinx.coroutines.eyd3OXAZgV r4 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d$a r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d$a     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r6.<init>(r3, r8, r5, r11)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            java.lang.Object r3 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r4, r6, r1)     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            if (r3 != r7) goto L_0x019d
            return r7
        L_0x019d:
            r6 = r12
            r4 = r14
        L_0x019f:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.cWbN6pumKk r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.cWbN6pumKk) r3     // Catch:{ Exception -> 0x01dd }
            boolean r7 = r3 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS     // Catch:{ Exception -> 0x01dd }
            if (r7 == 0) goto L_0x01e9
            com.moloco.sdk.internal.MolocoLogger r3 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x01dd }
            java.lang.String r13 = "MediaCacheRepository"
            java.lang.String r14 = "Renaming tmp file to dst file"
            r17 = 0
            r15 = 0
            r16 = 4
            r12 = r3
            com.moloco.sdk.internal.MolocoLogger.debug$default(r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x01dd }
            boolean r5 = r5.renameTo(r4)     // Catch:{ Exception -> 0x01dd }
            if (r5 != 0) goto L_0x01e0
            java.lang.String r13 = "MediaCacheRepository"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01dd }
            r5.<init>(r0)     // Catch:{ Exception -> 0x01dd }
            boolean r0 = r4.exists()     // Catch:{ Exception -> 0x01dd }
            r5.append(r0)     // Catch:{ Exception -> 0x01dd }
            java.lang.String r14 = r5.toString()     // Catch:{ Exception -> 0x01dd }
            r15 = 0
            r16 = 0
            r17 = 12
            r18 = 0
            r12 = r3
            com.moloco.sdk.internal.MolocoLogger.info$default(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ Exception -> 0x01dd }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0oO     // Catch:{ Exception -> 0x01dd }
            r6.OyIbF7L6XB(r11)
            return r0
        L_0x01dd:
            r0 = move-exception
            r5 = r8
            goto L_0x01ed
        L_0x01e0:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS     // Catch:{ Exception -> 0x01dd }
            r0.<init>(r4)     // Catch:{ Exception -> 0x01dd }
            r6.OyIbF7L6XB(r11)
            return r0
        L_0x01e9:
            r6.OyIbF7L6XB(r11)
            return r3
        L_0x01ed:
            r8 = r5
            goto L_0x01fc
        L_0x01ef:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r0.<init>()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            throw r0     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
        L_0x01f5:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            r0.<init>()     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
            throw r0     // Catch:{ Exception -> 0x00d9, all -> 0x00e8 }
        L_0x01fb:
            r6 = r12
        L_0x01fc:
            com.moloco.sdk.internal.MolocoLogger r13 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ all -> 0x0034 }
            java.lang.String r14 = "MediaCacheRepository"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r3.<init>(r2)     // Catch:{ all -> 0x0034 }
            r3.append(r8)     // Catch:{ all -> 0x0034 }
            java.lang.String r15 = r3.toString()     // Catch:{ all -> 0x0034 }
            r19 = 0
            r17 = 0
            r18 = 8
            r16 = r0
            com.moloco.sdk.internal.MolocoLogger.error$default(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0034 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OooO00o.HISPj7KHQ7(r0)     // Catch:{ all -> 0x0034 }
            r6.OyIbF7L6XB(r11)
            return r0
        L_0x021f:
            r12 = r6
        L_0x0220:
            r12.OyIbF7L6XB(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
