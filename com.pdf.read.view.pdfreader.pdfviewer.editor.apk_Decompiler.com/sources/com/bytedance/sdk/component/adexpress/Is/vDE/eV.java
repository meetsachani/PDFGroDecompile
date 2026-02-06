package com.bytedance.sdk.component.adexpress.Is.vDE;

import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.adexpress.EM.EM;
import com.bytedance.sdk.component.adexpress.Is.Eq.Is;
import com.bytedance.sdk.component.adexpress.Is.Is.Is;
import com.bytedance.sdk.component.utils.feP;
import com.ironsource.d9;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class eV extends Eq {
    private static File Is;
    private static volatile eV vDE;
    private AtomicLong Da = new AtomicLong();
    private AtomicBoolean EM = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public AtomicBoolean Eq = new AtomicBoolean(true);
    private AtomicInteger bTR = new AtomicInteger(0);
    private boolean eV = false;
    private AtomicBoolean rJU = new AtomicBoolean(false);

    private eV() {
        nO();
    }

    public static File Da() {
        if (Is == null) {
            try {
                File file = new File(new File(EM.Is(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                Is = file;
            } catch (Throwable unused) {
            }
        }
        return Is;
    }

    private void PLq() {
        if (this.bTR.getAndSet(0) > 0 && System.currentTimeMillis() - this.Da.get() > 600000) {
            bTR();
        }
    }

    private void nO() {
        EM.vDE(new Da(d9.a.f) {
            public void run() {
                Da.Is();
                eV.this.Eq.set(false);
                eV.this.EM();
                eV.this.bTR();
                if (Is.Is().Eq() != null && feP.Is(Is.Is().Eq().vDE()) && Is.Is().Eq() != null) {
                    Is.Is().Eq().EM();
                }
            }
        }, 10);
    }

    public static eV vDE() {
        if (vDE == null) {
            synchronized (eV.class) {
                try {
                    if (vDE == null) {
                        vDE = new eV();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public void EM() {
        com.bytedance.sdk.component.adexpress.Is.Eq.Is vDE2 = Da.vDE();
        if (vDE2 != null && vDE2.Da()) {
            boolean Is2 = Is(vDE2);
            if (!Is2) {
                Da.EM();
            }
            this.eV = Is2;
        }
    }

    public void Eq() {
        nO();
    }

    public void VH() {
        this.rJU.set(true);
        this.eV = false;
        this.EM.set(false);
    }

    public void bTR() {
        Is(false);
    }

    public boolean eV() {
        return this.eV;
    }

    public com.bytedance.sdk.component.adexpress.Is.Eq.Is rJU() {
        return Da.vDE();
    }

    public boolean Is(com.bytedance.sdk.component.adexpress.Is.Eq.Is is) {
        if (is == null) {
            return false;
        }
        return Is(is.Is()) || Is(is.eV()) || Is(is.rJU());
    }

    public File Is() {
        return Da();
    }

    public void Is(boolean z) {
        boolean z2;
        List<Is.C0048Is> list;
        if (!this.Eq.get()) {
            try {
                if (!this.EM.get()) {
                    boolean z3 = true;
                    this.EM.set(true);
                    com.bytedance.sdk.component.adexpress.Is.Eq.Is eV2 = com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq().eV();
                    com.bytedance.sdk.component.adexpress.Is.Eq.Is vDE2 = Da.vDE();
                    if (eV2 != null) {
                        if (eV2.Da()) {
                            if (!Da.vDE(eV2)) {
                                this.EM.set(false);
                                this.Da.set(System.currentTimeMillis());
                                return;
                            }
                            if (com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq() != null) {
                                com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Eq().Eq().post(new Runnable() {
                                    public void run() {
                                        com.bytedance.sdk.component.adexpress.eV.eV.Is().vDE();
                                    }
                                });
                            }
                            Da.Is(eV2);
                            boolean Is2 = (eV2.eV() == null || TextUtils.isEmpty(eV2.eV().Is())) ? false : Is(eV2.eV().Is());
                            if (eV2.Is().size() != 0) {
                                list = Is(eV2, vDE2);
                                z2 = list != null;
                            } else {
                                list = null;
                                z2 = Is2;
                            }
                            if (!Is2) {
                                List<Is.C0048Is> vDE3 = vDE(eV2, vDE2);
                                if (list == null || vDE3 == null) {
                                    list = vDE3;
                                } else {
                                    list.addAll(vDE3);
                                }
                                if (vDE3 == null) {
                                    z3 = false;
                                }
                                if (vDE3 == null) {
                                    this.EM.set(false);
                                }
                                z2 = z3;
                            }
                            if (z2 && Is(eV2)) {
                                Da.Is(eV2);
                                Da.Eq();
                                vDE(list);
                            }
                            EM();
                            this.EM.set(false);
                            this.Da.set(System.currentTimeMillis());
                            PLq();
                            return;
                        }
                    }
                    this.EM.set(false);
                    Is(109);
                } else if (z) {
                    this.bTR.getAndIncrement();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void vDE(boolean z) {
        this.rJU.set(z);
    }
}
