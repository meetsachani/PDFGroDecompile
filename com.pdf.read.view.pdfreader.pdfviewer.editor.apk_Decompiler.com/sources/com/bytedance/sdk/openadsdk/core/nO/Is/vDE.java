package com.bytedance.sdk.openadsdk.core.nO.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.bTR.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE {
    private static volatile vDE Is;

    public interface Is {
        void Is(int i, String str, String str2);

        void Is(JSONObject jSONObject, String str);
    }

    private void vDE(String str, String str2, String str3, String str4, String str5) {
        Is is = new Is();
        is.Eq(str).eV(str3).EM(str4).vDE(str2).Is(str5).Is(Long.valueOf(System.currentTimeMillis()));
        Eq.Is().Is(is);
        vDE();
    }

    public static vDE Is() {
        if (Is == null) {
            synchronized (vDE.class) {
                try {
                    if (Is == null) {
                        Is = new vDE();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.nO.Da.Is is, String str) {
        if (is != null && !TextUtils.isEmpty(is.Is())) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "_");
            OooOO0o.append(is.Is());
            final String sb = OooOO0o.toString();
            final String Eq = is.Eq();
            final String vDE = is.vDE();
            final String EM = is.EM();
            String eV = is.eV();
            if (TextUtils.isEmpty(eV)) {
                if (str.equals("ad")) {
                    eV = VH.vDE().EM();
                } else if (str.equals("adv3")) {
                    eV = VH.vDE().EM() + "_v3";
                }
            }
            final String str2 = eV;
            jT.Is((Da) new Da("saveUGenTemplate") {
                public void run() {
                    vDE.this.Is(sb, Eq, vDE, EM, str2);
                }
            }, 10);
        }
    }

    /* access modifiers changed from: private */
    public void vDE() {
        int EM = uQ.EM().EM();
        if (EM <= 0) {
            EM = 100;
        }
        List<Is> vDE = Eq.Is().vDE();
        if (vDE != null && !vDE.isEmpty() && EM < vDE.size()) {
            int size = (int) (((float) vDE.size()) - (((float) EM) * 0.75f));
            if (size > 0) {
                TreeMap treeMap = new TreeMap();
                for (Is next : vDE) {
                    treeMap.put(next.EM(), next);
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && i < size) {
                        i++;
                        Is is = (Is) entry.getValue();
                        if (is != null) {
                            hashSet.add(is.Is());
                        }
                    }
                }
                Is((Set<String>) hashSet);
            }
        } else if (vDE != null) {
            vDE.size();
        }
    }

    /* access modifiers changed from: private */
    public void Is(String str, String str2, String str3, String str4, String str5) {
        if (Is(str, str3) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                vDE(str2, str3, str5, str4, str);
            }
        } else if (TextUtils.isEmpty(str4)) {
            Is(str2, str, str3, str5, (Is) null);
        } else {
            vDE(str2, str3, str5, str4, str);
        }
    }

    public void Is(String str, String str2, String str3, String str4, String str5, final Is is) {
        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            String OooO0oo = C0810OooO0o.OooO0oo(str, "_", str3);
            Is Is2 = Is(OooO0oo, str4);
            if (Is2 == null || TextUtils.isEmpty(Is2.eV())) {
                Is(str2, OooO0oo, str4, str5, (Is) new Is() {
                    public void Is(JSONObject jSONObject, String str) {
                        Is is = is;
                        if (is != null) {
                            is.Is(jSONObject, str);
                        }
                    }

                    public void Is(int i, String str, String str2) {
                        Is is = is;
                        if (is != null) {
                            is.Is(i, str, str2);
                        }
                    }
                });
                return;
            }
            Is(Is2);
            if (is != null) {
                try {
                    is.Is(new JSONObject(Is2.eV()), ImagesContract.LOCAL);
                } catch (JSONException unused) {
                    is.Is(2, "parse json exception data is " + Is2.eV(), ImagesContract.LOCAL);
                }
            }
        } else if (is != null) {
            is.Is(1, "id  or md5 is empty", "net");
        }
    }

    private void Is(String str, String str2, String str3, String str4, Is is) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            com.bytedance.sdk.component.bTR.vDE.vDE Eq = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().Eq();
            Eq.vDE(str);
            Eq.Is(7);
            Eq.Is("load_ug_t");
            final Is is2 = is;
            final String str5 = str2;
            final String str6 = str3;
            final String str7 = str;
            final String str8 = str4;
            Eq.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                public void Is(Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                    if (vde != null) {
                        if (vde.rJU()) {
                            String EM2 = vde.EM();
                            if (TextUtils.isEmpty(EM2)) {
                                Is is = is2;
                                if (is != null) {
                                    is.Is(3, "net data is null", "net");
                                    return;
                                }
                                return;
                            }
                            Eq.Is().Is(new Is().Is(str5).vDE(str6).Eq(str7).eV(str8).EM(EM2).Is(Long.valueOf(System.currentTimeMillis())));
                            vDE.this.vDE();
                            if (is2 != null) {
                                try {
                                    is2.Is(new JSONObject(EM2), "net");
                                } catch (JSONException unused) {
                                    is2.Is(2, "parse json exception data is".concat(String.valueOf(EM2)), "net");
                                }
                            }
                        } else {
                            Is is2 = is2;
                            if (is2 != null) {
                                is2.Is(3, "net code error code is " + vde.Is() + " message is " + vde.vDE(), "net");
                            }
                        }
                    }
                }

                public void Is(Eq eq, IOException iOException) {
                    Is is = is2;
                    if (is != null) {
                        is.Is(3, "net error " + iOException.getMessage(), "net");
                    }
                }
            });
        } else if (is != null) {
            is.Is(1, "template url or id  or md5 is empty", "net");
        }
    }

    public Set<Is> Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Eq.Is().Is(str);
    }

    public String Is(String str, String str2, String str3) {
        Is Is2 = Is(C0810OooO0o.OooO0oo(str, "_", str2), str3);
        if (Is2 == null) {
            return null;
        }
        Is(Is2);
        return Is2.eV();
    }

    private Is Is(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return Eq.Is().Is(str, str2);
    }

    private void Is(final Is is) {
        is.Is(Long.valueOf(System.currentTimeMillis()));
        jT.Is((Da) new Da("updateTmplTime") {
            public void run() {
                Eq.Is().Is(is);
            }
        }, 10);
    }

    public void Is(Set<String> set) {
        try {
            Eq.Is().Is(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
