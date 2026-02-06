package com.bytedance.adsdk.ugeno.EM;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.EM.EM.EM;
import com.bytedance.adsdk.ugeno.EM.EM.Eq;
import com.bytedance.adsdk.ugeno.EM.EM.PLq;
import com.bytedance.adsdk.ugeno.EM.EM.eAq;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.EM.vDE.Is;
import com.bytedance.adsdk.ugeno.core.eV;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class VH implements PLq {
    private eV EM;
    private Eq Eq;
    private Is Is;
    private boolean eV;
    private boolean rJU;
    private Map<String, List<com.bytedance.adsdk.ugeno.EM.EM.Eq>> vDE;

    public static class Is {
        public Map<String, List<com.bytedance.adsdk.ugeno.EM.EM.Eq>> Is;
        public Map<String, com.bytedance.adsdk.ugeno.EM.EM.Eq> vDE;

        public Is(Map<String, List<com.bytedance.adsdk.ugeno.EM.EM.Eq>> map, Map<String, com.bytedance.adsdk.ugeno.EM.EM.Eq> map2) {
            this.Is = map;
            this.vDE = map2;
        }
    }

    public VH(Eq eq, Is is) {
        this.Eq = eq;
        this.Is = is;
        if (is != null) {
            this.vDE = is.Is;
        }
    }

    public void EM() {
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is2 = Is("animateState");
        if (Is2 != null && !Is2.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next : Is2) {
                if (next != null) {
                    next.Is((PLq) this);
                    next.Is(new Object[0]);
                }
            }
        }
    }

    public void Eq() {
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> list;
        Is is = this.Is;
        if (is != null) {
            for (Map.Entry next : is.Is.entrySet()) {
                if (!(next == null || (list = (List) next.getValue()) == null || list.isEmpty())) {
                    for (com.bytedance.adsdk.ugeno.EM.EM.Eq eq : list) {
                        if (eq instanceof EM) {
                            eq.Is((PLq) this);
                            eq.Is(new Object[0]);
                        }
                    }
                }
            }
        }
    }

    public void Is(eV eVVar) {
        this.EM = eVVar;
    }

    public void eV() {
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is2 = Is("timer");
        if (Is2 != null && !Is2.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next : Is2) {
                if (next != null) {
                    next.Is((PLq) this);
                    next.Is(new Object[0]);
                }
            }
        }
    }

    public void vDE() {
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is2 = Is("twist");
        if (Is2 != null && !Is2.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next : Is2) {
                if (next != null) {
                    next.Is((PLq) this);
                    next.Is(new Object[0]);
                }
            }
        }
    }

    public void Is() {
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is2 = Is("shake");
        if (Is2 != null && !Is2.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next : Is2) {
                if (next != null) {
                    next.Is((PLq) this);
                    next.Is(new Object[0]);
                }
            }
        }
    }

    public com.bytedance.adsdk.ugeno.EM.EM.Eq vDE(String str) {
        Map<String, com.bytedance.adsdk.ugeno.EM.EM.Eq> map;
        if (this.Is == null || TextUtils.isEmpty(str) || (map = this.Is.vDE) == null) {
            return null;
        }
        return map.get(str);
    }

    public boolean Is(MotionEvent motionEvent) {
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is2 = Is("touchStart");
        if (Is2 != null && !Is2.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next : Is2) {
                if (next instanceof eAq) {
                    next.Is((PLq) this);
                    next.Is(motionEvent);
                }
            }
        }
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is3 = Is("touchEnd");
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is4 = Is("tap");
        List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is5 = Is("slide");
        if (Is2 != null && !Is2.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next2 : Is3) {
                if (next2 instanceof PLq) {
                    next2.Is((PLq) this);
                    this.rJU = next2.Is(motionEvent);
                }
            }
        }
        if ((Is4 == null || Is4.isEmpty()) && (Is5 == null || Is5.isEmpty())) {
            return this.rJU;
        }
        if (this.rJU && motionEvent.getAction() == 1) {
            return true;
        }
        if (Is4 != null && !Is4.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next3 : Is4) {
                if (next3 instanceof com.bytedance.adsdk.ugeno.EM.EM.VH) {
                    next3.Is((PLq) this);
                    this.eV = next3.Is(motionEvent);
                }
            }
        }
        if (this.eV) {
            return true;
        }
        if (Is5 != null && !Is5.isEmpty()) {
            for (com.bytedance.adsdk.ugeno.EM.EM.Eq next4 : Is5) {
                if (next4 instanceof com.bytedance.adsdk.ugeno.EM.EM.eV) {
                    next4.Is((PLq) this);
                    return next4.Is(motionEvent);
                }
            }
        }
        return this.eV;
    }

    private void Is(String str, List<rJU.Is> list) {
        com.bytedance.adsdk.ugeno.EM.vDE.Is Is2;
        if (list != null && !list.isEmpty()) {
            for (rJU.Is next : list) {
                if (!(next == null || (Is2 = Is.C0033Is.Is(this.Eq, str, next)) == null)) {
                    Is2.Is();
                    Is2.vDE();
                }
            }
        }
    }

    public List<com.bytedance.adsdk.ugeno.EM.EM.Eq> Is(String str) {
        Map<String, List<com.bytedance.adsdk.ugeno.EM.EM.Eq>> map = this.vDE;
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.vDE.get(str);
    }

    public void Is(String str, Object... objArr) {
        com.bytedance.adsdk.ugeno.EM.EM.Eq vDE2 = vDE(str);
        if (vDE2 != null) {
            vDE2.Is((PLq) this);
            vDE2.Is(objArr);
        }
    }

    public void Is(Eq eq, String str, List<rJU.Is> list) {
        eV eVVar = this.EM;
        if (eVVar != null) {
            eVVar.Is(eq, str, list);
        }
        Is(str, list);
    }

    public static VH Is(Eq eq, String str) {
        com.bytedance.adsdk.ugeno.EM.EM.Eq Is2;
        if (eq != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                Is is = new Is(new HashMap(), new HashMap());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (!(optJSONObject == null || (Is2 = Eq.Is.Is(eq.PLq().getContext(), eq, optJSONObject, eq.eAq())) == null)) {
                        if (is.Is.containsKey(Is2.EM())) {
                            List list = is.Is.get(Is2.EM());
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(Is2);
                                is.Is.put(Is2.EM(), arrayList);
                            } else {
                                list.add(Is2);
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(Is2);
                            is.Is.put(Is2.EM(), arrayList2);
                        }
                        is.vDE.put(Is2.eV(), Is2);
                    }
                }
                return new VH(eq, is);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
