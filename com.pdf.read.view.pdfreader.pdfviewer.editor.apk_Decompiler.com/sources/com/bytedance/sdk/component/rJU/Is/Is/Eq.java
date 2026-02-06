package com.bytedance.sdk.component.rJU.Is.Is;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.vDE.Is;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Is.EM;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Is.bTR;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Is.eV;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Is.rJU;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Is.vDE;
import java.util.Iterator;
import java.util.List;

public class Eq implements EM {
    private Is Da;
    private bTR EM;
    private vDE Eq;
    private EM Is;
    private Is PLq;
    private Is VH;
    private Is bTR;
    private Is eAq;
    private rJU eV;
    private Is nO;
    private eV rJU;
    private com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Is vDE;

    public Eq() {
        Context rJU2 = Da.bTR().rJU();
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()) {
            this.bTR = Da.bTR().eAq();
            this.Is = new EM(rJU2, this.bTR);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()) {
            if (Da.bTR().nO() != null) {
                this.VH = Da.bTR().nO();
            } else {
                this.VH = Da.bTR().vZ();
            }
            this.Eq = new vDE(rJU2, this.VH);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()) {
            this.Da = Da.bTR().vZ();
            this.vDE = new com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Is(rJU2, this.Da);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()) {
            this.nO = Da.bTR().vZ();
            this.EM = new bTR(rJU2, this.nO);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()) {
            this.PLq = Da.bTR().Bm();
            this.eV = new rJU(rJU2, this.PLq);
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU()) {
            this.eAq = Da.bTR().sWS();
            this.rJU = new eV(rJU2, this.eAq);
        }
    }

    public void Is(com.bytedance.sdk.component.rJU.Is.EM.Is is, int i) {
        if (is != null) {
            try {
                is.vDE(System.currentTimeMillis());
                if (is.EM() == 0 && is.eV() == 1) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()) {
                        this.Is.Is(is);
                    }
                } else if (is.EM() == 3 && is.eV() == 2) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()) {
                        this.Eq.Is(is);
                    }
                } else if (is.EM() == 0 && is.eV() == 2) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()) {
                        this.vDE.Is(is);
                    }
                } else if (is.EM() == 1 && is.eV() == 2) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()) {
                        this.EM.Is(is);
                    }
                } else if (is.EM() == 1 && is.eV() == 3) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()) {
                        this.eV.Is(is);
                    }
                } else if (is.EM() == 2 && is.eV() == 3 && com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU()) {
                    this.rJU.Is(is);
                }
            } catch (Throwable unused) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.JB(), 1);
            }
        }
    }

    public List<com.bytedance.sdk.component.rJU.Is.EM.Is> vDE(com.bytedance.sdk.component.rJU.Is.EM.Is is, int i) {
        if (is.EM() != 0 || is.eV() != 1 || !com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()) {
            if (is.EM() == 3 && is.eV() == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()) {
                if (this.VH.vDE() > i) {
                    return this.Eq.Is(this.VH.vDE() - i, "_id");
                }
            } else if (is.EM() == 0 && is.eV() == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()) {
                if (this.Da.vDE() > i) {
                    List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is2 = this.vDE.Is(this.Da.vDE() - i, "_id");
                    if (!(Is2 == null || Is2.size() == 0)) {
                        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.zN(), 1);
                    }
                    return Is2;
                }
            } else if (is.EM() == 1 && is.eV() == 2 && com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()) {
                if (this.nO.vDE() > i) {
                    List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is3 = this.EM.Is(this.nO.vDE() - i, "_id");
                    if (!(Is3 == null || Is3.size() == 0)) {
                        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.aW(), 1);
                    }
                    return Is3;
                }
            } else if (is.EM() == 1 && is.eV() == 3 && com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()) {
                if (this.PLq.vDE() > i) {
                    List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is4 = this.eV.Is(this.PLq.vDE() - i, "_id");
                    if (!(Is4 == null || Is4.size() == 0)) {
                        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.vW(), 1);
                    }
                    return Is4;
                }
            } else if (is.EM() == 2 && is.eV() == 3 && com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU() && this.eAq.vDE() > i) {
                return this.rJU.Is(this.eAq.vDE() - i, "_id");
            }
            return null;
        } else if (this.bTR.vDE() <= i) {
            return null;
        } else {
            List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is5 = this.Is.Is(this.bTR.vDE() - i, "_id");
            if (!(Is5 == null || Is5.size() == 0)) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.hi(), 1);
            }
            return Is5;
        }
    }

    public void Is(int i, List<com.bytedance.sdk.component.rJU.Is.EM.Is> list) {
        if (list != null && list.size() != 0 && list.get(0) != null) {
            com.bytedance.sdk.component.rJU.Is.EM.Is is = list.get(0);
            if (i == 200 || i == -1) {
                com.bytedance.sdk.component.rJU.Is.vDE.Is.Is is2 = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM;
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is2.sIi(), list.size());
                if (i != 200) {
                    com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is2.pM(), list.size());
                }
                if (is.EM() == 0 && is.eV() == 1) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()) {
                        this.Is.vDE(list);
                    }
                } else if (is.EM() == 3 && is.eV() == 2) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()) {
                        this.Eq.vDE(list);
                    }
                } else if (is.EM() == 0 && is.eV() == 2) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()) {
                        this.vDE.vDE(list);
                    }
                } else if (is.EM() == 1 && is.eV() == 2) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()) {
                        this.EM.vDE(list);
                    }
                } else if (is.EM() == 1 && is.eV() == 3) {
                    if (com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()) {
                        this.eV.vDE(list);
                    }
                } else if (is.EM() == 2 && is.eV() == 3 && com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU()) {
                    this.rJU.vDE(list);
                }
            }
        }
    }

    public List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is(int i, int i2, List<String> list) {
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Is()) {
            List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is2 = this.Is.Is("_id");
            if (Is(Is2, list)) {
                Is2.size();
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.iEF(), 1);
                return Is2;
            }
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.eV()) {
            List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is3 = this.Eq.Is("_id");
            if (Is(Is3, list)) {
                Is3.size();
                return Is3;
            }
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE()) {
            List<com.bytedance.sdk.component.rJU.Is.EM.Is> Is4 = this.vDE.Is("_id");
            if (Is(Is4, list)) {
                Is4.size();
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.Xfp(), 1);
                return Is4;
            }
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq()) {
            List<com.bytedance.sdk.component.rJU.Is.EM.Is> vDE2 = this.EM.vDE("_id");
            if (Is(vDE2, list)) {
                vDE2.size();
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.DaZ(), 1);
                return vDE2;
            }
        }
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.EM()) {
            List<com.bytedance.sdk.component.rJU.Is.EM.Is> vDE3 = this.eV.vDE("_id");
            if (Is(vDE3, list)) {
                vDE3.size();
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.SSI(), 1);
                return vDE3;
            }
        }
        if (!com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU()) {
            return null;
        }
        List<com.bytedance.sdk.component.rJU.Is.EM.Is> vDE4 = this.rJU.vDE("_id");
        if (!Is(vDE4, list)) {
            return null;
        }
        vDE4.size();
        return vDE4;
    }

    private boolean Is(List<com.bytedance.sdk.component.rJU.Is.EM.Is> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.rJU.Is.EM.Is> it2 = list.iterator();
                while (it2.hasNext()) {
                    com.bytedance.sdk.component.rJU.Is.EM.Is next = it2.next();
                    if (next != null) {
                        String Eq2 = next.Eq();
                        if (!TextUtils.isEmpty(Eq2) && list2.contains(Eq2)) {
                            it2.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return list != null && !list.isEmpty();
    }

    public boolean Is(int i, boolean z) {
        eV eVVar;
        rJU rju;
        bTR btr;
        com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Is is;
        vDE vde;
        EM em;
        if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Is() && (em = this.Is) != null && em.Is(i)) {
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.Bm(), 1);
            return true;
        } else if (com.bytedance.sdk.component.rJU.Is.vDE.Is.eV() && (vde = this.Eq) != null && vde.Is(i)) {
            return true;
        } else {
            if (com.bytedance.sdk.component.rJU.Is.vDE.Is.vDE() && (is = this.vDE) != null && is.Is(i)) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.sWS(), 1);
                return true;
            } else if (com.bytedance.sdk.component.rJU.Is.vDE.Is.Eq() && (btr = this.EM) != null && btr.Is(i)) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.YWK(), 1);
                return true;
            } else if (com.bytedance.sdk.component.rJU.Is.vDE.Is.EM() && (rju = this.eV) != null && rju.Is(i)) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.uQ(), 1);
                return true;
            } else if (!com.bytedance.sdk.component.rJU.Is.vDE.Is.rJU() || (eVVar = this.rJU) == null || !eVVar.Is(i)) {
                return false;
            } else {
                return true;
            }
        }
    }

    public void Is(int i, long j) {
        EM em = this.Is;
        if (em != null) {
            em.Is(i, j);
        }
        vDE vde = this.Eq;
        if (vde != null) {
            vde.Is(i, j);
        }
        com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Is is = this.vDE;
        if (is != null) {
            is.Is(i, j);
        }
        bTR btr = this.EM;
        if (btr != null) {
            btr.Is(i, j);
        }
        rJU rju = this.eV;
        if (rju != null) {
            rju.Is(i, j);
        }
        eV eVVar = this.rJU;
        if (eVVar != null) {
            eVVar.Is(i, j);
        }
    }
}
