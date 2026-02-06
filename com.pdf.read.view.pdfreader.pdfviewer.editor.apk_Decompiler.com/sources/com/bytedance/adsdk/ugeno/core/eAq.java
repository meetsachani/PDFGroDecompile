package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.adsdk.ugeno.EM.Is.Is;
import com.bytedance.adsdk.ugeno.Eq.vDE;
import com.bytedance.adsdk.ugeno.core.bTR;
import com.bytedance.adsdk.ugeno.eV;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.adsdk.ugeno.vDE.Is;
import com.ironsource.m5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class eAq {
    private boolean Bm;
    private bTR Da;
    private VH Dv;
    private Da EM;
    private Eq<View> Eq;
    private float ID;
    private Context Is;
    private boolean PLq = true;
    private String VH;
    private eV YWK;
    private YWK bTR;
    private boolean eAq = false;
    private sWS eV;
    private PLq nO;
    private ID rJU;
    private List<String> sWS;
    private float uQ;
    private JSONObject vDE;
    private Is vZ;

    public eAq(Context context) {
        this.Is = context;
    }

    public void Is(String str, PLq pLq) {
        this.nO = pLq;
        this.VH = str;
        if (pLq != null) {
            this.vDE = pLq.Is();
        }
    }

    public Eq<View> vDE(bTR.Is is, Eq<View> eq) {
        List<bTR.Is> Eq2;
        Is.C0040Is is2 = null;
        if (!bTR.EM(is)) {
            return null;
        }
        String Eq3 = is.Eq();
        vDE Is2 = EM.Is(Eq3);
        if (Is2 == null) {
            Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(Eq3)));
            this.Bm = true;
            if (this.sWS == null) {
                this.sWS = new ArrayList();
            }
            this.sWS.add(Eq3);
            return null;
        }
        Eq<View> Is3 = Is2.Is(this.Is);
        if (Is3 == null) {
            return null;
        }
        Is3.bTR(vDE.Is(is.Is(), this.vDE));
        Is3.Da(Eq3);
        Is3.Eq(is.EM());
        Is3.Is(is);
        Is3.Is(this.nO);
        if (eq instanceof com.bytedance.adsdk.ugeno.vDE.Is) {
            com.bytedance.adsdk.ugeno.vDE.Is is3 = (com.bytedance.adsdk.ugeno.vDE.Is) eq;
            Is3.Is(is3);
            is2 = is3.nO();
        }
        Iterator<String> keys = is.EM().keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String Is4 = vDE.Is(is.EM().optString(next), this.vDE);
            Is3.Is(next, Is4);
            if (is2 != null) {
                is2.Is(this.Is, next, Is4);
            }
        }
        if (Is3 instanceof com.bytedance.adsdk.ugeno.vDE.Is) {
            List<bTR.Is> eV2 = is.eV();
            if (eV2 == null || eV2.size() <= 0) {
                if (TextUtils.equals(Is3.JB(), "RecyclerLayout") && (Eq2 = this.Da.Eq()) != null && Eq2.size() > 0) {
                    for (bTR.Is vDE2 : Eq2) {
                        Eq<View> vDE3 = vDE(vDE2, Is3);
                        if (vDE3 != null && vDE3.sp()) {
                            ((com.bytedance.adsdk.ugeno.vDE.Is) Is3).Is((Eq) vDE3);
                        }
                    }
                }
                return Is3;
            }
            if (TextUtils.equals(Is3.JB(), "Swiper") && eV2.size() != 1) {
                Log.e("UGTemplateEngine", "Swiper must be only one widget");
            }
            for (bTR.Is vDE4 : eV2) {
                Eq<View> vDE5 = vDE(vDE4, Is3);
                if (vDE5 != null && vDE5.sp()) {
                    ((com.bytedance.adsdk.ugeno.vDE.Is) Is3).Is((Eq) vDE5);
                }
            }
        }
        if (is2 != null) {
            Is3.Is(is2.Is());
        }
        this.Eq = Is3;
        return Is3;
    }

    public Eq<View> Is(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.vDE = jSONObject2;
        ID id = this.rJU;
        if (id != null) {
            id.Is();
        }
        bTR btr = new bTR(jSONObject, jSONObject2, jSONObject3);
        this.Da = btr;
        btr.Is(this.uQ, this.ID);
        this.vZ = new com.bytedance.adsdk.ugeno.EM.Is.Is();
        if (!(this.eV instanceof com.bytedance.adsdk.ugeno.core.Is.vDE)) {
            this.Eq = Is(this.Da.Is(), (Eq<View>) null);
            if (this.Dv == null) {
                ID id2 = this.rJU;
                if (id2 != null) {
                    id2.vDE();
                    this.Eq.Is(this.rJU);
                    this.rJU.Eq();
                }
                Is(this.Eq);
                if (this.rJU != null) {
                    uQ uQVar = new uQ();
                    uQVar.Is(0);
                    uQVar.Is((Eq) this.Eq);
                    this.rJU.Is(uQVar);
                }
                return this.Eq;
            }
            throw null;
        }
        this.Da.vDE();
        throw null;
    }

    public Eq<View> Is(bTR.Is is, JSONObject jSONObject, JSONObject jSONObject2) {
        this.vDE = jSONObject;
        ID id = this.rJU;
        if (id != null) {
            id.Is();
        }
        this.vZ = new com.bytedance.adsdk.ugeno.EM.Is.Is();
        if (!(this.eV instanceof com.bytedance.adsdk.ugeno.core.Is.vDE)) {
            this.Eq = Is(is, (Eq<View>) null);
            ID id2 = this.rJU;
            if (id2 != null) {
                id2.vDE();
                this.Eq.Is(this.rJU);
            }
            Is(this.Eq);
            return this.Eq;
        }
        throw null;
    }

    public Eq<View> Is(bTR.Is is, Eq<View> eq) {
        Is.C0040Is is2;
        List<bTR.Is> Eq2;
        if (!bTR.EM(is)) {
            return null;
        }
        String Eq3 = is.Eq();
        vDE Is2 = EM.Is(Eq3);
        if (Is2 == null) {
            this.Bm = true;
            if (this.sWS == null) {
                this.sWS = new ArrayList();
            }
            this.sWS.add(Eq3);
            Eq3 = "View";
            is.Is(Eq3);
            Is2 = EM.Is(Eq3);
            Log.d("UGTemplateEngine", "unknown component; use view widget");
            if (Is2 == null) {
                Log.d("UGTemplateEngine", "not found component ".concat(Eq3));
                return null;
            }
        }
        Eq<View> Is3 = Is2.Is(this.Is);
        if (Is3 == null) {
            return null;
        }
        JSONObject EM2 = is.EM();
        Is3.bTR(vDE.Is(is.Is(), this.vDE));
        Is3.Da(Eq3);
        Is3.Eq(EM2);
        Is3.Is(is);
        Is3.vDE(this.vDE);
        bTR btr = this.Da;
        if (btr == null) {
            Is3.Is(true);
        } else {
            Is3.Is(btr.EM());
        }
        Is3.Is(this.nO);
        Is3.Is(this.vZ);
        Iterator<String> keys = EM2.keys();
        if (eq instanceof com.bytedance.adsdk.ugeno.vDE.Is) {
            com.bytedance.adsdk.ugeno.vDE.Is is3 = (com.bytedance.adsdk.ugeno.vDE.Is) eq;
            is2 = is3.nO();
            Is3.Is(is3);
        } else {
            is2 = null;
        }
        while (keys.hasNext()) {
            String next = keys.next();
            String Is4 = vDE.Is(EM2.optString(next), this.vDE);
            Is3.Is(next, Is4);
            if (this.Dv != null) {
                throw null;
            } else if (is2 != null) {
                is2.Is(this.Is, next, Is4);
            }
        }
        if (is2 != null) {
            Is3.Is(is2.Is());
        }
        if (Is3 instanceof com.bytedance.adsdk.ugeno.vDE.Is) {
            List<bTR.Is> eV2 = is.eV();
            if (eV2 == null || eV2.size() <= 0) {
                if (TextUtils.equals(Is3.JB(), "RecyclerLayout") && (Eq2 = this.Da.Eq()) != null && Eq2.size() > 0) {
                    for (bTR.Is Is5 : Eq2) {
                        Eq<View> Is6 = Is(Is5, Is3);
                        if (Is6 != null && Is6.sp()) {
                            ((com.bytedance.adsdk.ugeno.vDE.Is) Is3).Is((Eq) Is6);
                        }
                    }
                }
                return Is3;
            }
            if (TextUtils.equals(Is3.JB(), "Swiper") && eV2.size() != 1) {
                Log.e("UGTemplateEngine", "Swiper must be only one widget");
            }
            try {
                Collections.sort(eV2, new Comparator<bTR.Is>() {
                    /* renamed from: Is */
                    public int compare(bTR.Is is, bTR.Is is2) {
                        return is.EM().optInt(m5.u, 0) - is2.EM().optInt(m5.u, 0);
                    }
                });
            } catch (Throwable unused) {
            }
            for (bTR.Is Is7 : eV2) {
                Eq<View> Is8 = Is(Is7, Is3);
                if (Is8 != null && !Is8.qeX()) {
                    ((com.bytedance.adsdk.ugeno.vDE.Is) Is3).Is(Is8, Is8.zN());
                }
            }
        }
        this.Eq = Is3;
        return Is3;
    }

    public void vDE(JSONObject jSONObject) {
        ID id = this.rJU;
        if (id != null) {
            id.Eq();
        }
        this.vDE = jSONObject;
        Is((Eq) this.Eq, jSONObject);
        Is(this.Eq);
        if (this.rJU != null) {
            uQ uQVar = new uQ();
            uQVar.Is(0);
            uQVar.Is((Eq) this.Eq);
            this.rJU.Is(uQVar);
        }
    }

    private void vDE(Eq eq) {
        try {
            if (eq.vW() && eq.aW() != null && eq.aW().rJU() != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("i18n", eq.aW().rJU());
                this.vDE.put("xNode", jSONObject);
            }
        } catch (Exception unused) {
        }
    }

    public List<String> vDE() {
        return this.sWS;
    }

    public Eq<View> Is(JSONObject jSONObject) {
        ID id = this.rJU;
        if (id != null) {
            id.Is();
        }
        bTR btr = new bTR(jSONObject, this.vDE);
        this.Da = btr;
        if (!(this.eV instanceof com.bytedance.adsdk.ugeno.core.Is.vDE)) {
            this.Eq = vDE(btr.Is(), (Eq<View>) null);
            ID id2 = this.rJU;
            if (id2 != null) {
                id2.vDE();
                this.Eq.Is(this.rJU);
            }
            return this.Eq;
        }
        btr.vDE();
        throw null;
    }

    public void Is(Eq eq, JSONObject jSONObject) {
        if (eq != null) {
            if (eq instanceof com.bytedance.adsdk.ugeno.vDE.Is) {
                eq.Is(jSONObject);
                List<Eq<View>> VH2 = ((com.bytedance.adsdk.ugeno.vDE.Is) eq).VH();
                if (VH2 != null && VH2.size() > 0) {
                    for (Eq<View> Is2 : VH2) {
                        Is((Eq) Is2, jSONObject);
                    }
                    return;
                }
                return;
            }
            eq.Is(jSONObject);
        }
    }

    private void Is(Eq<View> eq) {
        List<Eq<View>> VH2;
        if (eq != null) {
            JSONObject DaZ = eq.DaZ();
            Iterator<String> keys = DaZ.keys();
            com.bytedance.adsdk.ugeno.vDE.Is by = eq.by();
            Is.C0040Is nO2 = by != null ? by.nO() : null;
            vDE((Eq) eq);
            while (keys.hasNext()) {
                String next = keys.next();
                String Is2 = vDE.Is(DaZ.optString(next), this.vDE);
                eq.Is(next, Is2);
                if (nO2 != null) {
                    nO2.Is(this.Is, next, Is2);
                }
            }
            eq.Is(this.EM);
            eq.Is(this.eV);
            eq.Is(this.bTR);
            VH vh = this.Dv;
            if (vh != null) {
                eq.Is((rJU) vh);
            }
            eV eVVar = this.YWK;
            if (eVVar != null) {
                eq.Is(eVVar);
            }
            if ((eq instanceof com.bytedance.adsdk.ugeno.vDE.Is) && (VH2 = ((com.bytedance.adsdk.ugeno.vDE.Is) eq).VH()) != null && VH2.size() > 0) {
                for (Eq<View> Is3 : VH2) {
                    Is(Is3);
                }
            }
            if (nO2 != null) {
                eq.Is(nO2.Is());
            }
            eq.vDE();
        }
    }

    public void Is(sWS sws) {
        com.bytedance.adsdk.ugeno.core.Is.Is eV2 = eV.Is().eV();
        if (eV2 == null) {
            this.eV = sws;
        } else if (eV2.Is(sws) == null) {
            this.eV = sws;
        } else {
            throw null;
        }
    }

    public void Is(YWK ywk) {
        this.bTR = ywk;
    }

    public void Is(Eq eq, String str, Object... objArr) {
        List<Eq<View>> VH2;
        if (eq != null) {
            eq.Is(str, objArr);
            if ((eq instanceof com.bytedance.adsdk.ugeno.vDE.Is) && (VH2 = ((com.bytedance.adsdk.ugeno.vDE.Is) eq).VH()) != null && !VH2.isEmpty()) {
                for (Eq<View> Is2 : VH2) {
                    Is((Eq) Is2, str, objArr);
                }
            }
        }
    }

    public boolean Is() {
        return this.Bm;
    }

    public void Is(eV eVVar) {
        this.YWK = eVVar;
    }
}
