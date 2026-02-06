package com.bytedance.sdk.component.adexpress.EM;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.HardwareRenderer;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import com.bytedance.sdk.component.adexpress.EM;
import java.lang.reflect.Array;
import oOOO0O0O.o0O0OooO.C3822HISPj7KHQ7;

public class Is {
    public static Bitmap Is(Context context, Bitmap bitmap, int i) {
        try {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(((float) bitmap.getWidth()) * 0.2f), Math.round(((float) bitmap.getHeight()) * 0.2f), false);
            if (EM.EM() == 0) {
                return vDE(context, createScaledBitmap, i);
            }
            if (EM.EM() == 1) {
                return Is(createScaledBitmap, i);
            }
            return vDE(createScaledBitmap, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: android.renderscript.Allocation} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: android.renderscript.ScriptIntrinsicBlur} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: android.renderscript.Allocation} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: android.renderscript.Allocation} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: android.renderscript.Allocation} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: android.renderscript.Allocation} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x008f A[Catch:{ all -> 0x0095 }] */
    /* JADX WARNING: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap vDE(android.content.Context r4, android.graphics.Bitmap r5, int r6) {
        /*
            r0 = 0
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r5)     // Catch:{ all -> 0x0078 }
            android.renderscript.RenderScript r4 = android.renderscript.RenderScript.create(r4)     // Catch:{ all -> 0x0078 }
            if (r4 != 0) goto L_0x0026
            com.bytedance.sdk.component.adexpress.Is.Is.Is r5 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()     // Catch:{ all -> 0x0021 }
            com.bytedance.sdk.component.adexpress.Is.Is.Eq r5 = r5.Eq()     // Catch:{ all -> 0x0021 }
            if (r5 == 0) goto L_0x0025
            boolean r5 = r5.uQ()     // Catch:{ all -> 0x0021 }
            if (r5 == 0) goto L_0x0025
            if (r4 == 0) goto L_0x0025
            android.renderscript.RenderScript.releaseAllContexts()     // Catch:{ all -> 0x0021 }
            goto L_0x0025
        L_0x0021:
            r4 = move-exception
            r4.getMessage()
        L_0x0025:
            return r0
        L_0x0026:
            android.renderscript.Element r2 = android.renderscript.Element.U8_4(r4)     // Catch:{ all -> 0x0073 }
            android.renderscript.ScriptIntrinsicBlur r2 = android.renderscript.ScriptIntrinsicBlur.create(r4, r2)     // Catch:{ all -> 0x0073 }
            android.renderscript.Allocation r5 = android.renderscript.Allocation.createFromBitmap(r4, r5)     // Catch:{ all -> 0x006f }
            android.renderscript.Allocation r3 = android.renderscript.Allocation.createFromBitmap(r4, r1)     // Catch:{ all -> 0x006c }
            float r6 = (float) r6
            r2.setRadius(r6)     // Catch:{ all -> 0x006a }
            r2.setInput(r5)     // Catch:{ all -> 0x006a }
            r2.forEach(r3)     // Catch:{ all -> 0x006a }
            r3.copyTo(r1)     // Catch:{ all -> 0x006a }
            com.bytedance.sdk.component.adexpress.Is.Is.Is r4 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()     // Catch:{ all -> 0x005c }
            com.bytedance.sdk.component.adexpress.Is.Is.Eq r4 = r4.Eq()     // Catch:{ all -> 0x005c }
            if (r4 == 0) goto L_0x0068
            boolean r4 = r4.uQ()     // Catch:{ all -> 0x005c }
            if (r4 == 0) goto L_0x0068
            android.renderscript.RenderScript.releaseAllContexts()     // Catch:{ all -> 0x005c }
            if (r5 == 0) goto L_0x005e
            r5.destroy()     // Catch:{ all -> 0x005c }
            goto L_0x005e
        L_0x005c:
            r4 = move-exception
            goto L_0x0065
        L_0x005e:
            r3.destroy()     // Catch:{ all -> 0x005c }
            r2.destroy()     // Catch:{ all -> 0x005c }
            goto L_0x0068
        L_0x0065:
            r4.getMessage()
        L_0x0068:
            r0 = r1
            goto L_0x00aa
        L_0x006a:
            r6 = move-exception
            goto L_0x007c
        L_0x006c:
            r6 = move-exception
            r3 = r0
            goto L_0x007c
        L_0x006f:
            r6 = move-exception
            r5 = r0
            r3 = r5
            goto L_0x007c
        L_0x0073:
            r6 = move-exception
            r5 = r0
        L_0x0075:
            r2 = r5
            r3 = r2
            goto L_0x007c
        L_0x0078:
            r6 = move-exception
            r4 = r0
            r5 = r4
            goto L_0x0075
        L_0x007c:
            r6.getMessage()     // Catch:{ all -> 0x00ab }
            com.bytedance.sdk.component.adexpress.Is.Is.Is r6 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()     // Catch:{ all -> 0x0095 }
            com.bytedance.sdk.component.adexpress.Is.Is.Eq r6 = r6.Eq()     // Catch:{ all -> 0x0095 }
            if (r6 == 0) goto L_0x00aa
            boolean r6 = r6.uQ()     // Catch:{ all -> 0x0095 }
            if (r6 == 0) goto L_0x00aa
            if (r4 == 0) goto L_0x0097
            android.renderscript.RenderScript.releaseAllContexts()     // Catch:{ all -> 0x0095 }
            goto L_0x0097
        L_0x0095:
            r4 = move-exception
            goto L_0x00a7
        L_0x0097:
            if (r5 == 0) goto L_0x009c
            r5.destroy()     // Catch:{ all -> 0x0095 }
        L_0x009c:
            if (r3 == 0) goto L_0x00a1
            r3.destroy()     // Catch:{ all -> 0x0095 }
        L_0x00a1:
            if (r2 == 0) goto L_0x00aa
            r2.destroy()     // Catch:{ all -> 0x0095 }
            goto L_0x00aa
        L_0x00a7:
            r4.getMessage()
        L_0x00aa:
            return r0
        L_0x00ab:
            r6 = move-exception
            com.bytedance.sdk.component.adexpress.Is.Is.Is r0 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is()     // Catch:{ all -> 0x00c2 }
            com.bytedance.sdk.component.adexpress.Is.Is.Eq r0 = r0.Eq()     // Catch:{ all -> 0x00c2 }
            if (r0 == 0) goto L_0x00d7
            boolean r0 = r0.uQ()     // Catch:{ all -> 0x00c2 }
            if (r0 == 0) goto L_0x00d7
            if (r4 == 0) goto L_0x00c4
            android.renderscript.RenderScript.releaseAllContexts()     // Catch:{ all -> 0x00c2 }
            goto L_0x00c4
        L_0x00c2:
            r4 = move-exception
            goto L_0x00d4
        L_0x00c4:
            if (r5 == 0) goto L_0x00c9
            r5.destroy()     // Catch:{ all -> 0x00c2 }
        L_0x00c9:
            if (r3 == 0) goto L_0x00ce
            r3.destroy()     // Catch:{ all -> 0x00c2 }
        L_0x00ce:
            if (r2 == 0) goto L_0x00d7
            r2.destroy()     // Catch:{ all -> 0x00c2 }
            goto L_0x00d7
        L_0x00d4:
            r4.getMessage()
        L_0x00d7:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.EM.Is.vDE(android.content.Context, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    public static Bitmap Is(Bitmap bitmap, int i) {
        int[] iArr;
        int i2 = i;
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i3 = width * height;
            int[] iArr2 = new int[i3];
            bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
            int i4 = width - 1;
            int i5 = height - 1;
            int i6 = i2 + i2;
            int i7 = i6 + 1;
            int i8 = (i6 + 2) >> 1;
            int i9 = i8 * i8;
            int[] iArr3 = new int[Math.max(width, height)];
            int i10 = i9 * 256;
            int[] iArr4 = new int[i10];
            int[] iArr5 = new int[i3];
            int[] iArr6 = new int[i3];
            int[] iArr7 = new int[i3];
            for (int i11 = 0; i11 < i10; i11++) {
                iArr4[i11] = i11 / i9;
            }
            int[] iArr8 = new int[2];
            iArr8[1] = 3;
            iArr8[0] = i7;
            int[][] iArr9 = (int[][]) Array.newInstance(Integer.TYPE, iArr8);
            int i12 = i2 + 1;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (i13 < height) {
                int i16 = -i2;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                while (i16 <= i2) {
                    int i26 = i5;
                    int i27 = height;
                    int i28 = iArr2[i14 + Math.min(i4, Math.max(i16, 0))];
                    int[] iArr10 = iArr9[i16 + i2];
                    iArr10[0] = (i28 & 16711680) >> 16;
                    iArr10[1] = (i28 & 65280) >> 8;
                    iArr10[2] = i28 & 255;
                    int abs = i12 - Math.abs(i16);
                    int i29 = iArr10[0];
                    i17 = (i29 * abs) + i17;
                    int i30 = iArr10[1];
                    i18 = (i30 * abs) + i18;
                    int i31 = iArr10[2];
                    i19 = (abs * i31) + i19;
                    if (i16 <= 0) {
                        i21 += i29;
                        i23 += i30;
                        i25 += i31;
                    } else {
                        i20 += i29;
                        i22 += i30;
                        i24 += i31;
                    }
                    i16++;
                    height = i27;
                    i5 = i26;
                }
                int i32 = i5;
                int i33 = height;
                int i34 = i2;
                int i35 = 0;
                while (i35 < width) {
                    iArr5[i14] = iArr4[i17];
                    iArr6[i14] = iArr4[i18];
                    iArr7[i14] = iArr4[i19];
                    int[] iArr11 = iArr9[((i34 - i2) + i7) % i7];
                    int i36 = i17 - i21;
                    int i37 = i18 - i23;
                    int i38 = i19 - i25;
                    int i39 = i21 - iArr11[0];
                    int i40 = i23 - iArr11[1];
                    int i41 = i25 - iArr11[2];
                    if (i13 == 0) {
                        iArr = iArr4;
                        iArr3[i35] = Math.min(i35 + i2 + 1, i4);
                    } else {
                        iArr = iArr4;
                    }
                    int i42 = iArr2[i15 + iArr3[i35]];
                    int i43 = (i42 & 16711680) >> 16;
                    iArr11[0] = i43;
                    int i44 = (i42 & 65280) >> 8;
                    iArr11[1] = i44;
                    int i45 = i42 & 255;
                    iArr11[2] = i45;
                    int i46 = i20 + i43;
                    int i47 = i22 + i44;
                    int i48 = i24 + i45;
                    i34 = (i34 + 1) % i7;
                    int[] iArr12 = iArr9[i34 % i7];
                    i17 = i36 + i46;
                    i18 = i37 + i47;
                    i19 = i38 + i48;
                    int i49 = iArr12[0];
                    i20 = i46 - i49;
                    int i50 = iArr12[1];
                    i22 = i47 - i50;
                    int i51 = iArr12[2];
                    i24 = i48 - i51;
                    i21 = i39 + i49;
                    i23 = i40 + i50;
                    i25 = i41 + i51;
                    i14++;
                    i35++;
                    iArr4 = iArr;
                }
                int[] iArr13 = iArr4;
                i15 += width;
                i13++;
                height = i33;
                i5 = i32;
            }
            int i52 = i5;
            int i53 = height;
            int[] iArr14 = iArr4;
            int i54 = 0;
            while (i54 < width) {
                int i55 = -i2;
                int i56 = i55 * width;
                int i57 = 0;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                int i61 = 0;
                int i62 = 0;
                int i63 = 0;
                int i64 = 0;
                int i65 = 0;
                while (i55 <= i2) {
                    int[] iArr15 = iArr9[i55 + i2];
                    int[] iArr16 = iArr3;
                    int max = Math.max(0, i56) + i54;
                    int abs2 = i12 - Math.abs(i55);
                    int i66 = iArr5[max];
                    i57 = (i66 * abs2) + i57;
                    i58 = (iArr6[max] * abs2) + i58;
                    i59 = (iArr7[max] * abs2) + i59;
                    iArr15[0] = i66;
                    int i67 = iArr6[max];
                    iArr15[1] = i67;
                    int i68 = iArr7[max];
                    iArr15[2] = i68;
                    if (i55 <= 0) {
                        i61 += i66;
                        i63 += i67;
                        i65 += i68;
                    } else {
                        i60 += i66;
                        i62 += i67;
                        i64 += i68;
                    }
                    int i69 = i52;
                    if (i55 < i69) {
                        i56 += width;
                    }
                    i55++;
                    i52 = i69;
                    iArr3 = iArr16;
                }
                int[] iArr17 = iArr3;
                int i70 = i52;
                int i71 = i2;
                int i72 = i54;
                int i73 = i53;
                int i74 = 0;
                while (i74 < i73) {
                    iArr2[i72] = (iArr2[i72] & -16777216) | (iArr14[i57] << 16) | (iArr14[i58] << 8) | iArr14[i59];
                    int[] iArr18 = iArr9[((i71 - i2) + i7) % i7];
                    int i75 = i57 - i61;
                    int i76 = i58 - i63;
                    int i77 = i59 - i65;
                    int i78 = i61 - iArr18[0];
                    int i79 = i63 - iArr18[1];
                    int i80 = i65 - iArr18[2];
                    if (i54 == 0) {
                        iArr17[i74] = Math.min(i74 + i12, i70) * width;
                    }
                    int i81 = iArr17[i74] + i54;
                    int i82 = iArr5[i81];
                    iArr18[0] = i82;
                    int i83 = iArr6[i81];
                    iArr18[1] = i83;
                    int i84 = iArr7[i81];
                    iArr18[2] = i84;
                    int i85 = i60 + i82;
                    int i86 = i62 + i83;
                    int i87 = i64 + i84;
                    i57 = i75 + i85;
                    i58 = i76 + i86;
                    i59 = i77 + i87;
                    i71 = (i71 + 1) % i7;
                    int[] iArr19 = iArr9[i71];
                    int i88 = iArr19[0];
                    i60 = i85 - i88;
                    int i89 = iArr19[1];
                    i62 = i86 - i89;
                    int i90 = iArr19[2];
                    i64 = i87 - i90;
                    i61 = i78 + i88;
                    i63 = i79 + i89;
                    i65 = i80 + i90;
                    i72 += width;
                    i74++;
                    i2 = i;
                }
                i54++;
                i2 = i;
                i53 = i73;
                i52 = i70;
                iArr3 = iArr17;
            }
            bitmap.setPixels(iArr2, 0, width, 0, 0, width, i53);
            return bitmap;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static Bitmap vDE(Bitmap bitmap, int i) {
        try {
            if (Build.VERSION.SDK_INT < 31) {
                return Is(bitmap, i);
            }
            ImageReader R7N8DF4OVS = ImageReader.newInstance(bitmap.getWidth(), bitmap.getHeight(), 1, 1, 768);
            C3822HISPj7KHQ7.OooO0o0();
            RenderNode OooO00o = C3822HISPj7KHQ7.OooO00o();
            C3822HISPj7KHQ7.OooOo00();
            HardwareRenderer SJowARcXwM = C3822HISPj7KHQ7.SJowARcXwM();
            SJowARcXwM.setSurface(R7N8DF4OVS.getSurface());
            SJowARcXwM.setContentRoot(OooO00o);
            OooO00o.setPosition(0, 0, R7N8DF4OVS.getWidth(), R7N8DF4OVS.getHeight());
            float f = (float) i;
            OooO00o.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.MIRROR));
            OooO00o.beginRecording().drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            OooO00o.endRecording();
            SJowARcXwM.createRenderRequest().setWaitForPresent(true).syncAndDraw();
            Image acquireNextImage = R7N8DF4OVS.acquireNextImage();
            HardwareBuffer hardwareBuffer = acquireNextImage.getHardwareBuffer();
            Bitmap BsUTWEAMAI = Bitmap.wrapHardwareBuffer(hardwareBuffer, (ColorSpace) null);
            hardwareBuffer.close();
            acquireNextImage.close();
            R7N8DF4OVS.close();
            OooO00o.discardDisplayList();
            SJowARcXwM.destroy();
            return BsUTWEAMAI;
        } catch (Throwable th) {
            th.getMessage();
            return Is(bitmap, i);
        }
    }
}
