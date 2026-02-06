package com.bytedance.sdk.openadsdk.EM.Is;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.rJU.Is.vDE.Eq;
import com.bytedance.sdk.component.rJU.Is.vDE.vDE;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.EM.Is;
import com.bytedance.sdk.openadsdk.EM.eV;
import com.bytedance.sdk.openadsdk.core.settings.VH;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.sWS.Eq.Eq;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class nO implements Eq {
    public ySz<Is> Is;
    private final Eq vDE = Eq.Is();

    /* access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.rJU.Is.EM.Is>> EM(List<com.bytedance.sdk.component.rJU.Is.EM.Is> list) {
        HashMap<String, List<com.bytedance.sdk.component.rJU.Is.EM.Is>> hashMap = new HashMap<>();
        new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.sdk.component.rJU.Is.EM.Is is = list.get(i);
            JSONObject bTR = is.bTR();
            if (bTR != null) {
                String optString = bTR.optString("app_log_url");
                List list2 = hashMap.get(optString);
                if (list2 == null) {
                    list2 = new ArrayList();
                    hashMap.put(optString, list2);
                }
                list2.add(is);
            }
        }
        return hashMap;
    }

    private boolean Eq(List<Is> list) {
        JSONObject Eq;
        if (list == null || list.size() == 0 || (Eq = list.get(0).Eq()) == null) {
            return true;
        }
        return TextUtils.isEmpty(Eq.optString("app_log_url"));
    }

    public eV vDE(List<Eq.Is> list) {
        if (this.Is == null) {
            this.Is = uQ.Eq();
        }
        if (!(list == null || list.size() == 0 || !VH.Is())) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (Eq.Is is : list) {
                    jSONArray.put(is.vDE);
                }
                jSONObject.put("stats_list", jSONArray);
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis / 1000;
                jSONObject.put("ts", j);
                jSONObject.put("ts_ms", currentTimeMillis);
                String EM = com.bytedance.sdk.openadsdk.core.VH.vDE().EM();
                if (EM == null) {
                    EM = "";
                }
                String Is2 = Xfp.Is();
                StringBuilder sb = new StringBuilder(Is2);
                sb.append("-");
                sb.append(currentTimeMillis);
                jSONObject.put("req_sign", com.bytedance.sdk.component.utils.eV.Is(EM + j + BuildConfig.VERSION_NAME));
                jSONObject.put("req_uniq", com.bytedance.sdk.component.utils.eV.Is(sb.toString()));
                return this.Is.vDE(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public void Is(List<com.bytedance.sdk.component.rJU.Is.EM.Is> list, @Nullable vDE vde) {
        com.bytedance.sdk.component.rJU.Is.EM.Is is;
        if (list != null && !list.isEmpty() && uQ.EM().qd() && (is = list.get(0)) != null) {
            byte EM = is.EM();
            final ArrayList arrayList = new ArrayList();
            if (EM == 0) {
                com.bytedance.sdk.openadsdk.uQ.Eq.Is((EM) new EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        return C3038OoooO.cWbN6pumKk("applog");
                    }
                });
                final List<com.bytedance.sdk.component.rJU.Is.EM.Is> list2 = list;
                final vDE vde2 = vde;
                jT.Is((com.bytedance.sdk.component.Da.Eq.vDE) new com.bytedance.sdk.component.Da.Eq.vDE(7, "upload_ad_event") {
                    public void run() {
                        Iterator it2;
                        try {
                            it2 = nO.this.EM(list2).entrySet().iterator();
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.ySz.Eq("OverSeaEventUploadImp", th.getMessage());
                            it2 = null;
                        }
                        if (it2 == null) {
                            vDE vde = vde2;
                            if (vde != null) {
                                vde.Is(arrayList);
                                return;
                            }
                            return;
                        }
                        while (it2.hasNext()) {
                            try {
                                Is.Is(Is.EM);
                                List<com.bytedance.sdk.component.rJU.Is.EM.Is> list = (List) ((Map.Entry) it2.next()).getValue();
                                ArrayList arrayList = new ArrayList();
                                for (com.bytedance.sdk.component.rJU.Is.EM.Is is : list) {
                                    arrayList.add(new Is(is.Eq(), is.bTR()));
                                }
                                eV Is2 = nO.this.Is(arrayList);
                                if (!(vde2 == null || Is2 == null)) {
                                    boolean z = Is2.EM;
                                    if (nO.this.Is((List<Is>) arrayList, Is2)) {
                                        z = true;
                                    }
                                    arrayList.add(new com.bytedance.sdk.component.rJU.Is.vDE.Eq.Is(new com.bytedance.sdk.component.rJU.Is.vDE.Eq.vDE(Is2.Is, Is2.vDE, Is2.Eq, z, ""), list));
                                    if (Is2.vDE == 200) {
                                        Is.Is(Is.EM, true);
                                        com.bytedance.sdk.openadsdk.uQ.Eq.vDE(new EM() {
                                            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                                return C3038OoooO.cWbN6pumKk("applog");
                                            }
                                        });
                                    } else if (z) {
                                        Is.Is(Is.EM, false);
                                        com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                                            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                                return C3038OoooO.cWbN6pumKk("applog");
                                            }
                                        });
                                    } else {
                                        com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                                            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                                return C3038OoooO.cWbN6pumKk("applog");
                                            }
                                        });
                                    }
                                }
                                if (vde2 != null && Is2 == null) {
                                    com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                            return C3038OoooO.cWbN6pumKk("applog");
                                        }
                                    });
                                }
                            } catch (Throwable th2) {
                                com.bytedance.sdk.component.utils.ySz.Eq("OverSeaEventUploadImp", th2.getMessage());
                            }
                        }
                        vDE vde2 = vde2;
                        if (vde2 != null) {
                            vde2.Is(arrayList);
                        }
                    }
                });
            } else if (EM == 1) {
                final ArrayList arrayList2 = new ArrayList();
                for (com.bytedance.sdk.component.rJU.Is.EM.Is next : list) {
                    arrayList2.add(new Eq.Is(next.Eq(), next.bTR()));
                }
                Is.Is(Is.eV);
                if (arrayList2.size() > 0) {
                    com.bytedance.sdk.openadsdk.uQ.Eq.Is((EM) new EM() {
                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                            return C3038OoooO.cWbN6pumKk("stats");
                        }
                    });
                    final vDE vde3 = vde;
                    final List<com.bytedance.sdk.component.rJU.Is.EM.Is> list3 = list;
                    jT.Is((com.bytedance.sdk.component.Da.Eq.vDE) new com.bytedance.sdk.component.Da.Eq.vDE(6, "upload_stats_event") {
                        public void run() {
                            eV vDE2 = nO.this.vDE(arrayList2);
                            if (!(vde3 == null || vDE2 == null)) {
                                arrayList.add(new com.bytedance.sdk.component.rJU.Is.vDE.Eq.Is(new com.bytedance.sdk.component.rJU.Is.vDE.Eq.vDE(vDE2.Is, vDE2.vDE, vDE2.Eq, vDE2.EM, ""), list3));
                                vde3.Is(arrayList);
                                if (vDE2.vDE == 200) {
                                    Is.Is(Is.eV, true);
                                    com.bytedance.sdk.openadsdk.uQ.Eq.vDE(new EM() {
                                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                            return C3038OoooO.cWbN6pumKk("stats");
                                        }
                                    });
                                } else if (vDE2.EM) {
                                    Is.Is(Is.eV, false);
                                    com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                            return C3038OoooO.cWbN6pumKk("stats");
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                                        public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                            return C3038OoooO.cWbN6pumKk("stats");
                                        }
                                    });
                                }
                            }
                            if (vde3 != null && vDE2 == null) {
                                com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new EM() {
                                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                                        return C3038OoooO.cWbN6pumKk("stats");
                                    }
                                });
                            }
                        }
                    });
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean Is(List<Is> list, eV eVVar) {
        int i;
        if (!Eq(list) && (i = eVVar.vDE) >= 400 && i < 500) {
            return true;
        }
        return false;
    }

    public eV Is(List<Is> list) {
        if (this.Is == null) {
            this.Is = uQ.Eq();
        }
        if (this.Is == null) {
            return null;
        }
        int lc = vZ.eC().lc();
        if (3 == lc) {
            return this.Is.Is(this.vDE.Is(this.vDE.Is(list, false), System.currentTimeMillis(), this.vDE.vDE(), true), this.vDE.Is(list), true);
        } else if (2 == lc) {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject vDE2 = this.vDE.vDE();
            JSONObject jSONObject = vDE2;
            this.Is.Is(this.vDE.Is(this.vDE.Is(list, true), currentTimeMillis, jSONObject, true), this.vDE.Is(list), true);
            return this.Is.Is(this.vDE.Is(this.vDE.vDE(list), currentTimeMillis, jSONObject, false), this.vDE.Is(list), false);
        } else {
            return this.Is.Is(this.vDE.Is(list, System.currentTimeMillis(), this.vDE.vDE(), false), this.vDE.Is(list), false);
        }
    }
}
