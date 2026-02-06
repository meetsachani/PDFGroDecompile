package com.bytedance.sdk.component.eV.EM.Eq.vDE;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.eV.EM.Eq.rJU;
import com.bytedance.sdk.component.utils.ySz;
import java.nio.ByteBuffer;

public class Is {

    /* renamed from: com.bytedance.sdk.component.eV.EM.Eq.vDE.Is$Is  reason: collision with other inner class name */
    public interface C0053Is {
        void Is();

        void Is(Drawable drawable);

        void Is(byte[] bArr);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0040 A[SYNTHETIC, Splitter:B:22:0x0040] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void vDE(byte[] r5, com.bytedance.sdk.component.eV.EM.Eq.rJU r6, com.bytedance.sdk.component.eV.EM.Eq.vDE.Is.C0053Is r7) {
        /*
            r4 = this;
            r0 = 0
            boolean r1 = r6.bTR()     // Catch:{ all -> 0x000e }
            android.content.Context r6 = r6.Is()     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x0010
            java.lang.String r2 = "P_GIF_MUTIL_CACHE/"
            goto L_0x0012
        L_0x000e:
            r5 = move-exception
            goto L_0x0037
        L_0x0010:
            java.lang.String r2 = "/P_GIF_CACHE/"
        L_0x0012:
            java.lang.String r3 = "P_U_GIF_FILE"
            java.io.File r6 = com.bytedance.sdk.component.utils.bTR.Is(r6, r1, r2, r3)     // Catch:{ all -> 0x000e }
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ all -> 0x000e }
            r1.<init>(r6)     // Catch:{ all -> 0x000e }
            int r0 = r5.length     // Catch:{ all -> 0x0030 }
            r2 = 0
            r1.write(r5, r2, r0)     // Catch:{ all -> 0x0030 }
            android.graphics.ImageDecoder$Source r5 = android.graphics.ImageDecoder.createSource(r6)     // Catch:{ all -> 0x0030 }
            android.graphics.drawable.Drawable r5 = android.graphics.ImageDecoder.decodeDrawable(r5)     // Catch:{ all -> 0x0030 }
            if (r7 == 0) goto L_0x0033
            r7.Is((android.graphics.drawable.Drawable) r5)     // Catch:{ all -> 0x0030 }
            goto L_0x0033
        L_0x0030:
            r5 = move-exception
            r0 = r1
            goto L_0x0037
        L_0x0033:
            r1.close()     // Catch:{ all -> 0x0036 }
        L_0x0036:
            return
        L_0x0037:
            java.lang.String r6 = "PAGGifDefaultDecoder"
            java.lang.String r1 = "Gif  getSourceByFile fail : "
            com.bytedance.sdk.component.utils.ySz.Is(r6, r1, r5)     // Catch:{ all -> 0x0049 }
            if (r0 == 0) goto L_0x0043
            r0.close()     // Catch:{ all -> 0x0043 }
        L_0x0043:
            if (r7 == 0) goto L_0x0048
            r7.Is()
        L_0x0048:
            return
        L_0x0049:
            r5 = move-exception
            if (r0 == 0) goto L_0x004f
            r0.close()     // Catch:{ all -> 0x004f }
        L_0x004f:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.EM.Eq.vDE.Is.vDE(byte[], com.bytedance.sdk.component.eV.EM.Eq.rJU, com.bytedance.sdk.component.eV.EM.Eq.vDE.Is$Is):void");
    }

    public void Is(byte[] bArr, rJU rju, C0053Is is) {
        if (Build.VERSION.SDK_INT <= 30) {
            Is(bArr, is, rju);
        } else {
            Is(bArr, is);
        }
    }

    public void Is(byte[] bArr, C0053Is is) {
        try {
            Drawable decodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(ByteBuffer.wrap(bArr)));
            if (is != null) {
                is.Is(decodeDrawable);
            }
        } catch (Throwable th) {
            ySz.Eq("PAGGifDefaultDecoder", th.getMessage());
            if (is != null) {
                is.Is();
            }
        }
    }

    private void Is(final byte[] bArr, final C0053Is is, final rJU rju) {
        try {
            rju.Da().submit(new Runnable() {
                public void run() {
                    Is.this.vDE(bArr, rju, is);
                }
            });
        } catch (Throwable th) {
            ySz.Eq("PAGGifDefaultDecoder", th.getMessage());
            if (is != null) {
                is.Is();
            }
        }
    }
}
