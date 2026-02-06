package com.artifex.mupdfdemo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import com.artifex.mupdfdemo.Annotation;
import com.itextpdf.text.pdf.PdfObject;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.File;
import java.util.ArrayList;

public class MuPDFCore {
    private static final boolean gs_so_available = false;
    private int displayPages = 1;
    private byte[] fileBuffer;
    private final String file_format;
    private long globals;
    private final boolean isUnencryptedPDF;
    private String mFileName;
    private int numPages = -1;
    private float pageHeight;
    private float pageWidth;
    private final boolean wasOpenedFromBuffer;

    /* renamed from: com.artifex.mupdfdemo.MuPDFCore$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$artifex$mupdfdemo$WidgetType;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.artifex.mupdfdemo.WidgetType[] r0 = com.artifex.mupdfdemo.WidgetType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$artifex$mupdfdemo$WidgetType = r0
                com.artifex.mupdfdemo.WidgetType r1 = com.artifex.mupdfdemo.WidgetType.TEXT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$artifex$mupdfdemo$WidgetType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.artifex.mupdfdemo.WidgetType r1 = com.artifex.mupdfdemo.WidgetType.LISTBOX     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$artifex$mupdfdemo$WidgetType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.artifex.mupdfdemo.WidgetType r1 = com.artifex.mupdfdemo.WidgetType.COMBOBOX     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$artifex$mupdfdemo$WidgetType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.artifex.mupdfdemo.WidgetType r1 = com.artifex.mupdfdemo.WidgetType.SIGNATURE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.MuPDFCore.AnonymousClass1.<clinit>():void");
        }
    }

    public class Cookie {
        /* access modifiers changed from: private */
        public final long cookiePtr;

        public Cookie() {
            long createCookie = MuPDFCore.this.createCookie();
            this.cookiePtr = createCookie;
            if (createCookie == 0) {
                Log.e(getClass().getSimpleName(), "this.cookiePtr == 0");
            }
        }

        public void abort() {
            MuPDFCore.this.abortCookie(this.cookiePtr);
        }

