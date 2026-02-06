package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class eAq {
    protected int Is = 0;
    /* access modifiers changed from: private */
    public final Is vDE;

    public static abstract class Is implements View.OnLayoutChangeListener {
        private int Is;
        private int vDE;

        private Is() {
        }

        public abstract void Is(int i, int i2);

        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 != this.Is || i10 != this.vDE) {
                this.Is = i9;
                this.vDE = i10;
                Is(i9, i10);
            }
        }
    }

    public eAq(Is is) {
        this.vDE = is;
        vDE();
        try {
            this.Is = Ayh.Eq(is.Vf, Ayh.Is());
            if (!is.Vf.getWindow().hasFeature(1)) {
                is.Vf.requestWindowFeature(1);
            }
            is.Vf.getWindow().addFlags(16777344);
            if (is.SFV == 2 || !Ayh.Eq(is.Vf)) {
                is.Vf.getWindow().addFlags(1024);
            }
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    private float EM() {
        return (float) Ayh.Eq(this.vDE.Vf, (float) Ayh.eAq(this.vDE.Vf));
    }

    private void Eq() {
        Is is = this.vDE;
        if (is.SFV != 2) {
            Is(is.Vf, 1);
        } else if (is.pM) {
            Is(is.Vf, 8);
        } else {
            Is(is.Vf, 0);
        }
    }

    private float eV() {
        return (float) Ayh.Eq(this.vDE.Vf, (float) Ayh.PLq(this.vDE.Vf));
    }

    private void vDE() {
        Is is = this.vDE;
        is.Zc = is.vDE.DDX();
        Is is2 = this.vDE;
        is2.SFV = Is(is2.Vf, is2.vDE);
    }

    public void Is(zN zNVar) {
        if (zNVar != null) {
            zNVar.postDelayed(new Runnable() {
                public void run() {
                    View findViewById;
                    try {
                        View decorView = eAq.this.vDE.Vf.getWindow().getDecorView();
                        if (decorView != null && (findViewById = decorView.findViewById(16908335)) != null) {
                            findViewById.setVisibility(8);
                        }
                    } catch (Exception unused) {
                    }
                }
            }, 300);
        }
    }

    public static int Is(Activity activity, feP fep) {
        return fep.rXH();
    }

    private float[] vDE(int i) {
        float eV = eV();
        float EM = EM();
        int i2 = this.vDE.SFV;
        if ((i2 == 1) != (eV > EM)) {
            float f = eV + EM;
            EM = f - EM;
            eV = f - EM;
        }
        if (i2 == 1) {
            eV -= (float) i;
        } else {
            EM -= (float) i;
        }
        return new float[]{EM, eV};
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(boolean r11) {
        /*
            r10 = this;
            r10.Eq()
            float r0 = r10.EM()
            float r1 = r10.eV()
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r2 = r10.vDE
            int r2 = r2.SFV
            r3 = 2
            if (r2 != r3) goto L_0x001b
            float r2 = java.lang.Math.max(r0, r1)
            float r0 = java.lang.Math.min(r0, r1)
            goto L_0x0023
        L_0x001b:
            float r2 = java.lang.Math.min(r0, r1)
            float r0 = java.lang.Math.max(r0, r1)
        L_0x0023:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r1 = r10.vDE
            android.app.Activity r1 = r1.Vf
            float r4 = com.bytedance.sdk.openadsdk.utils.Ayh.Is()
            int r4 = com.bytedance.sdk.openadsdk.utils.Ayh.Eq(r1, r4)
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r10.vDE
            int r5 = r5.SFV
            if (r5 == r3) goto L_0x003e
            boolean r5 = com.bytedance.sdk.openadsdk.utils.Ayh.Eq((android.app.Activity) r1)
            if (r5 == 0) goto L_0x0046
            float r4 = (float) r4
            float r0 = r0 - r4
            goto L_0x0046
        L_0x003e:
            boolean r5 = com.bytedance.sdk.openadsdk.utils.Ayh.Eq((android.app.Activity) r1)
            if (r5 == 0) goto L_0x0046
            float r4 = (float) r4
            float r2 = r2 - r4
        L_0x0046:
            if (r11 == 0) goto L_0x0051
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.vDE
            int r1 = (int) r2
            r11.sIi = r1
            int r0 = (int) r0
            r11.UJ = r0
            return
        L_0x0051:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r11 = r10.vDE
            int r4 = r11.SFV
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = 1120403456(0x42c80000, float:100.0)
            r7 = 1101004800(0x41a00000, float:20.0)
            r8 = 20
            r9 = 0
            if (r4 == r3) goto L_0x007a
            float r11 = r11.Zc
            int r3 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x0094
            int r3 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r3 == 0) goto L_0x0094
            float r3 = r2 - r7
            float r3 = r3 - r7
            float r3 = r3 / r11
            float r11 = r0 - r3
            float r11 = r11 / r5
            float r11 = java.lang.Math.max(r11, r9)
            int r11 = (int) r11
            r3 = r11
            r4 = r3
            r11 = r8
            goto L_0x0098
        L_0x007a:
            float r11 = r11.Zc
            int r3 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x0094
            int r3 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r3 == 0) goto L_0x0094
            float r3 = r0 - r7
            float r3 = r3 - r7
            float r3 = r3 * r11
            float r11 = r2 - r3
            float r11 = r11 / r5
            float r11 = java.lang.Math.max(r11, r9)
            int r11 = (int) r11
            r3 = r8
            r4 = r3
            r8 = r11
            goto L_0x0098
        L_0x0094:
            r8 = 0
            r11 = r8
            r3 = r11
            r4 = r3
        L_0x0098:
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r5 = r10.vDE
            float r6 = (float) r8
            float r2 = r2 - r6
            float r11 = (float) r11
            float r2 = r2 - r11
            int r2 = (int) r2
            r5.sIi = r2
            float r2 = (float) r3
            float r0 = r0 - r2
            float r3 = (float) r4
            float r0 = r0 - r3
            int r0 = (int) r0
            r5.UJ = r0
            com.bytedance.sdk.openadsdk.activity.Da r0 = r5.Pal
            if (r0 == 0) goto L_0x00b1
            int r0 = r0.PLq
            if (r0 == 0) goto L_0x00b1
            return
        L_0x00b1:
            int r0 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r2)
            int r2 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r3)
            int r3 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r6)
            int r11 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r1, (float) r11)
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            r1.setPadding(r3, r0, r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Is.eAq.Is(boolean):void");
    }

    public static class vDE {
        private Is Is;

        public void Is(Activity activity) {
            Window window;
            if (this.Is != null && activity != null && (window = activity.getWindow()) != null) {
                window.getDecorView().removeOnLayoutChangeListener(this.Is);
                this.Is = null;
            }
        }

        public void Is(Activity activity, int i, float f) {
            if (this.Is == null) {
                try {
                    boolean z = true;
                    if (uQ.EM().JB() != 1) {
                        z = false;
                    }
                    final boolean z2 = z;
                    final boolean Eq = Ayh.Eq(activity);
                    if (Eq || z2) {
                        final int i2 = i;
                        final Activity activity2 = activity;
                        final float f2 = f;
                        this.Is = new Is() {
                            boolean Is;

                            /* JADX WARNING: Removed duplicated region for block: B:27:0x00a7 A[Catch:{ all -> 0x00c4 }] */
                            /* JADX WARNING: Removed duplicated region for block: B:30:0x00b4 A[Catch:{ all -> 0x00c4 }] */
                            /* JADX WARNING: Removed duplicated region for block: B:36:? A[Catch:{ all -> 0x00c4 }, RETURN, SYNTHETIC] */
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            public void Is(int r7, int r8) {
                                /*
                                    r6 = this;
                                    int r7 = r4     // Catch:{ all -> 0x00c4 }
                                    r8 = 2
                                    if (r7 != r8) goto L_0x002d
                                    android.app.Activity r7 = r5     // Catch:{ all -> 0x00c4 }
                                    android.content.res.Resources r7 = r7.getResources()     // Catch:{ all -> 0x00c4 }
                                    android.content.res.Configuration r7 = r7.getConfiguration()     // Catch:{ all -> 0x00c4 }
                                    int r7 = r7.orientation     // Catch:{ all -> 0x00c4 }
                                    if (r7 != r8) goto L_0x002d
                                    android.app.Activity r7 = r5     // Catch:{ all -> 0x00c4 }
                                    android.view.Window r7 = r7.getWindow()     // Catch:{ all -> 0x00c4 }
                                    android.view.View r7 = r7.getDecorView()     // Catch:{ all -> 0x00c4 }
                                    int r7 = r7.getWidth()     // Catch:{ all -> 0x00c4 }
                                    android.app.Activity r0 = r5     // Catch:{ all -> 0x00c4 }
                                    int r0 = com.bytedance.sdk.openadsdk.utils.Ayh.eAq(r0)     // Catch:{ all -> 0x00c4 }
                                    int r0 = r0 - r7
                                    int r7 = java.lang.Math.abs(r0)     // Catch:{ all -> 0x00c4 }
                                    goto L_0x0046
                                L_0x002d:
                                    android.app.Activity r7 = r5     // Catch:{ all -> 0x00c4 }
                                    android.view.Window r7 = r7.getWindow()     // Catch:{ all -> 0x00c4 }
                                    android.view.View r7 = r7.getDecorView()     // Catch:{ all -> 0x00c4 }
                                    int r7 = r7.getHeight()     // Catch:{ all -> 0x00c4 }
                                    android.app.Activity r0 = r5     // Catch:{ all -> 0x00c4 }
                                    int r0 = com.bytedance.sdk.openadsdk.utils.Ayh.PLq(r0)     // Catch:{ all -> 0x00c4 }
                                    int r0 = r0 - r7
                                    int r7 = java.lang.Math.abs(r0)     // Catch:{ all -> 0x00c4 }
                                L_0x0046:
                                    android.app.Activity r0 = r5     // Catch:{ all -> 0x00c4 }
                                    android.view.Window r0 = r0.getWindow()     // Catch:{ all -> 0x00c4 }
                                    android.view.View r0 = r0.getDecorView()     // Catch:{ all -> 0x00c4 }
                                    int r1 = r0.getPaddingLeft()     // Catch:{ all -> 0x00c4 }
                                    int r2 = r0.getPaddingRight()     // Catch:{ all -> 0x00c4 }
                                    int r3 = r0.getPaddingBottom()     // Catch:{ all -> 0x00c4 }
                                    if (r7 != 0) goto L_0x00ba
                                    int r7 = r0.getPaddingTop()     // Catch:{ all -> 0x00c4 }
                                    int r4 = r4     // Catch:{ all -> 0x00c4 }
                                    r5 = 1
                                    if (r4 != r5) goto L_0x007c
                                    android.app.Activity r4 = r5     // Catch:{ all -> 0x00c4 }
                                    android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x00c4 }
                                    android.content.res.Configuration r4 = r4.getConfiguration()     // Catch:{ all -> 0x00c4 }
                                    int r4 = r4.orientation     // Catch:{ all -> 0x00c4 }
                                    if (r4 != r5) goto L_0x007c
                                    float r8 = com.bytedance.sdk.openadsdk.utils.Ayh.Is()     // Catch:{ all -> 0x00c4 }
                                L_0x0079:
                                    int r8 = (int) r8     // Catch:{ all -> 0x00c4 }
                                    int r7 = r7 + r8
                                    goto L_0x00a1
                                L_0x007c:
                                    int r4 = r4     // Catch:{ all -> 0x00c4 }
                                    if (r4 != r8) goto L_0x00a1
                                    android.app.Activity r4 = r5     // Catch:{ all -> 0x00c4 }
                                    android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x00c4 }
                                    android.content.res.Configuration r4 = r4.getConfiguration()     // Catch:{ all -> 0x00c4 }
                                    int r4 = r4.orientation     // Catch:{ all -> 0x00c4 }
                                    if (r4 != r8) goto L_0x00a1
                                    boolean r8 = r6     // Catch:{ all -> 0x00c4 }
                                    if (r8 == 0) goto L_0x0098
                                    float r8 = com.bytedance.sdk.openadsdk.utils.Ayh.Is()     // Catch:{ all -> 0x00c4 }
                                    int r8 = (int) r8     // Catch:{ all -> 0x00c4 }
                                    int r1 = r1 + r8
                                L_0x0098:
                                    boolean r8 = r7     // Catch:{ all -> 0x00c4 }
                                    if (r8 == 0) goto L_0x00a1
                                    float r8 = com.bytedance.sdk.openadsdk.utils.Ayh.Is()     // Catch:{ all -> 0x00c4 }
                                    goto L_0x0079
                                L_0x00a1:
                                    boolean r8 = r0.isAttachedToWindow()     // Catch:{ all -> 0x00c4 }
                                    if (r8 == 0) goto L_0x00ac
                                    r0.setPadding(r1, r7, r2, r3)     // Catch:{ all -> 0x00c4 }
                                    r6.Is = r5     // Catch:{ all -> 0x00c4 }
                                L_0x00ac:
                                    float r7 = r8     // Catch:{ all -> 0x00c4 }
                                    r8 = 1120403456(0x42c80000, float:100.0)
                                    int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                                    if (r7 != 0) goto L_0x00b9
                                    r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                                    r0.setBackgroundColor(r7)     // Catch:{ all -> 0x00c4 }
                                L_0x00b9:
                                    return
                                L_0x00ba:
                                    boolean r7 = r6.Is     // Catch:{ all -> 0x00c4 }
                                    if (r7 == 0) goto L_0x00c4
                                    r7 = 0
                                    r0.setPadding(r1, r7, r2, r3)     // Catch:{ all -> 0x00c4 }
                                    r6.Is = r7     // Catch:{ all -> 0x00c4 }
                                L_0x00c4:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Is.eAq.vDE.AnonymousClass1.Is(int, int):void");
                            }
                        };
                        activity.getWindow().getDecorView().addOnLayoutChangeListener(this.Is);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public float[] Is(int i) {
        float[] fArr = new float[2];
        Activity activity = this.vDE.Vf;
        View decorView = activity.getWindow().getDecorView();
        if (Build.VERSION.SDK_INT < 35 || this.vDE.vDE.DDX() != 100.0f) {
            fArr[0] = (float) (decorView.getWidth() - (decorView.getPaddingLeft() * 2));
            fArr[1] = (float) (decorView.getHeight() - (decorView.getPaddingTop() * 2));
        } else {
            fArr[0] = (float) (decorView.getWidth() - decorView.getPaddingLeft());
            fArr[1] = (float) (decorView.getHeight() - decorView.getPaddingTop());
        }
        fArr[0] = (float) Ayh.Eq(activity, fArr[0]);
        float Eq = (float) Ayh.Eq(activity, fArr[1]);
        fArr[1] = Eq;
        if (fArr[0] < 10.0f || Eq < 10.0f) {
            fArr = vDE(this.Is);
        }
        if (!(activity.getResources() == null || activity.getResources().getConfiguration() == null)) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i) {
                if (i == 2) {
                    float f = fArr[0];
                    float f2 = fArr[1];
                    if (f < f2) {
                        fArr[1] = f;
                        fArr[0] = f2;
                    }
                } else {
                    float f3 = fArr[0];
                    float f4 = fArr[1];
                    if (f3 > f4) {
                        fArr[1] = f3;
                        fArr[0] = f4;
                    }
                }
            }
        }
        return fArr;
    }

    public void Is() {
        Ayh.Is(this.vDE.Vf);
        this.vDE.Vf.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (!eAq.this.vDE.Vf.isFinishing()) {
                            eAq.this.vDE.Vf.getWindow().getDecorView().postDelayed(new Runnable() {
                                public void run() {
                                    Ayh.Is(eAq.this.vDE.Vf);
                                }
                            }, 2500);
                        }
                    } catch (Exception e) {
                        ySz.Eq("TTAD.RFSM", e.getMessage());
                    }
                }
            }
        });
    }

    private static void Is(Activity activity, int i) {
        if (activity.getRequestedOrientation() != i) {
            activity.setRequestedOrientation(i);
        }
    }
}
