package com.grow.pdfpro.ui.activities;

import android.net.Uri;
import android.widget.Toast;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.pdfpro.ui.activities.ShareImageActivity$loadPdfThumbnails$1", f = "ShareImageActivity.kt", l = {375}, m = "invokeSuspend")
final class ShareImageActivity$loadPdfThumbnails$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ ShareImageActivity this$0;

    @C8241eyd3OXAZgV(c = "com.grow.pdfpro.ui.activities.ShareImageActivity$loadPdfThumbnails$1$1", f = "ShareImageActivity.kt", l = {386}, m = "invokeSuspend")
    /* renamed from: com.grow.pdfpro.ui.activities.ShareImageActivity$loadPdfThumbnails$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(shareImageActivity2, uri, eyd3oxazgv);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v25, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: java.io.Closeable} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: android.os.ParcelFileDescriptor} */
        /* JADX WARNING: Can't wrap try/catch for region: R(3:57|58|(1:60)(1:61)) */
        /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
            r0 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7;
            r0 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7;
            r2 = new com.grow.pdfpro.ui.activities.ShareImageActivity$loadPdfThumbnails$1$1$1$document$1(r14, (oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super com.grow.pdfpro.ui.activities.ShareImageActivity$loadPdfThumbnails$1$1$1$document$1>) null);
            r1.L$0 = r13;
            r1.label = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x0162, code lost:
            if (kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r0, r2, r1) == r3) goto L_0x0164;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:0x0164, code lost:
            return r3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x0165, code lost:
            r2 = r13;
         */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x014f */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0083 A[Catch:{ all -> 0x0057 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                r19 = this;
                r1 = r19
                r2 = 1
                java.lang.String r0 = "pdf_thumbnails/"
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r1.label
                r5 = 0
                if (r4 == 0) goto L_0x0025
                if (r4 != r2) goto L_0x001d
                java.lang.Object r0 = r1.L$0
                r2 = r0
                java.io.Closeable r2 = (java.io.Closeable) r2
                kotlin.Wja3o2vx62.Wja3o2vx62(r20)     // Catch:{ all -> 0x0018 }
                goto L_0x0166
            L_0x0018:
                r0 = move-exception
                r13 = r2
            L_0x001a:
                r2 = r0
                goto L_0x016d
            L_0x001d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r2)
                throw r0
            L_0x0025:
                kotlin.Wja3o2vx62.Wja3o2vx62(r20)
                com.shockwave.pdfium.PdfiumCore r4 = new com.shockwave.pdfium.PdfiumCore
                com.grow.pdfpro.ui.activities.ShareImageActivity r6 = r4
                r4.<init>(r6)
                com.grow.pdfpro.ui.activities.ShareImageActivity r6 = r4
                android.content.ContentResolver r6 = r6.getContentResolver()
                android.net.Uri r7 = r5
                java.lang.String r8 = "r"
                android.os.ParcelFileDescriptor r13 = r6.openFileDescriptor(r7, r8)
                if (r13 == 0) goto L_0x0174
                com.grow.pdfpro.ui.activities.ShareImageActivity r14 = r4
                java.lang.String r6 = r14.password     // Catch:{ Exception -> 0x014f }
                if (r6 == 0) goto L_0x0059
                int r6 = r6.length()     // Catch:{ Exception -> 0x014f }
                if (r6 != 0) goto L_0x004e
                goto L_0x0059
            L_0x004e:
                java.lang.String r6 = r14.password     // Catch:{ Exception -> 0x014f }
                oOOO0O0O.oO00Oo00.HISPj7KHQ7 r3 = r4.SJowARcXwM(r13, r6)     // Catch:{ Exception -> 0x014f }
                goto L_0x005d
            L_0x0057:
                r0 = move-exception
                goto L_0x001a
            L_0x0059:
                oOOO0O0O.oO00Oo00.HISPj7KHQ7 r3 = r4.SJowARcXwM(r13, r5)     // Catch:{ Exception -> 0x014f }
            L_0x005d:
                int r15 = r4.BsUTWEAMAI(r3)     // Catch:{ all -> 0x0057 }
                java.io.File r12 = new java.io.File     // Catch:{ all -> 0x0057 }
                java.io.File r6 = r14.getCacheDir()     // Catch:{ all -> 0x0057 }
                java.lang.String r7 = r14.fileName     // Catch:{ all -> 0x0057 }
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0057 }
                r8.<init>(r0)     // Catch:{ all -> 0x0057 }
                r8.append(r7)     // Catch:{ all -> 0x0057 }
                java.lang.String r0 = r8.toString()     // Catch:{ all -> 0x0057 }
                r12.<init>(r6, r0)     // Catch:{ all -> 0x0057 }
                oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo00o(r12)     // Catch:{ all -> 0x0057 }
                r12.mkdirs()     // Catch:{ all -> 0x0057 }
                r0 = 0
            L_0x0081:
                if (r0 >= r15) goto L_0x0145
                java.lang.String r6 = r12.getPath()     // Catch:{ all -> 0x0057 }
                int r11 = r0 + 1
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0057 }
                r7.<init>()     // Catch:{ all -> 0x0057 }
                r7.append(r6)     // Catch:{ all -> 0x0057 }
                java.lang.String r6 = "/page-"
                r7.append(r6)     // Catch:{ all -> 0x0057 }
                r7.append(r11)     // Catch:{ all -> 0x0057 }
                java.lang.String r6 = ".jpg"
                r7.append(r6)     // Catch:{ all -> 0x0057 }
                java.lang.String r10 = r7.toString()     // Catch:{ all -> 0x0057 }
                java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0135 }
                r9.<init>(r10)     // Catch:{ Exception -> 0x0135 }
                r4.OyIbF7L6XB(r3, r0)     // Catch:{ all -> 0x0127 }
                int r6 = r4.cWbN6pumKk(r3, r0)     // Catch:{ all -> 0x0127 }
                int r8 = r6 / 2
                int r6 = r4.R7N8DF4OVS(r3, r0)     // Catch:{ all -> 0x0127 }
                int r7 = r6 / 2
                android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ all -> 0x0127 }
                android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r8, r7, r6)     // Catch:{ all -> 0x0127 }
                java.lang.String r2 = "createBitmap(...)"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r2)     // Catch:{ all -> 0x0127 }
                r2 = 1
                r20 = r6
                r6 = r4
                r16 = r7
                r7 = r3
                r17 = r8
                r8 = r20
                r5 = r9
                r9 = r0
                r18 = r10
                r10 = r17
                r17 = r11
                r11 = r16
                r16 = r12
                r12 = r2
                r6.OooO00o(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0124 }
                android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ all -> 0x0124 }
                r6 = 85
                r7 = r20
                r7.compress(r2, r6, r5)     // Catch:{ all -> 0x0124 }
                java.util.ArrayList r2 = r14.listPdfPages     // Catch:{ all -> 0x0124 }
                oOOO0O0O.o0oooooO.HISPj7KHQ7 r6 = new oOOO0O0O.o0oooooO.HISPj7KHQ7     // Catch:{ all -> 0x0124 }
                java.io.File r8 = new java.io.File     // Catch:{ all -> 0x0124 }
                r9 = r18
                r8.<init>(r9)     // Catch:{ all -> 0x0124 }
                android.net.Uri r8 = android.net.Uri.fromFile(r8)     // Catch:{ all -> 0x0124 }
                r6.<init>(r8, r0)     // Catch:{ all -> 0x0124 }
                r2.add(r6)     // Catch:{ all -> 0x0124 }
                java.lang.String r0 = r14.TAG     // Catch:{ all -> 0x0124 }
                java.util.ArrayList r2 = r14.listPdfPages     // Catch:{ all -> 0x0124 }
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0124 }
                r6.<init>()     // Catch:{ all -> 0x0124 }
                java.lang.String r8 = "loadPdfThumbnails: "
                r6.append(r8)     // Catch:{ all -> 0x0124 }
                r6.append(r2)     // Catch:{ all -> 0x0124 }
                java.lang.String r2 = r6.toString()     // Catch:{ all -> 0x0124 }
                android.util.Log.e(r0, r2)     // Catch:{ all -> 0x0124 }
                r7.recycle()     // Catch:{ all -> 0x0124 }
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0124 }
                r2 = 0
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r2)     // Catch:{ Exception -> 0x0122 }
                goto L_0x013d
            L_0x0122:
                r0 = move-exception
                goto L_0x013a
            L_0x0124:
                r0 = move-exception
            L_0x0125:
                r2 = r0
                goto L_0x012e
            L_0x0127:
                r0 = move-exception
                r5 = r9
                r17 = r11
                r16 = r12
                goto L_0x0125
            L_0x012e:
                throw r2     // Catch:{ all -> 0x012f }
            L_0x012f:
                r0 = move-exception
                r6 = r0
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r2)     // Catch:{ Exception -> 0x0122 }
                throw r6     // Catch:{ Exception -> 0x0122 }
            L_0x0135:
                r0 = move-exception
                r17 = r11
                r16 = r12
            L_0x013a:
                r0.printStackTrace()     // Catch:{ all -> 0x0057 }
            L_0x013d:
                r12 = r16
                r0 = r17
                r2 = 1
                r5 = 0
                goto L_0x0081
            L_0x0145:
                r4.DxDJysLV5r(r3)     // Catch:{ all -> 0x0057 }
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0057 }
                r2 = 0
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r13, r2)
                goto L_0x0174
            L_0x014f:
                int r0 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7     // Catch:{ all -> 0x0057 }
                oOOO0O0O.oO0oOoO0.o00O0O r0 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7     // Catch:{ all -> 0x0057 }
                com.grow.pdfpro.ui.activities.ShareImageActivity$loadPdfThumbnails$1$1$1$document$1 r2 = new com.grow.pdfpro.ui.activities.ShareImageActivity$loadPdfThumbnails$1$1$1$document$1     // Catch:{ all -> 0x0057 }
                r4 = 0
                r2.<init>(r14, r4)     // Catch:{ all -> 0x0057 }
                r1.L$0 = r13     // Catch:{ all -> 0x0057 }
                r4 = 1
                r1.label = r4     // Catch:{ all -> 0x0057 }
                java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r0, r2, r1)     // Catch:{ all -> 0x0057 }
                if (r0 != r3) goto L_0x0165
                return r3
            L_0x0165:
                r2 = r13
            L_0x0166:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0018 }
                r3 = 0
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r3)
                return r0
            L_0x016d:
                throw r2     // Catch:{ all -> 0x016e }
            L_0x016e:
                r0 = move-exception
                r3 = r0
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r13, r2)
                throw r3
            L_0x0174:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.grow.pdfpro.ui.activities.ShareImageActivity$loadPdfThumbnails$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareImageActivity$loadPdfThumbnails$1(ShareImageActivity shareImageActivity, Uri uri, C9872eyd3OXAZgV<? super ShareImageActivity$loadPdfThumbnails$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = shareImageActivity;
        this.$uri = uri;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ShareImageActivity$loadPdfThumbnails$1(this.this$0, this.$uri, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        ShareImageActivity shareImageActivity;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            eyd3OXAZgV Wja3o2vx62 = C8374OooOooO.Wja3o2vx62();
            final ShareImageActivity shareImageActivity2 = this.this$0;
            final Uri uri = this.$uri;
            AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (HISPj7KHQ7.OooO0Oo(Wja3o2vx62, r1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this.this$0, "Failed to load PDF thumbnails", 0).show();
                shareImageActivity = this.this$0;
                int i2 = ShareImageActivity.o0000OOO;
            } catch (Throwable th) {
                ShareImageActivity shareImageActivity3 = this.this$0;
                int i3 = ShareImageActivity.o0000OOO;
                shareImageActivity3.OooOOO(false);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!this.this$0.listPdfPages.isEmpty()) {
            ShareImageActivity.OooOO0o(this.this$0);
            this.this$0.finishLoad = true;
        }
        shareImageActivity = this.this$0;
        shareImageActivity.OooOOO(false);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ShareImageActivity$loadPdfThumbnails$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