        public void destroy() {
            MuPDFCore.this.destroyCookie(this.cookiePtr);
        }
    }

    static {
        System.loadLibrary("mupdf");
    }

    public MuPDFCore(Context context, String str) throws Exception {
        this.mFileName = str;
        long openFile = openFile(str);
        this.globals = openFile;
        if (openFile != 0) {
            this.file_format = fileFormatInternal();
            this.isUnencryptedPDF = isUnencryptedPDFInternal();
            this.wasOpenedFromBuffer = false;
            return;
        }
        throw new Exception(String.format(context.getString(R.string.cannot_open_file_Path), new Object[]{str}));
    }

    private native void addInkAnnotationInternal(PointF[][] pointFArr);

    private native void addMarkupAnnotationInternal(PointF[] pointFArr, int i);

    private native boolean authenticatePasswordInternal(String str);

    private native String checkFocusedSignatureInternal();

    private native int controlSepOnPageInternal(int i, int i2, boolean z);

    private native int countPagesInternal();

    private synchronized int countPagesSynchronized() {
        return countPagesInternal();
    }

    private native void deleteAnnotationInternal(int i);

    private native void destroying();

    private native void drawPage(Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6, long j);

    private native void endProofInternal(String str);

    private native String fileFormatInternal();

    private native Annotation[] getAnnotationsInternal(int i);

    private native String[] getFocusedWidgetChoiceOptions();

    private native String[] getFocusedWidgetChoiceSelected();

    private native int getFocusedWidgetSignatureState();

    private native String getFocusedWidgetTextInternal();

    private native int getFocusedWidgetTypeInternal();

    private native int getNumSepsOnPageInternal(int i);

    private native float getPageHeight();

    private native LinkInfo[] getPageLinksInternal(int i);

    private native float getPageWidth();

    private native Separation getSepInternal(int i, int i2);

    private native RectF[] getWidgetAreasInternal(int i);

    private void gotoPage(int i) {
        int i2 = this.numPages;
        if (i > i2 - 1) {
            i = i2 - 1;
        } else if (i < 0) {
            i = 0;
        }
        gotoPageInternal(i);
        this.pageWidth = getPageWidth();
        this.pageHeight = getPageHeight();
    }

    private native void gotoPageInternal(int i);

    public static boolean gprfSupported() {
        return false;
    }

    private static native boolean gprfSupportedInternal();

    private native boolean hasChangesInternal();

    private native boolean hasOutlineInternal();

    private native boolean isUnencryptedPDFInternal();

    private native boolean needsPasswordInternal();

    private native long openBuffer(String str);

    private native long openFile(String str);

    private native int passClickEventInternal(int i, float f, float f2);

    private native void replyToAlertInternal(MuPDFAlertInternal muPDFAlertInternal);

    private native void saveInternal();

    private native RectF[] searchPage(String str);

    private native void setFocusedWidgetChoiceSelectedInternal(String[] strArr);

    private native int setFocusedWidgetTextInternal(String str);

    private native boolean signFocusedSignatureInternal(String str, String str2);

    private native void startAlertsInternal();

    private native String startProofInternal(int i);

    private native void stopAlertsInternal();

    private native TextChar[][][][] text();

    private native byte[] textAsHtml();

    private native void updatePageInternal(Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j);

    private native MuPDFAlertInternal waitForAlertInternal();

    public native void abortCookie(long j);

    public synchronized void addInkAnnotation(int i, PointF[][] pointFArr) {
        gotoPage(i);
        addInkAnnotationInternal(pointFArr);
    }

    public synchronized void addMarkupAnnotation(int i, PointF[] pointFArr, Annotation.Type type) {
        gotoPage(i);
        addMarkupAnnotationInternal(pointFArr, type.ordinal());
    }

    public synchronized boolean authenticatePassword(String str) {
        return authenticatePasswordInternal(str);
    }

    public boolean canProof() {
        return fileFormat().contains(PdfObject.TEXT_PDFDOCENCODING);
    }

    public synchronized String checkFocusedSignature() {
        return checkFocusedSignatureInternal();
    }

    public synchronized int controlSepOnPage(int i, int i2, boolean z) {
        return controlSepOnPageInternal(i, i2, z);
    }

    public int countDisplays() {
        int countPages = countPages();
        return countPages % 2 == 0 ? (countPages / 2) + 1 : countPages / 2;
    }

    public int countPages() {
        if (this.numPages < 0) {
            this.numPages = countPagesSynchronized();
        }
        if (this.displayPages == 1) {
            return this.numPages;
        }
        int i = this.numPages;
        return (i % 2 == 0 ? i / 2 : i / 2) + 1;
    }

    public int countSinglePages() {
        return this.numPages;
    }

    public native long createCookie();

    public synchronized void deleteAnnotation(int i, int i2) {
        gotoPage(i);
        deleteAnnotationInternal(i2);
    }

    public native void destroyCookie(long j);

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public synchronized void drawPage(android.graphics.Bitmap r23, int r24, int r25, int r26, int r27, int r28, int r29, int r30, com.artifex.mupdfdemo.MuPDFCore.Cookie r31) {
        /*
            r22 = this;
            r11 = r22
            r0 = r23
            r1 = r24
            r12 = r30
            monitor-enter(r22)
            monitor-enter(r22)     // Catch:{ all -> 0x0163 }
            if (r0 == 0) goto L_0x015e
            r13 = 0
            boolean r2 = r23.isRecycled()     // Catch:{ OutOfMemoryError -> 0x0154 }
            if (r2 == 0) goto L_0x0015
            goto L_0x015e
        L_0x0015:
            android.graphics.Canvas r14 = new android.graphics.Canvas     // Catch:{ OutOfMemoryError -> 0x0154 }
            r14.<init>(r0)     // Catch:{ OutOfMemoryError -> 0x0154 }
            r14.drawColor(r13)     // Catch:{ OutOfMemoryError -> 0x0154 }
            int r2 = r11.displayPages     // Catch:{ OutOfMemoryError -> 0x0154 }
            r3 = 1
            if (r2 != r3) goto L_0x0049
            r11.gotoPage(r1)     // Catch:{ OutOfMemoryError -> 0x0041 }
            long r9 = r31.cookiePtr     // Catch:{ OutOfMemoryError -> 0x0041 }
            r1 = r22
            r2 = r23
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r1.drawPage(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ OutOfMemoryError -> 0x0041 }
            goto L_0x015b
        L_0x003e:
            r0 = move-exception
            goto L_0x0161
        L_0x0041:
            r14.drawColor(r13)     // Catch:{ OutOfMemoryError -> 0x0046 }
            goto L_0x015b
        L_0x0046:
            r1 = r13
            goto L_0x0158
        L_0x0049:
            if (r1 != 0) goto L_0x004d
            r1 = r13
            goto L_0x0050
        L_0x004d:
            int r1 = r1 * 2
            int r1 = r1 - r3
        L_0x0050:
            int r15 = r1 + 1
            int r9 = r25 / 2
            int r16 = r25 - r9
            int r2 = r9 - r27
            int r2 = java.lang.Math.min(r9, r2)     // Catch:{ OutOfMemoryError -> 0x0154 }
            int r10 = java.lang.Math.max(r2, r13)     // Catch:{ OutOfMemoryError -> 0x0154 }
            int r8 = r29 - r10
            android.graphics.Paint r7 = new android.graphics.Paint     // Catch:{ OutOfMemoryError -> 0x0154 }
            r7.<init>(r3)     // Catch:{ OutOfMemoryError -> 0x0154 }
            int r2 = r11.numPages     // Catch:{ OutOfMemoryError -> 0x00a2 }
            int r2 = r2 - r3
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r6 = 0
            if (r1 != r2) goto L_0x00a5
            r14.drawColor(r3)     // Catch:{ OutOfMemoryError -> 0x00a2 }
            if (r10 <= 0) goto L_0x015b
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ OutOfMemoryError -> 0x00a2 }
            android.graphics.Bitmap r15 = android.graphics.Bitmap.createBitmap(r10, r12, r2)     // Catch:{ OutOfMemoryError -> 0x00a2 }
            r11.gotoPage(r1)     // Catch:{ OutOfMemoryError -> 0x00a2 }
            long r16 = r31.cookiePtr     // Catch:{ OutOfMemoryError -> 0x00a2 }
            r5 = 0
            r1 = r22
            r2 = r15
            r3 = r9
            r4 = r26
            r9 = r6
            r6 = r28
            r8 = r7
            r7 = r10
            r10 = r8
            r8 = r30
            r13 = r9
            r12 = r10
            r9 = r16
            r1.drawPage(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ OutOfMemoryError -> 0x009f }
            r14.drawBitmap(r15, r13, r13, r12)     // Catch:{ OutOfMemoryError -> 0x009f }
            r15.recycle()     // Catch:{ OutOfMemoryError -> 0x009f }
            goto L_0x015b
        L_0x009f:
            r0 = 0
            goto L_0x014c
        L_0x00a2:
            r0 = r13
            goto L_0x014c
        L_0x00a5:
            r13 = r6
            if (r1 != 0) goto L_0x00de
            r14.drawColor(r3)     // Catch:{ OutOfMemoryError -> 0x009f }
            if (r8 <= 0) goto L_0x015b
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ OutOfMemoryError -> 0x009f }
            android.graphics.Bitmap r15 = android.graphics.Bitmap.createBitmap(r8, r12, r2)     // Catch:{ OutOfMemoryError -> 0x009f }
            r11.gotoPage(r1)     // Catch:{ OutOfMemoryError -> 0x009f }
            if (r10 != 0) goto L_0x00bc
            int r1 = r27 - r9
            r5 = r1
            goto L_0x00bd
        L_0x00bc:
            r5 = 0
        L_0x00bd:
            long r18 = r31.cookiePtr     // Catch:{ OutOfMemoryError -> 0x009f }
            r1 = r22
            r2 = r15
            r3 = r16
            r4 = r26
            r6 = r28
            r9 = r7
            r7 = r8
            r8 = r30
            r0 = r9
            r12 = r10
            r9 = r18
            r1.drawPage(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ OutOfMemoryError -> 0x009f }
            float r1 = (float) r12     // Catch:{ OutOfMemoryError -> 0x009f }
            r14.drawBitmap(r15, r1, r13, r0)     // Catch:{ OutOfMemoryError -> 0x009f }
            r15.recycle()     // Catch:{ OutOfMemoryError -> 0x009f }
            goto L_0x015b
        L_0x00de:
            r0 = r7
            if (r10 <= 0) goto L_0x0112
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ OutOfMemoryError -> 0x009f }
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r10, r12, r2)     // Catch:{ OutOfMemoryError -> 0x009f }
            r11.gotoPage(r1)     // Catch:{ OutOfMemoryError -> 0x009f }
            long r18 = r31.cookiePtr     // Catch:{ OutOfMemoryError -> 0x009f }
            r1 = r22
            r2 = r7
            r3 = r9
            r4 = r26
            r5 = r27
            r6 = r28
            r24 = r15
            r15 = r7
            r7 = r10
            r20 = r8
            r8 = r30
            r17 = r9
            r21 = r10
            r9 = r18
            r1.drawPage(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ OutOfMemoryError -> 0x009f }
            r14.drawBitmap(r15, r13, r13, r0)     // Catch:{ OutOfMemoryError -> 0x009f }
            r15.recycle()     // Catch:{ OutOfMemoryError -> 0x009f }
            r7 = r20
            goto L_0x0119
        L_0x0112:
            r17 = r9
            r21 = r10
            r24 = r15
            r7 = r8
        L_0x0119:
            if (r7 <= 0) goto L_0x015b
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ OutOfMemoryError -> 0x009f }
            android.graphics.Bitmap r15 = android.graphics.Bitmap.createBitmap(r7, r12, r1)     // Catch:{ OutOfMemoryError -> 0x009f }
            r1 = r24
            r11.gotoPage(r1)     // Catch:{ OutOfMemoryError -> 0x009f }
            r9 = r21
            if (r9 != 0) goto L_0x012e
            int r1 = r27 - r17
            r5 = r1
            goto L_0x012f
        L_0x012e:
            r5 = 0
        L_0x012f:
            long r18 = r31.cookiePtr     // Catch:{ OutOfMemoryError -> 0x009f }
            r1 = r22
            r2 = r15
            r3 = r16
            r4 = r26
            r6 = r28
            r8 = r30
            r12 = r9
            r9 = r18
            r1.drawPage(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ OutOfMemoryError -> 0x009f }
            float r1 = (float) r12     // Catch:{ OutOfMemoryError -> 0x009f }
            r14.drawBitmap(r15, r1, r13, r0)     // Catch:{ OutOfMemoryError -> 0x009f }
            r15.recycle()     // Catch:{ OutOfMemoryError -> 0x009f }
            goto L_0x015b
        L_0x014c:
            r14.drawColor(r0)     // Catch:{ OutOfMemoryError -> 0x0150 }
            goto L_0x015b
        L_0x0150:
            r1 = r0
            r0 = r23
            goto L_0x0158
        L_0x0154:
            r0 = r23
            goto L_0x0046
        L_0x0158:
            r0.eraseColor(r1)     // Catch:{ all -> 0x003e }
        L_0x015b:
            monitor-exit(r22)     // Catch:{ all -> 0x003e }
            monitor-exit(r22)
            return
        L_0x015e:
            monitor-exit(r22)     // Catch:{ all -> 0x003e }
            monitor-exit(r22)
            return
        L_0x0161:
            monitor-exit(r22)     // Catch:{ all -> 0x003e }
            throw r0     // Catch:{ all -> 0x0163 }
        L_0x0163:
            r0 = move-exception
            monitor-exit(r22)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.MuPDFCore.drawPage(android.graphics.Bitmap, int, int, int, int, int, int, int, com.artifex.mupdfdemo.MuPDFCore$Cookie):void");
    }

    public synchronized void drawPageSynchrinized(int i, Bitmap bitmap, int i2, int i3, int i4, int i5, int i6, int i7) {
        gotoPage(i);
        drawPage(bitmap, i2, i3, i4, i5, i6, i7, 0);
    }

    public synchronized void drawSinglePage(int i, Bitmap bitmap, int i2, int i3) {
        drawPageSynchrinized(i, bitmap, i2, i3, 0, 0, i2, i3);
    }

    public synchronized void endProof(String str) {
        endProofInternal(str);
    }

    public String fileFormat() {
        return this.file_format;
    }

    public synchronized Annotation[] getAnnoations(int i) {
        return getAnnotationsInternal(i);
    }

    public int getDisplayPages() {
        return this.displayPages;
    }

    public String getFileDirectory() {
        return new File(getFileName()).getParent();
    }

    public String getFileName() {
        return this.mFileName;
    }

    public synchronized int getNumSepsOnPage(int i) {
        return getNumSepsOnPageInternal(i);
    }

    public synchronized LinkInfo[] getPageLinks(int i) {
        LinkInfo[] linkInfoArr;
        int i2;
        LinkInfo[] pageLinksInternal;
        if (this.displayPages == 1) {
            return getPageLinksInternal(i);
        }
        int i3 = 0;
        LinkInfo[] linkInfoArr2 = new LinkInfo[0];
        LinkInfo[] linkInfoArr3 = new LinkInfo[0];
        int i4 = i * 2;
        int i5 = i4 - 1;
        int countPages = countPages() * 2;
        if (i5 <= 0 || (linkInfoArr = getPageLinksInternal(i5)) == null) {
            linkInfoArr = linkInfoArr2;
            i2 = 0;
        } else {
            i2 = linkInfoArr.length;
        }
        if (i4 < countPages && (pageLinksInternal = getPageLinksInternal(i4)) != null) {
            i2 += pageLinksInternal.length;
            linkInfoArr3 = pageLinksInternal;
        }
        LinkInfo[] linkInfoArr4 = new LinkInfo[i2];
        System.arraycopy(linkInfoArr, 0, linkInfoArr4, 0, linkInfoArr.length);
        int length = linkInfoArr.length;
        while (i3 < linkInfoArr3.length) {
            LinkInfo linkInfo = linkInfoArr3[i3];
            RectF rectF = linkInfo.rect;
            float f = rectF.left;
            float f2 = this.pageWidth;
            rectF.left = f + f2;
            rectF.right += f2;
            linkInfoArr4[length] = linkInfo;
            i3++;
            length++;
        }
        return linkInfoArr4;
    }

    public synchronized PointF getPageSize(int i) {
        if (this.displayPages == 1) {
            gotoPage(i);
            return new PointF(this.pageWidth, this.pageHeight);
        }
        gotoPage(i);
        if (i == this.numPages - 1 || i == 0) {
            return new PointF(this.pageWidth * 2.0f, this.pageHeight);
        }
        float f = this.pageWidth;
        float f2 = this.pageHeight;
        gotoPage(i + 1);
        return new PointF(this.pageWidth + f, Math.max(f2, this.pageHeight));
    }

    public synchronized Separation getSep(int i, int i2) {
        return getSepInternal(i, i2);
    }

    public synchronized PointF getSinglePageSize(int i) {
        gotoPage(i);
        return new PointF(this.pageWidth, this.pageHeight);
    }

    public synchronized RectF[] getWidgetAreas(int i) {
        return getWidgetAreasInternal(i);
    }

    public synchronized boolean hasChanges() {
        return hasChangesInternal();
    }

    public synchronized boolean hasOutline() {
        return hasOutlineInternal();
    }

    public synchronized byte[] html(int i) {
        gotoPage(i);
        return textAsHtml();
    }

    public boolean isUnencryptedPDF() {
        return this.isUnencryptedPDF;
    }

    public native boolean javascriptSupported();

    public synchronized boolean needsPassword() {
        return needsPasswordInternal();
    }

    public synchronized void onDestroy() {
        destroying();
        this.globals = 0;
    }

    public synchronized PassClickResult passClickEvent(int i, float f, float f2) {
        boolean z = passClickEventInternal(i, f, f2) != 0;
        int i2 = AnonymousClass1.$SwitchMap$com$artifex$mupdfdemo$WidgetType[WidgetType.values()[getFocusedWidgetTypeInternal()].ordinal()];
        if (i2 == 1) {
            return new PassClickResultText(z, getFocusedWidgetTextInternal());
        } else if (i2 == 2 || i2 == 3) {
            return new PassClickResultChoice(z, getFocusedWidgetChoiceOptions(), getFocusedWidgetChoiceSelected());
        } else if (i2 != 4) {
            return new PassClickResult(z);
        } else {
            return new PassClickResultSignature(z, getFocusedWidgetSignatureState());
        }
    }

    public void replyToAlert(MuPDFAlert muPDFAlert) {
        replyToAlertInternal(new MuPDFAlertInternal(muPDFAlert));
    }

    public synchronized void save() {
        saveInternal();
    }

    public synchronized RectF[] searchPage(int i, String str) {
        gotoPage(i);
        return searchPage(str);
    }

    public void setDisplayPages(int i) throws IllegalStateException {
        if (i <= 0 || i > 2) {
            throw new IllegalStateException("MuPDFCore can only handle 1 or 2 pages per screen!");
        }
        this.displayPages = i;
    }

    public synchronized void setFocusedWidgetChoiceSelected(String[] strArr) {
        setFocusedWidgetChoiceSelectedInternal(strArr);
    }

    public synchronized boolean setFocusedWidgetText(int i, String str) {
        gotoPage(i);
        return setFocusedWidgetTextInternal(str) != 0;
    }

    public synchronized boolean signFocusedSignature(String str, String str2) {
        return signFocusedSignatureInternal(str, str2);
    }

    public void startAlerts() {
        startAlertsInternal();
    }

    public synchronized String startProof(int i) {
        return startProofInternal(i);
    }

    public void stopAlerts() {
        stopAlertsInternal();
    }

    public synchronized TextWord[][] textLines(int i) {
        ArrayList arrayList;
        try {
            gotoPage(i);
            TextChar[][][][] text = text();
            arrayList = new ArrayList();
            int length = text.length;
            int i2 = 0;
            while (i2 < length) {
                TextChar[][][] textCharArr = text[i2];
                if (textCharArr != null) {
                    int length2 = textCharArr.length;
                    int i3 = 0;
                    while (i3 < length2) {
                        TextChar[][] textCharArr2 = textCharArr[i3];
                        ArrayList arrayList2 = new ArrayList();
                        TextWord textWord = new TextWord();
                        for (TextChar[] textCharArr3 : textCharArr2) {
                            int length3 = textCharArr3.length;
                            int i4 = 0;
                            while (i4 < length3) {
                                TextChar textChar = textCharArr3[i4];
                                TextChar[][][][] textCharArr4 = text;
                                int i5 = length;
                                if (textChar.c != ' ') {
                                    textWord.Add(textChar);
                                } else if (!textWord.w.isEmpty()) {
                                    arrayList2.add(textWord);
                                    textWord = new TextWord();
                                }
                                i4++;
                                text = textCharArr4;
                                length = i5;
                            }
                            TextChar[][][][] textCharArr5 = text;
                            int i6 = length;
                        }
                        TextChar[][][][] textCharArr6 = text;
                        int i7 = length;
                        if (!textWord.w.isEmpty()) {
                            arrayList2.add(textWord);
                        }
                        if (!arrayList2.isEmpty()) {
                            arrayList.add((TextWord[]) arrayList2.toArray(new TextWord[0]));
                        }
                        i3++;
                        text = textCharArr6;
                        length = i7;
                    }
                }
                i2++;
                text = text;
                length = length;
            }
        } finally {
        }
        return (TextWord[][]) arrayList.toArray(new TextWord[arrayList.size()][]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007d, code lost:
        r13 = 0.0f;
        r0 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00af, code lost:
        r18 = 0;
        r4 = null;
        r6 = null;
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00dd, code lost:
        r15 = r4;
        r0 = 0.0f;
        r13 = r6;
        r21 = r7;
        r22 = r9;
        r24 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0128, code lost:
        r15 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0129, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0030, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x016d, code lost:
        throw r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0088 */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x0030 A[Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }, ExcHandler: all (r0v1 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }]), Splitter:B:2:0x0007] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:37:0x00b5=Splitter:B:37:0x00b5, B:27:0x0088=Splitter:B:27:0x0088, B:55:0x010d=Splitter:B:55:0x010d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void updatePage(android.graphics.Bitmap r26, int r27, int r28, int r29, int r30, int r31, int r32, int r33, com.artifex.mupdfdemo.MuPDFCore.Cookie r34) {
        /*
            r25 = this;
            r12 = r25
            r0 = r26
            r13 = r33
            monitor-enter(r25)
            android.graphics.Canvas r14 = new android.graphics.Canvas     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r14.<init>(r0)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r15 = 0
            r14.drawColor(r15)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            int r1 = r12.displayPages     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r10 = 1
            if (r1 != r10) goto L_0x0033
            long r10 = r34.cookiePtr     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r1.updatePageInternal(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            goto L_0x016e
        L_0x0030:
            r0 = move-exception
            goto L_0x016c
        L_0x0033:
            r1 = 2
            if (r27 != 0) goto L_0x0038
            r11 = r15
            goto L_0x003c
        L_0x0038:
            int r2 = r27 * 2
            int r2 = r2 - r10
            r11 = r2
        L_0x003c:
            int r9 = r28 / 2
            int r16 = r28 - r9
            int r2 = r9 - r30
            int r2 = java.lang.Math.min(r9, r2)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            int r8 = java.lang.Math.max(r2, r15)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            int r7 = r32 - r8
            android.graphics.Paint r6 = new android.graphics.Paint     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r6.<init>(r1)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            int r1 = r12.numPages     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            int r1 = r1 - r10
            r5 = 0
            r17 = 0
            if (r11 != r1) goto L_0x008d
            if (r8 <= 0) goto L_0x016e
            android.graphics.Bitmap r17 = android.graphics.Bitmap.createBitmap(r0, r15, r15, r8, r13)     // Catch:{ OutOfMemoryError -> 0x007d, all -> 0x0030 }
            long r18 = r34.cookiePtr     // Catch:{ OutOfMemoryError -> 0x007d, all -> 0x0030 }
            r0 = 0
            r1 = r25
            r2 = r17
            r3 = r11
            r4 = r9
            r10 = r5
            r5 = r29
            r11 = r6
            r6 = r0
            r7 = r31
            r9 = r33
            r13 = r10
            r0 = r11
            r10 = r18
            r1.updatePageInternal(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ OutOfMemoryError -> 0x007a, all -> 0x0030 }
        L_0x007a:
            r1 = r17
            goto L_0x0080
        L_0x007d:
            r13 = r5
            r0 = r6
            goto L_0x007a
        L_0x0080:
            r14.drawBitmap(r1, r13, r13, r0)     // Catch:{ OutOfMemoryError -> 0x0088, all -> 0x0030 }
            r1.recycle()     // Catch:{ OutOfMemoryError -> 0x0088, all -> 0x0030 }
            goto L_0x016e
        L_0x0088:
            r14.drawColor(r15)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            goto L_0x016e
        L_0x008d:
            if (r11 == 0) goto L_0x0133
            java.lang.String r1 = "update bitmap width"
            int r2 = r26.getWidth()     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            android.util.Log.d(r1, r2)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            if (r8 <= 0) goto L_0x00ed
            int r1 = r26.getWidth()     // Catch:{ OutOfMemoryError -> 0x00af, all -> 0x0030 }
            int r1 = java.lang.Math.min(r8, r1)     // Catch:{ OutOfMemoryError -> 0x00af, all -> 0x0030 }
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r0, r15, r15, r1, r13)     // Catch:{ OutOfMemoryError -> 0x00af, all -> 0x0030 }
            r18 = r8
            r4 = r14
            r14 = r1
            goto L_0x00b5
        L_0x00af:
            r18 = r15
            r4 = r17
            r6 = r4
            r14 = r6
        L_0x00b5:
            long r19 = r34.cookiePtr     // Catch:{ OutOfMemoryError -> 0x00dd, all -> 0x0030 }
            r1 = r25
            r2 = r14
            r3 = r11
            r15 = r4
            r4 = r9
            r0 = r5
            r5 = r29
            r13 = r6
            r6 = r30
            r21 = r7
            r7 = r31
            r22 = r9
            r9 = r33
            r23 = r10
            r24 = r11
            r10 = r19
            r1.updatePageInternal(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ OutOfMemoryError -> 0x00e8, all -> 0x0030 }
            r15.drawBitmap(r14, r0, r0, r13)     // Catch:{ OutOfMemoryError -> 0x00e8, all -> 0x0030 }
            r14.recycle()     // Catch:{ OutOfMemoryError -> 0x00e8, all -> 0x0030 }
            goto L_0x00e8
        L_0x00dd:
            r15 = r4
            r0 = r5
            r13 = r6
            r21 = r7
            r22 = r9
            r23 = r10
            r24 = r11
        L_0x00e8:
            r14 = r18
            r9 = r21
            goto L_0x00f8
        L_0x00ed:
            r0 = r5
            r22 = r9
            r23 = r10
            r24 = r11
            r13 = r6
            r9 = r7
            r15 = r14
            r14 = r8
        L_0x00f8:
            if (r9 <= 0) goto L_0x016e
            r10 = r33
            r11 = r0
            r1 = 0
            r0 = r26
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r14, r1, r9, r10)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            int r3 = r24 + 1
            if (r14 != 0) goto L_0x010c
            int r1 = r30 - r22
            r6 = r1
            goto L_0x010d
        L_0x010c:
            r6 = 0
        L_0x010d:
            long r18 = r34.cookiePtr     // Catch:{ OutOfMemoryError -> 0x0128, all -> 0x0030 }
            r1 = r25
            r2 = r0
            r4 = r16
            r5 = r29
            r7 = r31
            r8 = r9
            r9 = r33
            r27 = r15
            r15 = r11
            r10 = r18
            r1.updatePageInternal(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ OutOfMemoryError -> 0x0129, all -> 0x0030 }
            r1 = r27
            goto L_0x012b
        L_0x0128:
            r15 = r11
        L_0x0129:
            r1 = r17
        L_0x012b:
            float r2 = (float) r14
            r1.drawBitmap(r0, r2, r15, r13)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r0.recycle()     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            goto L_0x016e
        L_0x0133:
            r15 = r5
            r22 = r9
            r24 = r11
            r10 = r13
            r9 = r7
            if (r9 <= 0) goto L_0x016e
            r1 = 0
            android.graphics.Bitmap r17 = android.graphics.Bitmap.createBitmap(r0, r8, r1, r9, r10)     // Catch:{ OutOfMemoryError -> 0x0141, all -> 0x0030 }
        L_0x0141:
            r0 = r17
            if (r8 != 0) goto L_0x0147
            int r1 = r30 - r22
        L_0x0147:
            r7 = r1
            long r17 = r34.cookiePtr     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r1 = r25
            r2 = r0
            r3 = r24
            r4 = r16
            r5 = r29
            r13 = r6
            r6 = r7
            r7 = r31
            r11 = r8
            r8 = r9
            r9 = r33
            r15 = r11
            r10 = r17
            r1.updatePageInternal(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            float r1 = (float) r15     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r2 = 0
            r14.drawBitmap(r0, r1, r2, r13)     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            r0.recycle()     // Catch:{ OutOfMemoryError -> 0x016e, all -> 0x0030 }
            goto L_0x016e
        L_0x016c:
            monitor-exit(r25)
            throw r0
        L_0x016e:
            monitor-exit(r25)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.MuPDFCore.updatePage(android.graphics.Bitmap, int, int, int, int, int, int, int, com.artifex.mupdfdemo.MuPDFCore$Cookie):void");
    }

    public MuPDFAlert waitForAlert() {
        MuPDFAlertInternal waitForAlertInternal = waitForAlertInternal();
        if (waitForAlertInternal != null) {
            return waitForAlertInternal.toAlert();
        }
        return null;
    }

    public boolean wasOpenedFromBuffer() {
        return this.wasOpenedFromBuffer;
    }

    public MuPDFCore(Context context, byte[] bArr, String str) throws Exception {
        this.fileBuffer = bArr;
        long openBuffer = openBuffer(str == null ? "" : str);
        this.globals = openBuffer;
        if (openBuffer != 0) {
            this.file_format = fileFormatInternal();
            this.isUnencryptedPDF = isUnencryptedPDFInternal();
            this.wasOpenedFromBuffer = true;
            return;
        }
        throw new Exception(context.getString(R.string.cannot_open_buffer));
    }
}
