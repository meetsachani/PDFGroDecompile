package com.bytedance.sdk.component.eV.Eq;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.eV.Bm;
import com.bytedance.sdk.component.eV.Da;
import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.VH;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.eV.bTR;
import com.bytedance.sdk.component.eV.feP;
import com.bytedance.sdk.component.eV.nO;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

public class Eq implements VH {
    private boolean Bm;
    private int Da;
    private com.bytedance.sdk.component.eV.vDE DaZ;
    /* access modifiers changed from: private */
    public final Handler Dv;
    private String EM;
    /* access modifiers changed from: private */
    public String Eq;
    private int HO;
    /* access modifiers changed from: private */
    public Queue<com.bytedance.sdk.component.eV.eV.VH> ID;
    Future<?> Is;
    /* access modifiers changed from: private */
    public int PLq;
    private int SSI;
    private int VH;
    private Is Xfp;
    /* access modifiers changed from: private */
    public Dv YWK;
    private ExecutorService aW;
    private Bitmap.Config bTR;
    private Bm by;
    /* access modifiers changed from: private */
    public WeakReference<ImageView> eAq;
    private YWK eV;
    private bTR feP;
    private int hi;
    private rJU iEF;
    /* access modifiers changed from: private */
    public Da nO;
    private ImageView.ScaleType rJU;
    private boolean sWS;
    /* access modifiers changed from: private */
    public int uQ;
    private String vDE;
    private boolean vW;
    /* access modifiers changed from: private */
    public volatile boolean vZ;
    private boolean ySz;
    private boolean zN;

    public class Is implements YWK {
        /* access modifiers changed from: private */
        public YWK vDE;

        public Is(YWK ywk) {
            this.vDE = ywk;
        }

