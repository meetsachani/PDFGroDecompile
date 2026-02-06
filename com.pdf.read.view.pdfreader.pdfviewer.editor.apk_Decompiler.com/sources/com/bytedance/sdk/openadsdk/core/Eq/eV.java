package com.bytedance.sdk.openadsdk.core.Eq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.rJU.Eq;
import com.bytedance.adsdk.ugeno.rJU.Is;
import com.bytedance.sdk.openadsdk.Is.Is.vDE;
import com.bytedance.sdk.openadsdk.core.Eq.rJU;
import com.bytedance.sdk.openadsdk.core.model.ySz;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import java.util.ArrayList;
import java.util.List;

public class eV {
    private final rJU.Is Da;
    private final String EM = "BannerSwiperManager";
    /* access modifiers changed from: private */
    public List<Is> Eq = new ArrayList();
    private ySz Is;
    private final View.OnAttachStateChangeListener bTR;
    /* access modifiers changed from: private */
    public int eV = -1;
    private final rJU.vDE rJU;
    /* access modifiers changed from: private */
    public rJU vDE;

    public eV(ySz ysz, Context context, int i, int i2) {
        AnonymousClass1 r0 = new rJU.vDE() {
            public void Is(boolean z) {
                if (!z) {
                    try {
                        eV.this.Eq();
                    } catch (Throwable unused) {
                    }
                } else {
                    eV.this.EM();
                }
            }
        };
        this.rJU = r0;
        AnonymousClass2 r1 = new View.OnAttachStateChangeListener() {
            public void onViewAttachedToWindow(View view) {
                eV.this.eV();
            }

            public void onViewDetachedFromWindow(View view) {
                if (eV.this.Eq != null && !eV.this.Eq.isEmpty()) {
                    for (int i = 0; i < eV.this.Eq.size(); i++) {
                        ((Is) eV.this.Eq.get(i)).rJU();
                    }
                }
                int unused = eV.this.eV = -1;
                if (eV.this.vDE != null) {
                    eV.this.vDE.EM();
                }
            }
        };
        this.bTR = r1;
        AnonymousClass3 r2 = new rJU.Is() {
            public void Is(boolean z) {
                if (!z) {
                    eV.this.Eq();
                } else {
                    eV.this.EM();
                }
            }
        };
        this.Da = r2;
        this.Is = ysz;
        rJU rju = new rJU(context);
        this.vDE = rju;
        rju.addOnAttachStateChangeListener(r1);
        this.vDE.setSwiperWindowFocusChangedListener(r0);
        this.vDE.setSwiperVisibleChangeListener(r2);
        Is(context, (float) i, (float) i2);
    }

    /* access modifiers changed from: private */
    public void EM() {
        rJU rju;
        ySz ysz = this.Is;
        if (!(ysz == null || ysz.vDE() != 1 || (rju = this.vDE) == null)) {
            rju.eV();
        }
        int i = this.eV;
        if (i >= 0) {
            Is(i);
            vDE(this.eV);
        }
    }

    /* access modifiers changed from: private */
    public void Eq() {
        rJU rju;
        ySz ysz = this.Is;
        if (!(ysz == null || ysz.vDE() != 1 || (rju = this.vDE) == null)) {
            rju.rJU();
        }
        if (this.eV >= 0) {
            vDE(-1);
        }
    }

    /* access modifiers changed from: private */
    public void eV() {
        if (this.Is == null) {
            this.Is = new ySz();
        }
        boolean z = false;
        Is EM2 = this.vDE.Is(TextUtils.equals(this.Is.Is(), "vertical") ? 1 : 0).Is("dot").Eq(false).EM(this.Is.EM() == 1).Is(this.Is.vDE() == 1).Eq(this.Is.VH()).eV(this.Is.nO() == 1).EM(this.Is.Da());
        if (this.Is.Eq() == 1) {
            z = true;
        }
        EM2.vDE(z).Da(this.Is.eV()).VH(this.Is.rJU()).bTR(this.Is.bTR());
        this.vDE.setOnPageChangeListener(new Eq() {
            public void Is(boolean z, int i, float f, int i2) {
            }

            public void Is(boolean z, int i, int i2, boolean z2, boolean z3) {
                eV.this.Eq(i);
                int unused = eV.this.eV = i;
                eV.this.Is(i);
                eV.this.vDE(i);
            }

            public void Is(boolean z, int i) {
                if (i == 1 || i == 2) {
                    eV.this.vDE(-1);
                } else if (i == 0) {
                    eV eVVar = eV.this;
                    eVVar.Is(eVVar.eV);
                }
            }
        });
        vDE(this.Eq);
        this.vDE.Eq();
    }

    public void Is(Context context, float f, float f2) {
        int vDE2 = Ayh.vDE(context, f);
        int vDE3 = Ayh.vDE(context, f2);
        ViewGroup.LayoutParams layoutParams = this.vDE.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(vDE2, vDE3);
        }
        layoutParams.width = vDE2;
        layoutParams.height = vDE3;
        this.vDE.setLayoutParams(layoutParams);
    }

    public void vDE(int i) {
        Is is;
        int i2 = 0;
        while (i2 < this.Eq.size()) {
            try {
                if (!(i2 == i || (is = this.Eq.get(i2)) == null)) {
                    is.VH();
                }
                i2++;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public void Eq(int i) {
        Is is;
        try {
            int i2 = this.eV;
            if (!(i2 == -1 || i2 == i || (is = this.Eq.get(i2)) == null)) {
                is.EM();
                is.Da();
            }
            Is is2 = this.Eq.get(i);
            if (is2 != null) {
                is2.eV();
            }
        } catch (Throwable unused) {
        }
    }

    private void vDE(List<Is> list) {
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                this.vDE.Is(list.get(i).Is());
            }
        }
    }

    public void Is(List<Is> list) {
        this.Eq = list;
    }

    public View vDE() {
        return this.vDE;
    }

    public void Is(final int i) {
        Is is;
        try {
            final int size = this.Eq.size();
            if (i < size && (is = this.Eq.get(i)) != null) {
                is.Is((vDE) new vDE() {
                    public void Is() {
                        int i = i + 1;
                        if (i < size) {
                            eV.this.Is(i);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void Is() {
        if (this.vDE != null) {
            try {
                List<Is> list = this.Eq;
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < this.Eq.size(); i++) {
                        this.Eq.get(i).bTR();
                    }
                }
                this.eV = -1;
                this.vDE.EM();
                this.vDE.setSwiperWindowFocusChangedListener((rJU.vDE) null);
                this.vDE.setSwiperVisibleChangeListener((rJU.Is) null);
                this.vDE.removeOnAttachStateChangeListener(this.bTR);
                this.vDE = null;
            } catch (Throwable unused) {
            }
        }
    }
}
