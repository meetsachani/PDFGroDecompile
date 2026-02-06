package com.bytedance.sdk.component.eV.EM.Eq;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.eV.Bm;
import com.bytedance.sdk.component.eV.Da;
import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.EM.vDE.EM;
import com.bytedance.sdk.component.eV.EM.vDE.eV;
import com.bytedance.sdk.component.eV.EM.vDE.rJU;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.VH;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.eV.bTR;
import com.bytedance.sdk.component.eV.feP;
import com.bytedance.sdk.component.eV.nO;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class Eq implements VH {
    private boolean Bm;
    private int Da;
    private int DaZ;
    private boolean Dv;
    private String EM;
    /* access modifiers changed from: private */
    public String Eq;
    private rJU HO;
    /* access modifiers changed from: private */
    public final Handler ID;
    Future<?> Is;
    /* access modifiers changed from: private */
    public int PLq;
    private ExecutorService SSI;
    private int VH;
    private int Xfp;
    /* access modifiers changed from: private */
    public Dv YWK;
    private byte[] aW;
    private Bitmap.Config bTR;
    /* access modifiers changed from: private */
    public WeakReference<ImageView> eAq;
    private YWK eV;
    private int feP;
    private boolean hi;
    private com.bytedance.sdk.component.eV.vDE iEF;
    /* access modifiers changed from: private */
    public Da nO;
    private ImageView.ScaleType rJU;
    private boolean sWS;
    /* access modifiers changed from: private */
    public int uQ;
    private String vDE;
    /* access modifiers changed from: private */
    public volatile boolean vZ;
    private bTR ySz;
    private Bm zN;

    public class Is implements YWK {
        /* access modifiers changed from: private */
        public YWK vDE;

        public Is(YWK ywk) {
            this.vDE = ywk;
        }

        public void Is(final PLq pLq) {
            Bitmap Is2;
            final ImageView imageView = (ImageView) Eq.this.eAq.get();
            if (!(imageView == null || Eq.this.PLq == 3 || !Is(imageView))) {
                Object vDE2 = pLq.vDE();
                if (vDE2 instanceof Bitmap) {
                    final Bitmap bitmap = (Bitmap) pLq.vDE();
                    Eq.this.ID.post(new Runnable() {
                        public void run() {
                            imageView.setImageBitmap(bitmap);
                        }
                    });
                } else if (vDE2 instanceof Drawable) {
                    final Drawable drawable = (Drawable) pLq.vDE();
                    Eq.this.ID.post(new Runnable() {
                        public void run() {
                            Drawable drawable = drawable;
                            if (drawable instanceof AnimatedImageDrawable) {
                                ((AnimatedImageDrawable) drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            }
            try {
                if (!(Eq.this.nO == null || !(pLq.vDE() instanceof Bitmap) || (Is2 = Eq.this.nO.Is((Bitmap) pLq.vDE())) == null)) {
                    pLq.Is(Is2);
                }
            } catch (Throwable unused) {
            }
            if (Eq.this.uQ == 5) {
                Eq.this.ID.postAtFrontOfQueue(new Runnable() {
                    public void run() {
                        if (Is.this.vDE != null) {
                            Is.this.vDE.Is(pLq);
                        }
                    }
                });
                return;
            }
            YWK ywk = this.vDE;
            if (ywk != null) {
                ywk.Is(pLq);
            }
        }

        private boolean Is(ImageView imageView) {
            Object tag;
            if (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(Eq.this.Eq)) {
                return false;
            }
            return true;
        }

        public void Is(final int i, final String str, final Throwable th) {
            if (Eq.this.uQ == 5) {
                Eq.this.ID.post(new Runnable() {
                    public void run() {
                        if (Is.this.vDE != null) {
                            Is.this.vDE.Is(i, str, th);
                        }
                    }
                });
                return;
            }
            YWK ywk = this.vDE;
            if (ywk != null) {
                ywk.Is(i, str, th);
            }
        }
    }

    public static class vDE implements nO {
        /* access modifiers changed from: private */
        public String Bm;
        /* access modifiers changed from: private */
        public int Da;
        /* access modifiers changed from: private */
        public int Dv;
        /* access modifiers changed from: private */
        public String EM;
        /* access modifiers changed from: private */
        public String Eq;
        /* access modifiers changed from: private */
        public Bm HO;
        /* access modifiers changed from: private */
        public int ID;
        /* access modifiers changed from: private */
        public YWK Is;
        /* access modifiers changed from: private */
        public Dv PLq;
        /* access modifiers changed from: private */
        public int VH = 1;
        /* access modifiers changed from: private */
        public rJU YWK;
        /* access modifiers changed from: private */
        public int bTR;
        /* access modifiers changed from: private */
        public boolean eAq;
        /* access modifiers changed from: private */
        public ImageView.ScaleType eV;
        /* access modifiers changed from: private */
        public boolean feP;
        /* access modifiers changed from: private */
        public int nO = 5;
        /* access modifiers changed from: private */
        public Bitmap.Config rJU;
        /* access modifiers changed from: private */
        public com.bytedance.sdk.component.eV.vDE sWS;
        /* access modifiers changed from: private */
        public Da uQ;
        /* access modifiers changed from: private */
        public ImageView vDE;
        /* access modifiers changed from: private */
        public boolean vZ;
        /* access modifiers changed from: private */
        public ExecutorService ySz;

        public vDE(rJU rju) {
            this.YWK = rju;
        }

        public nO EM(int i) {
            this.ID = i;
            return this;
        }

        public nO Eq(String str) {
            this.EM = str;
            return this;
        }

        public nO Is(String str) {
            this.Eq = str;
            return this;
        }

        public nO eV(int i) {
            this.Dv = i;
            return this;
        }

        public nO vDE(int i) {
            this.Da = i;
            return this;
        }

        public nO Eq(int i) {
            this.VH = i;
            return this;
        }

        public nO Is(ImageView.ScaleType scaleType) {
            this.eV = scaleType;
            return this;
        }

        public nO vDE(String str) {
            this.Bm = str;
            return this;
        }

        public nO Is(Bitmap.Config config) {
            this.rJU = config;
            return this;
        }

        public nO Is(int i) {
            this.bTR = i;
            return this;
        }

        public nO Is(Dv dv) {
            this.PLq = dv;
            return this;
        }

        public nO Is(boolean z) {
            this.vZ = z;
            return this;
        }

        public VH Is(YWK ywk, int i) {
            this.nO = i;
            return Is(ywk);
        }

        public VH Is(YWK ywk) {
            this.Is = ywk;
            return new Eq(this).feP();
        }

        public VH Is(ImageView imageView) {
            this.vDE = imageView;
            return new Eq(this).feP();
        }

        public nO Is(Da da) {
            this.uQ = da;
            return this;
        }
    }

    /* access modifiers changed from: private */
    public VH feP() {
        try {
            ExecutorService executorService = null;
            if (this.HO == null) {
                YWK ywk = this.eV;
                if (ywk != null) {
                    ywk.Is(1005, "not init !", (Throwable) null);
                }
                return this;
            }
            String Is2 = Is();
            if (TextUtils.isEmpty(Is2)) {
                this.eV.Is(2000, "url is empty", (Throwable) null);
                return this;
            }
            feP rJU2 = this.HO.rJU();
            if (!Is2.startsWith("http://") && !Is2.startsWith("https://") && rJU2 != null) {
                rJU2.Is(1006, "url is not validate ".concat(Is2));
            }
            if (this.SSI == null) {
                executorService = this.HO.eV();
            }
            AnonymousClass1 r0 = new Runnable() {
                public void run() {
                    Eq eq = Eq.this;
                    Is is = new Is(eq, eq.YWK);
                    try {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new com.bytedance.sdk.component.eV.EM.vDE.vDE());
                        arrayList.add(new eV());
                        arrayList.add(new com.bytedance.sdk.component.eV.EM.vDE.Is());
                        arrayList.add(new com.bytedance.sdk.component.eV.EM.vDE.Eq());
                        arrayList.add(new EM());
                        int i = 0;
                        while (i < arrayList.size()) {
                            if (Eq.this.vZ) {
                                is.Is(1003, "canceled", (Throwable) null);
                                return;
                            }
                            rJU rju = (rJU) arrayList.get(i);
                            if (!(Eq.this.YWK == null || rju == null)) {
                                if (!"data_intercept".equals(rju.Is())) {
                                    Eq.this.YWK.Is(rju.Is(), Eq.this);
                                }
                            }
                            Eq eq2 = Eq.this;
                            boolean Is2 = rju.Is(eq2, eq2.YWK, is);
                            if (Eq.this.YWK != null && !"data_intercept".equals(rju.Is())) {
                                Eq.this.YWK.vDE(rju.Is(), Eq.this);
                            }
                            if (Is2) {
                                i++;
                            } else {
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        is.Is(2000, th.getMessage(), th);
                    }
                }
            };
            if (this.hi) {
                r0.run();
            } else {
                ExecutorService executorService2 = this.SSI;
                if (executorService2 != null) {
                    this.Is = executorService2.submit(r0);
                } else if (executorService != null) {
                    this.Is = executorService.submit(r0);
                }
            }
            return this;
        } catch (Exception e) {
            Log.e("ImageRequest", e.getMessage());
        }
    }

    public byte[] Bm() {
        return this.aW;
    }

    public Bm Dv() {
        return this.zN;
    }

    public com.bytedance.sdk.component.eV.vDE ID() {
        return this.iEF;
    }

    public Bitmap.Config PLq() {
        return this.bTR;
    }

    public int YWK() {
        return this.feP;
    }

    public int eAq() {
        return this.PLq;
    }

    public String nO() {
        return this.Eq;
    }

    public bTR sWS() {
        return this.ySz;
    }

    public rJU uQ() {
        return this.HO;
    }

    public boolean vZ() {
        return this.Dv;
    }

    public String ySz() {
        return nO() + eAq();
    }

    private Eq(vDE vde) {
        this.ID = new Handler(Looper.getMainLooper());
        this.Dv = true;
        this.aW = null;
        this.vDE = vde.EM;
        this.eV = new Is(vde.Is);
        this.eAq = new WeakReference<>(vde.vDE);
        this.rJU = vde.eV;
        this.bTR = vde.rJU;
        this.Da = vde.bTR;
        this.VH = vde.Da;
        this.PLq = vde.VH;
        this.uQ = vde.nO;
        this.YWK = vde.PLq;
        this.iEF = Is(vde);
        if (!TextUtils.isEmpty(vde.Eq)) {
            vDE(vde.Eq);
            Is(vde.Eq);
        }
        this.Bm = vde.eAq;
        this.sWS = vde.vZ;
        this.HO = vde.YWK;
        this.nO = vde.uQ;
        this.DaZ = vde.Dv;
        this.Xfp = vde.ID;
        this.SSI = vde.ySz;
        this.hi = vde.feP;
        this.zN = vde.HO;
    }

    private com.bytedance.sdk.component.eV.vDE Is(vDE vde) {
        if (vde.sWS != null) {
            return vde.sWS;
        }
        if (!TextUtils.isEmpty(vde.Bm)) {
            return com.bytedance.sdk.component.eV.EM.Eq.Is.vDE.Is(new File(vde.Bm));
        }
        return com.bytedance.sdk.component.eV.EM.Eq.Is.vDE.nO();
    }

    public YWK Da() {
        return this.eV;
    }

    public ImageView.ScaleType EM() {
        return this.rJU;
    }

    public int Eq() {
        return this.VH;
    }

    public String VH() {
        return this.EM;
    }

    public int bTR() {
        return this.DaZ;
    }

    public Bitmap.Config eV() {
        return this.bTR;
    }

    public int rJU() {
        return this.Xfp;
    }

    public void vDE(String str) {
        WeakReference<ImageView> weakReference = this.eAq;
        if (!(weakReference == null || weakReference.get() == null)) {
            this.eAq.get().setTag(1094453505, str);
        }
        this.Eq = str;
    }

    public int vDE() {
        return this.Da;
    }

    public String Is() {
        return this.vDE;
    }

    public void Is(String str) {
        this.EM = str;
    }

    public void Is(boolean z) {
        this.Dv = z;
    }

    public void Is(byte[] bArr) {
        this.aW = bArr;
    }

    public void Is(int i) {
        this.feP = i;
    }
}
