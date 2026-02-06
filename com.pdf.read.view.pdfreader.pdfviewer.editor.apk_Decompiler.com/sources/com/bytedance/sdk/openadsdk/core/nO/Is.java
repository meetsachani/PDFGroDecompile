package com.bytedance.sdk.openadsdk.core.nO;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.Is;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.eV.nO;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.VH.EM;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;

public class Is implements com.bytedance.adsdk.ugeno.Is {

    /* renamed from: com.bytedance.sdk.openadsdk.core.nO.Is$Is  reason: collision with other inner class name */
    public interface C0084Is {
        void Is(Drawable drawable);
    }

    public static class vDE implements YWK {
        private final int EM;
        private final int Eq;
        private final WeakReference<ImageView> Is;
        private final Is vDE;

        public vDE(ImageView imageView, Is is, int i, int i2) {
            this.Is = new WeakReference<>(imageView);
            this.vDE = is;
            this.Eq = i;
            this.EM = i2;
        }

        public void Is(int i, String str, Throwable th) {
        }

        public void Is(PLq pLq) {
            try {
                final ImageView imageView = this.Is.get();
                if (imageView != null) {
                    final Object vDE2 = pLq.vDE();
                    if (vDE2 instanceof Drawable) {
                        jT.Is((Runnable) new Da("load_draw_img") {
                            public void run() {
                                Object obj = vDE2;
                                if (obj instanceof AnimatedImageDrawable) {
                                    ((AnimatedImageDrawable) obj).start();
                                }
                                imageView.setImageDrawable((Drawable) vDE2);
                            }
                        });
                    } else if (vDE2 instanceof byte[]) {
                        if (pLq.eV()) {
                            if (Build.VERSION.SDK_INT <= 30) {
                                this.vDE.Is((byte[]) vDE2, imageView);
                            } else {
                                this.vDE.Is(imageView, (byte[]) vDE2, this.Eq, this.EM);
                            }
                        } else if (this.vDE.Is((byte[]) vDE2)) {
                            this.vDE.Is(imageView, (byte[]) vDE2, this.Eq, this.EM);
                        } else {
                            final Bitmap Is2 = new com.bytedance.sdk.component.eV.EM.Eq.vDE.vDE(this.Eq, this.EM, imageView.getScaleType(), Bitmap.Config.RGB_565, this.Eq, this.EM).Is((byte[]) vDE2);
                            if (Is2 != null) {
                                jT.Is((Runnable) new Da("load_static_img") {
                                    public void run() {
                                        imageView.setImageBitmap(Is2);
                                    }
                                });
                            }
                        }
                    } else if (vDE2 instanceof Bitmap) {
                        jT.Is((Runnable) new Da("ug_load_bitmap") {
                            public void run() {
                                imageView.setImageBitmap((Bitmap) vDE2);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                ySz.Eq("ImageLoaderProvider", th.getMessage());
            }
        }
    }

    private void vDE(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap Is = new com.bytedance.sdk.component.eV.EM.Eq.vDE.vDE(i, i2, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i, i2).Is(bArr);
        if (Is != null) {
            jT.Is((Runnable) new Da("loadStaticImage") {
                public void run() {
                    imageView.setImageBitmap(Is);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0039 A[SYNTHETIC, Splitter:B:20:0x0039] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.drawable.Drawable vDE(byte[] r6) {
        /*
            r5 = this;
            r0 = 0
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()     // Catch:{ all -> 0x000e }
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.uQ.Is()     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x0011
            java.lang.String r3 = "UGEN_GIF_AD_CACHE/"
            goto L_0x0013
        L_0x000e:
            r6 = move-exception
            r2 = r0
            goto L_0x0030
        L_0x0011:
            java.lang.String r3 = "/UGEN_GIF_CACHE/"
        L_0x0013:
            java.lang.String r4 = "TT_UGEN_GIF_FILE"
            java.io.File r1 = com.bytedance.sdk.component.utils.bTR.Is(r2, r1, r3, r4)     // Catch:{ all -> 0x000e }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x000e }
            r2.<init>(r1)     // Catch:{ all -> 0x000e }
            int r3 = r6.length     // Catch:{ all -> 0x002f }
            r4 = 0
            r2.write(r6, r4, r3)     // Catch:{ all -> 0x002f }
            android.graphics.ImageDecoder$Source r6 = android.graphics.ImageDecoder.createSource(r1)     // Catch:{ all -> 0x002f }
            android.graphics.drawable.Drawable r6 = android.graphics.ImageDecoder.decodeDrawable(r6)     // Catch:{ all -> 0x002f }
            r2.close()     // Catch:{ all -> 0x002e }
        L_0x002e:
            return r6
        L_0x002f:
            r6 = move-exception
        L_0x0030:
            java.lang.String r1 = "ImageLoaderProvider"
            java.lang.String r3 = "GifView  getSourceByFile fail : "
            com.bytedance.sdk.component.utils.ySz.Is(r1, r3, r6)     // Catch:{ all -> 0x003d }
            if (r2 == 0) goto L_0x003c
            r2.close()     // Catch:{ all -> 0x003c }
        L_0x003c:
            return r0
        L_0x003d:
            r6 = move-exception
            if (r2 == 0) goto L_0x0043
            r2.close()     // Catch:{ all -> 0x0043 }
        L_0x0043:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nO.Is.vDE(byte[]):android.graphics.drawable.Drawable");
    }

    public void Is(com.bytedance.adsdk.ugeno.core.PLq pLq, String str, ImageView imageView, int i, int i2, Is.C0035Is is) {
        String Is = Eq.Is(str);
        nO Eq = EM.Is(Is).Eq(1);
        Is(pLq, Eq, Is);
        Eq.Is(new vDE(imageView, this, i, i2), 4);
    }

    /* access modifiers changed from: private */
    public void Is(final ImageView imageView, byte[] bArr, int i, int i2) {
        try {
            final Drawable decodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(ByteBuffer.wrap(bArr)));
            if (decodeDrawable != null) {
                jT.Is((Runnable) new Da("loadAnimatedDrawable") {
                    public void run() {
                        Drawable drawable = decodeDrawable;
                        if (drawable instanceof AnimatedImageDrawable) {
                            ((AnimatedImageDrawable) drawable).start();
                        }
                        imageView.setImageDrawable(decodeDrawable);
                    }
                });
            }
        } catch (IOException e) {
            ySz.Eq("ImageLoaderProvider", e.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void Is(byte[] bArr, final ImageView imageView) {
        try {
            Is(bArr, (C0084Is) new C0084Is() {
                public void Is(final Drawable drawable) {
                    jT.Is((Runnable) new Runnable() {
                        public void run() {
                            Drawable drawable = drawable;
                            if (drawable instanceof AnimatedImageDrawable) {
                                ((AnimatedImageDrawable) drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            ySz.Eq("ImageLoaderProvider", e.getMessage());
        }
    }

    public void vDE(com.bytedance.adsdk.ugeno.core.PLq pLq, String str, final Is.C0035Is is) {
        nO Eq = EM.Is(str).Eq(2);
        Is(pLq, Eq, str);
        Eq.Is(new YWK() {
            public void Is(PLq pLq) {
                if (pLq == null) {
                    is.Is((Bitmap) null);
                } else if (is != null) {
                    Object vDE2 = pLq.vDE();
                    if (vDE2 instanceof Bitmap) {
                        is.Is((Bitmap) vDE2);
                        return;
                    }
                    if (pLq.vDE() instanceof byte[]) {
                        try {
                            is.Is(BitmapFactory.decodeByteArray((byte[]) pLq.vDE(), 0, ((byte[]) pLq.vDE()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    is.Is((Bitmap) null);
                }
            }

            public void Is(int i, String str, Throwable th) {
                Is.C0035Is is = is;
                if (is != null) {
                    is.Is((Bitmap) null);
                }
            }
        }, 4);
    }

    private void Is(final byte[] bArr, final C0084Is is) {
        jT.vDE((Da) new Da("pag_animation_drawable") {
            public void run() {
                Drawable Is2 = Is.this.vDE(bArr);
                C0084Is is = is;
                if (is != null) {
                    is.Is(Is2);
                }
            }
        });
    }

    public boolean Is(byte[] bArr) {
        return com.bytedance.sdk.component.utils.PLq.Is(bArr, 0);
    }

    public void Is(com.bytedance.adsdk.ugeno.core.PLq pLq, String str, Is.C0035Is is) {
        vDE(pLq, Eq.Is(str), is);
    }

    private void Is(com.bytedance.adsdk.ugeno.core.PLq pLq, @NonNull nO nOVar, String str) {
        Map<String, Object> vDE2;
        if (pLq != null && (vDE2 = pLq.vDE()) != null) {
            Object obj = vDE2.get("image_info");
            if (obj instanceof Map) {
                nOVar.Is((String) ((Map) obj).get(str));
            }
            String str2 = (String) vDE2.get("cache_dir");
            if (!TextUtils.isEmpty(str2)) {
                nOVar.vDE(str2);
            }
        }
    }
}
