package com.shockwave.pdfium;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import kotlin.Unit;
import oOOO0O0O.oO00Oo00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PdfiumCore {
    /* access modifiers changed from: private */
    @NotNull
    public static final Class<?> FD_CLASS = FileDescriptor.class;
    @NotNull
    private static final String FD_FIELD_NAME = "descriptor";
    @NotNull
    private static final String TAG = "com.shockwave.pdfium.PdfiumCore";
    @NotNull
    private static final Object lock = new Object();
    /* access modifiers changed from: private */
    @Nullable
    public static Field mFdField;
    private final int mCurrentDpi;

    static {
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("modpng");
            System.loadLibrary("modft2");
            System.loadLibrary("modpdfium");
            System.loadLibrary("jniPdfium");
        } catch (UnsatisfiedLinkError e) {
            String str = TAG;
            Log.e(str, "Native libraries failed to load - " + e);
        }
    }

    public PdfiumCore(Context context) {
        C8255OooO0o0.OooOOO0(context, "ctx");
        this.mCurrentDpi = context.getResources().getDisplayMetrics().densityDpi;
        Log.d(TAG, "Starting PdfiumAndroid 1.9.0");
    }

    private final native void nativeCloseDocument(long j);

    private final native void nativeClosePage(long j);

    private final native int nativeGetPageCount(long j);

    private final native int nativeGetPageHeightPoint(long j);

    private final native int nativeGetPageWidthPoint(long j);

    private final native long nativeLoadPage(long j, int i);

    private final native long nativeOpenDocument(int i, String str);

    private final native void nativeRenderPageBitmap(long j, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, boolean z);

    public final int BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7) {
        int nativeGetPageCount;
        synchronized (lock) {
            nativeGetPageCount = nativeGetPageCount(hISPj7KHQ7.HISPj7KHQ7());
            Unit unit = Unit.INSTANCE;
        }
        return nativeGetPageCount;
    }

    public final void DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7) {
        synchronized (lock) {
            try {
                for (Integer num : hISPj7KHQ7.Wja3o2vx62().keySet()) {
                    Object obj = hISPj7KHQ7.Wja3o2vx62().get(num);
                    C8255OooO0o0.OooOO0(obj);
                    nativeClosePage(((Number) obj).longValue());
                }
                hISPj7KHQ7.Wja3o2vx62().clear();
                nativeCloseDocument(hISPj7KHQ7.HISPj7KHQ7());
                if (hISPj7KHQ7.eyd3OXAZgV() != null) {
                    try {
                        ParcelFileDescriptor eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
                        if (eyd3OXAZgV != null) {
                            eyd3OXAZgV.close();
                        }
                    } catch (IOException unused) {
                    }
                    hISPj7KHQ7.BsUTWEAMAI((ParcelFileDescriptor) null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0031 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003c */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003c A[SYNTHETIC, Splitter:B:17:0x003c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(oOOO0O0O.oO00Oo00.HISPj7KHQ7 r14, android.graphics.Bitmap r15, int r16, int r17, int r18, boolean r19) {
        /*
            r13 = this;
            java.lang.Object r1 = lock
            monitor-enter(r1)
            java.util.Map r0 = r14.Wja3o2vx62()     // Catch:{ NullPointerException -> 0x002f, Exception -> 0x002d, all -> 0x002b }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r16)     // Catch:{ NullPointerException -> 0x002f, Exception -> 0x002d, all -> 0x002b }
            java.lang.Object r0 = r0.get(r2)     // Catch:{ NullPointerException -> 0x002f, Exception -> 0x002d, all -> 0x002b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ NullPointerException -> 0x002f, Exception -> 0x002d, all -> 0x002b }
            java.lang.Number r0 = (java.lang.Number) r0     // Catch:{ NullPointerException -> 0x002f, Exception -> 0x002d, all -> 0x002b }
            long r3 = r0.longValue()     // Catch:{ NullPointerException -> 0x002f, Exception -> 0x002d, all -> 0x002b }
            r12 = r13
            int r6 = r12.mCurrentDpi     // Catch:{ NullPointerException -> 0x0039, Exception -> 0x0031, all -> 0x003c }
            r7 = 0
            r8 = 0
            r2 = r13
            r5 = r15
            r9 = r17
            r10 = r18
            r11 = r19
            r2.nativeRenderPageBitmap(r3, r5, r6, r7, r8, r9, r10, r11)     // Catch:{ NullPointerException -> 0x0039, Exception -> 0x0031, all -> 0x003c }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ NullPointerException -> 0x0039, Exception -> 0x0031, all -> 0x003c }
            goto L_0x0050
        L_0x002b:
            r12 = r13
            goto L_0x003c
        L_0x002d:
            r12 = r13
            goto L_0x0031
        L_0x002f:
            r12 = r13
            goto L_0x0039
        L_0x0031:
            java.lang.String r0 = TAG     // Catch:{ NullPointerException -> 0x0049, Exception -> 0x0041, all -> 0x003c }
            java.lang.String r2 = "Exception throw from native"
            android.util.Log.e(r0, r2)     // Catch:{ NullPointerException -> 0x0049, Exception -> 0x0041, all -> 0x003c }
            goto L_0x0050
        L_0x0039:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ NullPointerException -> 0x0049, Exception -> 0x0041, all -> 0x003c }
            goto L_0x0050
        L_0x003c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x003f }
            goto L_0x0050
        L_0x003f:
            r0 = move-exception
            goto L_0x0052
        L_0x0041:
            java.lang.String r0 = TAG     // Catch:{ all -> 0x003f }
            java.lang.String r2 = "Exception throw from native"
            android.util.Log.e(r0, r2)     // Catch:{ all -> 0x003f }
            goto L_0x0050
        L_0x0049:
            java.lang.String r0 = TAG     // Catch:{ all -> 0x003f }
            java.lang.String r2 = "mContext may be null"
            android.util.Log.e(r0, r2)     // Catch:{ all -> 0x003f }
        L_0x0050:
            monitor-exit(r1)
            return
        L_0x0052:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shockwave.pdfium.PdfiumCore.OooO00o(oOOO0O0O.oO00Oo00.HISPj7KHQ7, android.graphics.Bitmap, int, int, int, boolean):void");
    }

    public final void OyIbF7L6XB(HISPj7KHQ7 hISPj7KHQ7, int i) {
        synchronized (lock) {
            Long l = (Long) hISPj7KHQ7.Wja3o2vx62().put(Integer.valueOf(i), Long.valueOf(nativeLoadPage(hISPj7KHQ7.HISPj7KHQ7(), i)));
        }
    }

    public final int R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7, int i) {
        synchronized (lock) {
            Long l = (Long) hISPj7KHQ7.Wja3o2vx62().get(Integer.valueOf(i));
            if (l == null) {
                return 0;
            }
            int nativeGetPageHeightPoint = nativeGetPageHeightPoint(l.longValue());
            return nativeGetPageHeightPoint;
        }
    }

    public final HISPj7KHQ7 SJowARcXwM(ParcelFileDescriptor parcelFileDescriptor, String str) {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        hISPj7KHQ7.BsUTWEAMAI(parcelFileDescriptor);
        synchronized (lock) {
            int i = -1;
            try {
                if (mFdField == null) {
                    mFdField = FD_CLASS.getDeclaredField(FD_FIELD_NAME);
                    Field Wja3o2vx62 = mFdField;
                    if (Wja3o2vx62 != null) {
                        Wja3o2vx62.setAccessible(true);
                    }
                }
                Field Wja3o2vx622 = mFdField;
                C8255OooO0o0.OooOO0(Wja3o2vx622);
                i = Wja3o2vx622.getInt(parcelFileDescriptor.getFileDescriptor());
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            }
            hISPj7KHQ7.DxDJysLV5r(nativeOpenDocument(i, str));
            Unit unit = Unit.INSTANCE;
        }
        return hISPj7KHQ7;
    }

    public final int cWbN6pumKk(HISPj7KHQ7 hISPj7KHQ7, int i) {
        synchronized (lock) {
            Long l = (Long) hISPj7KHQ7.Wja3o2vx62().get(Integer.valueOf(i));
            if (l == null) {
                return 0;
            }
            int nativeGetPageWidthPoint = nativeGetPageWidthPoint(l.longValue());
            return nativeGetPageWidthPoint;
        }
    }
}
