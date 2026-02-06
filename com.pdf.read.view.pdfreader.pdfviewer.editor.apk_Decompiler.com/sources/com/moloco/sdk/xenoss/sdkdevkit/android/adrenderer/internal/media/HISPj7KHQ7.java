package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.error.Wja3o2vx62;
import com.moloco.sdk.internal.services.OooOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r;
import java.io.File;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O00o0.C7685OooOOo;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0O.OooOOO0;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;

public final class HISPj7KHQ7 {
    public final io.ktor.client.HISPj7KHQ7 DxDJysLV5r;
    public final OyIbF7L6XB HISPj7KHQ7;
    public final OooOOO Wja3o2vx62;
    public final Wja3o2vx62 eyd3OXAZgV;

    public HISPj7KHQ7(OyIbF7L6XB oyIbF7L6XB, OooOOO oooOOO, Wja3o2vx62 wja3o2vx62, io.ktor.client.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "mediaConfig");
        C8255OooO0o0.OooOOO0(oooOOO, "connectivityService");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "errorReportingService");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "httpClient");
        this.HISPj7KHQ7 = oyIbF7L6XB;
        this.Wja3o2vx62 = oooOOO;
        this.eyd3OXAZgV = wja3o2vx62;
        this.DxDJysLV5r = hISPj7KHQ7;
    }

    public static final void BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, File file, C9972eyd3OXAZgV eyd3oxazgv) {
        hISPj7KHQ7.getClass();
        String eyd3OXAZgV2 = eyd3oxazgv.HISPj7KHQ7().eyd3OXAZgV(OooOO0.OooO0OO());
        if (eyd3OXAZgV2 != null) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "ChunkedMediaDownloader", OooOO0.OooO0OO() + ": " + eyd3OXAZgV2, (Throwable) null, false, 12, (Object) null);
            OyIbF7L6XB.Oooo0o0(SJowARcXwM(file), eyd3OXAZgV2, eyd3OXAZgV.HISPj7KHQ7);
            return;
        }
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        MolocoLogger.warn$default(molocoLogger2, "ChunkedMediaDownloader", "No " + OooOO0.OooO0OO() + " in header", (Throwable) null, false, 12, (Object) null);
        SJowARcXwM(file).delete();
    }

    public static final Object DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, String str, long j, int i, String str2, C9872eyd3OXAZgV eyd3oxazgv) {
        hISPj7KHQ7.getClass();
        io.ktor.client.request.Wja3o2vx62 wja3o2vx62 = new io.ktor.client.request.Wja3o2vx62();
        io.ktor.client.request.eyd3OXAZgV.Wja3o2vx62(wja3o2vx62, str);
        C7685OooOOo.cWbN6pumKk(wja3o2vx62, new b$c(hISPj7KHQ7));
        io.ktor.client.request.eyd3OXAZgV.HISPj7KHQ7(wja3o2vx62, new b$d(j, hISPj7KHQ7, i, str2));
        wja3o2vx62.OooO0o0(OooOOO0.Get);
        return new io.ktor.client.statement.Wja3o2vx62(wja3o2vx62, hISPj7KHQ7.DxDJysLV5r).eyd3OXAZgV(eyd3oxazgv);
    }

    public static final R7N8DF4OVS HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, File file, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 hISPj7KHQ72) {
        hISPj7KHQ7.getClass();
        SJowARcXwM(file).delete();
        OyIbF7L6XB(file).delete();
        if (hISPj7KHQ72 != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV eyd3oxazgv = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV(file);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62 wja3o2vx62 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) hISPj7KHQ72;
            wja3o2vx62.HISPj7KHQ7 = eyd3oxazgv;
            Function1 function1 = wja3o2vx62.DxDJysLV5r;
            if (function1 != null) {
                function1.invoke(eyd3oxazgv);
            }
        }
        return new R7N8DF4OVS(file);
    }

    public static File OyIbF7L6XB(File file) {
        String parent = file.getParent();
        return new File(parent, file.getName() + ".range");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object R7N8DF4OVS(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r18, java.io.File r19, oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r20, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r21) {
        /*
            r0 = r18
            r1 = r21
            r18.getClass()
            boolean r2 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$e
            if (r2 == 0) goto L_0x001a
            r2 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$e r2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$e) r2
            int r3 = r2.f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x001a
            int r3 = r3 - r4
            r2.f = r3
            goto L_0x001f
        L_0x001a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$e r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$e
            r2.<init>(r0, r1)
        L_0x001f:
            java.lang.Object r1 = r2.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.f
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x0057
            if (r4 == r6) goto L_0x0045
            if (r4 != r5) goto L_0x003d
            java.lang.Object r0 = r2.c
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r0 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r0
            java.lang.Object r4 = r2.f6480b
            java.io.File r4 = (java.io.File) r4
            java.lang.Object r7 = r2.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x008e
        L_0x003d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0045:
            java.lang.Object r0 = r2.f6480b
            java.io.File r0 = (java.io.File) r0
            java.lang.Object r4 = r2.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r17 = r1
            r1 = r0
            r0 = r4
            r4 = r17
            goto L_0x006c
        L_0x0057:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r2.a = r0
            r1 = r19
            r2.f6480b = r1
            r2.f = r6
            r4 = r20
            java.lang.Object r4 = io.ktor.client.statement.HISPj7KHQ7.HISPj7KHQ7(r4, r2)
            if (r4 != r3) goto L_0x006c
            goto L_0x00e0
        L_0x006c:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r4 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r4
            r7 = r0
            r0 = r4
            r4 = r1
        L_0x0071:
            boolean r1 = r0.OooOo0O()
            if (r1 != 0) goto L_0x00de
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.OyIbF7L6XB r1 = r7.HISPj7KHQ7
            int r1 = r1.HISPj7KHQ7
            long r8 = (long) r1
            r10 = 2
            long r8 = r8 * r10
            r2.a = r7
            r2.f6480b = r4
            r2.c = r0
            r2.f = r5
            java.lang.Object r1 = r0.OooOo0(r8, r2)
            if (r1 != r3) goto L_0x008e
            goto L_0x00e0
        L_0x008e:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r1 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r1
        L_0x0090:
            boolean r8 = r1.OooOOoo()
            if (r8 != 0) goto L_0x0071
            byte[] r8 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0(r1)
            java.lang.String r9 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r9)
            java.io.FileOutputStream r9 = new java.io.FileOutputStream
            r9.<init>(r4, r6)
            r9.write(r8)     // Catch:{ all -> 0x00d5 }
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00d5 }
            r8 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r9, r8)
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r7.getClass()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "dst file length: "
            r8.<init>(r9)
            long r11 = r4.length()
            r8.append(r11)
            java.lang.String r9 = " bytes"
            r8.append(r9)
            java.lang.String r12 = r8.toString()
            r15 = 12
            r16 = 0
            java.lang.String r11 = "ChunkedMediaDownloader"
            r13 = 0
            r14 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r10, r11, r12, r13, r14, r15, r16)
            goto L_0x0090
        L_0x00d5:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch:{ all -> 0x00d8 }
        L_0x00d8:
            r0 = move-exception
            r2 = r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r9, r1)
            throw r2
        L_0x00de:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L_0x00e0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.R7N8DF4OVS(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7, java.io.File, oOOO0O0O.ooOOOoo0.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static File SJowARcXwM(File file) {
        String parent = file.getParent();
        return new File(parent, file.getName() + ".etag");
    }

    public static final cWbN6pumKk Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, File file, C9972eyd3OXAZgV eyd3oxazgv, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.HISPj7KHQ7 hISPj7KHQ72) {
        hISPj7KHQ7.getClass();
        int OooO0oo = eyd3oxazgv.R7N8DF4OVS().OooO0oo();
        if (400 <= OooO0oo && OooO0oo < 500) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.error$default(molocoLogger, "ChunkedMediaDownloader", "Failed to fetch media from url: " + io.ktor.client.statement.HISPj7KHQ7.DxDJysLV5r(eyd3oxazgv).getUrl() + ", status: " + eyd3oxazgv.R7N8DF4OVS(), (Throwable) null, false, 12, (Object) null);
            DxDJysLV5r dxDJysLV5r = DxDJysLV5r.BsUTWEAMAI;
            if (hISPj7KHQ72 == null) {
                return dxDJysLV5r;
            }
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) hISPj7KHQ72).HISPj7KHQ7(new DxDJysLV5r(dxDJysLV5r));
            return dxDJysLV5r;
        } else if (500 > OooO0oo || OooO0oo >= 600) {
            return new R7N8DF4OVS(file);
        } else {
            MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
            MolocoLogger.error$default(molocoLogger2, "ChunkedMediaDownloader", "Failed to fetch media from url: " + io.ktor.client.statement.HISPj7KHQ7.DxDJysLV5r(eyd3oxazgv).getUrl() + ", status: " + eyd3oxazgv.R7N8DF4OVS(), (Throwable) null, false, 12, (Object) null);
            DxDJysLV5r dxDJysLV5r2 = DxDJysLV5r.SJowARcXwM;
            if (hISPj7KHQ72 == null) {
                return dxDJysLV5r2;
            }
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.Wja3o2vx62) hISPj7KHQ72).HISPj7KHQ7(new DxDJysLV5r(dxDJysLV5r2));
            return dxDJysLV5r2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object eyd3OXAZgV(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r16, java.io.File r17, oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r18, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r19) {
        /*
            r0 = r16
            r1 = r18
            r2 = r19
            r16.getClass()
            boolean r3 = r2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$a
            if (r3 == 0) goto L_0x001c
            r3 = r2
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$a r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$a) r3
            int r4 = r3.f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001c
            int r4 = r4 - r5
            r3.f = r4
            goto L_0x0021
        L_0x001c:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$a r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$a
            r3.<init>(r0, r2)
        L_0x0021:
            java.lang.Object r2 = r3.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.f
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L_0x005c
            if (r5 == r7) goto L_0x0048
            if (r5 != r6) goto L_0x0040
            java.lang.Object r0 = r3.c
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r0 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r0
            java.lang.Object r1 = r3.f6477b
            java.io.File r1 = (java.io.File) r1
            java.lang.Object r3 = r3.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x00b6
        L_0x0040:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0048:
            java.lang.Object r0 = r3.c
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r0 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r0
            java.lang.Object r1 = r3.f6477b
            java.io.File r1 = (java.io.File) r1
            java.lang.Object r5 = r3.a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7 r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r15 = r2
            r2 = r0
            r0 = r5
            r5 = r15
            goto L_0x0098
        L_0x005c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            com.moloco.sdk.internal.MolocoLogger r2 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r13 = 12
            r14 = 0
            java.lang.String r9 = "ChunkedMediaDownloader"
            java.lang.String r10 = "Range header not supported, downloading full file"
            r11 = 0
            r12 = 0
            r8 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r8, r9, r10, r11, r12, r13, r14)
            boolean r5 = r17.exists()
            if (r5 == 0) goto L_0x0084
            r13 = 12
            r14 = 0
            java.lang.String r9 = "ChunkedMediaDownloader"
            java.lang.String r10 = "Deleting existing file and fully re-downloading it"
            r11 = 0
            r12 = 0
            r8 = r2
            com.moloco.sdk.internal.MolocoLogger.info$default(r8, r9, r10, r11, r12, r13, r14)
            r17.delete()
        L_0x0084:
            r3.a = r0
            r2 = r17
            r3.f6477b = r2
            r3.c = r1
            r3.f = r7
            java.lang.Object r5 = io.ktor.client.statement.HISPj7KHQ7.HISPj7KHQ7(r1, r3)
            if (r5 != r4) goto L_0x0095
            goto L_0x00f3
        L_0x0095:
            r15 = r2
            r2 = r1
            r1 = r15
        L_0x0098:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r5 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r5
            oOOO0O0O.oO0O0oo0.Wja3o2vx62 r7 = io.ktor.util.cio.HISPj7KHQ7.HISPj7KHQ7(r1)
            r3.a = r0
            r3.f6477b = r1
            r3.c = r2
            r3.f = r6
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r3 = io.ktor.utils.io.DxDJysLV5r.DxDJysLV5r(r5, r7, r8, r3)
            if (r3 != r4) goto L_0x00b2
            goto L_0x00f3
        L_0x00b2:
            r15 = r3
            r3 = r0
            r0 = r2
            r2 = r15
        L_0x00b6:
            java.lang.Number r2 = (java.lang.Number) r2
            long r4 = r2.longValue()
            com.moloco.sdk.internal.MolocoLogger r6 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r3.getClass()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Downloaded full response: "
            r2.<init>(r3)
            java.lang.Long r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.o000oOoO(r0)
            r2.append(r0)
            java.lang.String r0 = " and saved to disk: "
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = " bytes, file size: "
            r2.append(r0)
            long r0 = r1.length()
            r2.append(r0)
            java.lang.String r8 = r2.toString()
            r11 = 12
            r12 = 0
            java.lang.String r7 = "ChunkedMediaDownloader"
            r9 = 0
            r10 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L_0x00f3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7.eyd3OXAZgV(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.HISPj7KHQ7, java.io.File, oOOO0O0O.ooOOOoo0.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final boolean cWbN6pumKk(File file) {
        return file.exists() && !OyIbF7L6XB(file).exists();
    }
}