        public void Is(final PLq pLq) {
            Bitmap Is2;
            final ImageView imageView = (ImageView) Eq.this.eAq.get();
            if (imageView != null && Eq.this.PLq != 3 && Is(imageView) && (pLq.vDE() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) pLq.vDE();
                Eq.this.Dv.post(new Runnable() {
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (!(Eq.this.nO == null || !(pLq.vDE() instanceof Bitmap) || (Is2 = Eq.this.nO.Is((Bitmap) pLq.vDE())) == null)) {
                    pLq.Is(Is2);
                }
            } catch (Throwable unused) {
            }
            if (Eq.this.uQ == 5) {
                Eq.this.Dv.postAtFrontOfQueue(new Runnable() {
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
                Eq.this.Dv.post(new Runnable() {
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
        public boolean HO;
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
        public ExecutorService feP;
        /* access modifiers changed from: private */
        public Bm iEF;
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
        public boolean ySz;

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
            return new Eq(this).iEF();
        }

        public VH Is(ImageView imageView) {
            this.vDE = imageView;
            return new Eq(this).iEF();
        }

        public nO Is(Da da) {
            this.uQ = da;
            return this;
        }
    }

    /* access modifiers changed from: private */
    public VH iEF() {
        try {
            ExecutorService executorService = null;
            if (this.iEF == null) {
                YWK ywk = this.eV;
                if (ywk != null) {
                    ywk.Is(1005, "not init !", (Throwable) null);
                }
                return this;
            }
            String Is2 = Is();
            if (TextUtils.isEmpty(Is2)) {
                YWK ywk2 = this.eV;
                if (ywk2 != null) {
                    ywk2.Is(2000, "url is empty", (Throwable) null);
                }
                return this;
            }
            feP eV2 = this.iEF.eV();
            if (!Is2.startsWith("http://") && !Is2.startsWith("https://") && eV2 != null) {
                eV2.Is(1006, "url is not validate ".concat(Is2));
            }
            if (this.aW == null) {
                executorService = this.iEF.bTR();
            }
            AnonymousClass1 r0 = new Runnable() {
                public void run() {
                    com.bytedance.sdk.component.eV.eV.VH vh;
                    while (!Eq.this.vZ && (vh = (com.bytedance.sdk.component.eV.eV.VH) Eq.this.ID.poll()) != null) {
                        try {
                            if (Eq.this.YWK != null) {
                                Eq.this.YWK.Is(vh.Is(), Eq.this);
                            }
                            vh.Is(Eq.this);
                            if (Eq.this.YWK != null) {
                                Eq.this.YWK.vDE(vh.Is(), Eq.this);
                            }
                        } catch (Throwable th) {
                            Eq.this.Is(2000, th.getMessage(), th);
                            if (Eq.this.YWK != null) {
                                Eq.this.YWK.vDE("exception", Eq.this);
                                return;
                            }
                            return;
                        }
                    }
                    if (Eq.this.vZ) {
                        Eq.this.Is(1003, "canceled", (Throwable) null);
                    }
                }
            };
            if (this.vW) {
                r0.run();
            } else {
                ExecutorService executorService2 = this.aW;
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

    public boolean Bm() {
        return this.sWS;
    }

    public com.bytedance.sdk.component.eV.vDE Dv() {
        return this.DaZ;
    }

    public String HO() {
        return nO() + eAq();
    }

    public rJU ID() {
        return this.iEF;
    }

    public Bitmap.Config PLq() {
        return this.bTR;
    }

    public bTR YWK() {
        return this.feP;
    }

    public int eAq() {
        return this.PLq;
    }

    public Bm feP() {
        return this.by;
    }

    public boolean sWS() {
        return this.ySz;
    }

    public int uQ() {
        return this.HO;
    }

    public boolean vZ() {
        return this.Bm;
    }

    public boolean ySz() {
        return this.zN;
    }

    private Eq(vDE vde) {
        this.ID = new LinkedBlockingQueue();
        this.Dv = new Handler(Looper.getMainLooper());
        this.ySz = true;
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
        this.DaZ = Is(vde);
        if (!TextUtils.isEmpty(vde.Eq)) {
            vDE(vde.Eq);
            Is(vde.Eq);
        }
        this.Bm = vde.eAq;
        this.sWS = vde.vZ;
        this.iEF = vde.YWK;
        this.nO = vde.uQ;
        this.hi = vde.Dv;
        this.SSI = vde.ID;
        this.aW = vde.feP;
        this.zN = vde.ySz;
        this.vW = vde.HO;
        this.by = vde.iEF;
        this.ID.add(new com.bytedance.sdk.component.eV.eV.Eq());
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
        return this.hi;
    }

    public Bitmap.Config eV() {
        return this.bTR;
    }

    public String nO() {
        return this.Eq;
    }

    public int rJU() {
        return this.SSI;
    }

    public void vDE(String str) {
        WeakReference<ImageView> weakReference = this.eAq;
        if (!(weakReference == null || weakReference.get() == null)) {
            this.eAq.get().setTag(1094453505, str);
        }
        this.Eq = str;
    }

    private com.bytedance.sdk.component.eV.vDE Is(vDE vde) {
        if (vde.sWS != null) {
            return vde.sWS;
        }
        if (!TextUtils.isEmpty(vde.Bm)) {
            return com.bytedance.sdk.component.eV.Eq.Is.Is.Is(new File(vde.Bm));
        }
        return com.bytedance.sdk.component.eV.Eq.Is.Is.nO();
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
        this.ySz = z;
    }

    public void Is(bTR btr) {
        this.feP = btr;
    }

    public void Is(int i) {
        this.HO = i;
    }

    public void Is(Is is) {
        this.Xfp = is;
    }

    public boolean Is(com.bytedance.sdk.component.eV.eV.VH vh) {
        if (this.vZ) {
            return false;
        }
        return this.ID.add(vh);
    }

    /* access modifiers changed from: private */
    public void Is(int i, String str, Throwable th) {
        new com.bytedance.sdk.component.eV.eV.Da(i, str, th).Is(this);
        this.ID.clear();
    }
}
