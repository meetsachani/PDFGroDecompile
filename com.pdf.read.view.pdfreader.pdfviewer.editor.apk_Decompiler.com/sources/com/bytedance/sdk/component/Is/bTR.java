package com.bytedance.sdk.component.Is;

import com.bytedance.sdk.component.Is.Dv;
import com.bytedance.sdk.component.Is.EM;
import com.bytedance.sdk.component.Is.HO;
import com.bytedance.sdk.component.Is.feP;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

class bTR implements HO.Is {
    private final boolean Da;
    private final Map<String, EM.vDE> EM = new HashMap();
    private final Map<String, vDE> Eq = new HashMap();
    /* access modifiers changed from: private */
    public final Da Is;
    private final boolean VH;
    private final vZ bTR;
    private final List<YWK> eV = new ArrayList();
    /* access modifiers changed from: private */
    public final Is nO;
    /* access modifiers changed from: private */
    public final Set<EM> rJU = new HashSet();
    private final ySz vDE;

    public static final class Is {
        boolean Is;
        String vDE;

        private Is(boolean z, String str) {
            this.Is = z;
            this.vDE = str;
        }
    }

    public bTR(nO nOVar, Is is, feP fep) {
        this.nO = is;
        this.Is = nOVar.EM;
        ySz ysz = new ySz(fep, nOVar.eAq, nOVar.vZ);
        this.vDE = ysz;
        ysz.Is((HO.Is) this);
        ysz.Is(nOVar.YWK);
        this.bTR = nOVar.VH;
        this.Da = nOVar.Da;
        this.VH = nOVar.sWS;
    }

    private iEF vDE(String str, vDE vde) {
        if (this.VH) {
            return iEF.PRIVATE;
        }
        return this.vDE.Is(this.Da, str, vde);
    }

    public Is Is(YWK ywk, rJU rju) throws Exception {
        vDE vde = this.Eq.get(ywk.EM);
        if (vde != null) {
            try {
                iEF vDE2 = vDE(rju.vDE, vde);
                rju.EM = vDE2;
                if (vDE2 == null) {
                    ywk.toString();
                    throw new ID(-1);
                } else if (vde instanceof eV) {
                    ywk.toString();
                    return Is(ywk, (eV) vde, rju);
                } else if (vde instanceof Eq) {
                    ywk.toString();
                    return Is(ywk, (Eq) vde, vDE2);
                }
            } catch (feP.Is unused) {
                ywk.toString();
                this.eV.add(ywk);
                return new Is(false, Xfp.Is());
            }
        }
        EM.vDE vde2 = this.EM.get(ywk.EM);
        if (vde2 != null) {
            EM Is2 = vde2.Is();
            Is2.Is(ywk.EM);
            iEF vDE3 = vDE(rju.vDE, Is2);
            rju.EM = vDE3;
            if (vDE3 != null) {
                ywk.toString();
                return Is(ywk, Is2, rju);
            }
            ywk.toString();
            Is2.EM();
            throw new ID(-1);
        }
        ywk.toString();
        return null;
    }

    public void Is(String str, eV<?, ?> eVVar) {
        eVVar.Is(str);
        this.Eq.put(str, eVVar);
    }

    public void Is(String str, EM.vDE vde) {
        this.EM.put(str, vde);
    }

    public void Is() {
        for (EM eV2 : this.rJU) {
            eV2.eV();
        }
        this.rJU.clear();
        this.Eq.clear();
        this.EM.clear();
        this.vDE.vDE(this);
    }

    private Is Is(YWK ywk, eV eVVar, rJU rju) throws Exception {
        return new Is(true, Xfp.Is(this.Is.Is(eVVar.Is(Is(ywk.eV, (vDE) eVVar), rju))));
    }

    private Is Is(final YWK ywk, final EM em, rJU rju) throws Exception {
        this.rJU.add(em);
        em.Is(Is(ywk.eV, (vDE) em), rju, new EM.Is() {
            public void Is(Object obj) {
                if (bTR.this.nO != null) {
                    bTR.this.nO.vDE(Xfp.Is(bTR.this.Is.Is(obj)), ywk);
                    bTR.this.rJU.remove(em);
                }
            }

            public void Is(Throwable th) {
                if (bTR.this.nO != null) {
                    bTR.this.nO.vDE(Xfp.Is(th), ywk);
                    bTR.this.rJU.remove(em);
                }
            }
        });
        return new Is(false, Xfp.Is());
    }

    private Is Is(final YWK ywk, Eq eq, iEF ief) throws Exception {
        new Dv(ywk.EM, ief, new Dv.Is() {
        });
        return new Is(false, Xfp.Is());
    }

    private Object Is(String str, vDE vde) throws JSONException {
        return this.Is.Is(str, Is((Object) vde)[0]);
    }

    private static Type[] Is(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }
}
