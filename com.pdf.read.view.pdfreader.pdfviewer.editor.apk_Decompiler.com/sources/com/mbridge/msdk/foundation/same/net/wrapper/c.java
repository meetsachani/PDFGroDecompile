package com.mbridge.msdk.foundation.same.net.wrapper;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import com.facebook.share.internal.ShareConstants;
import com.ironsource.d9;
import com.ironsource.ne;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.foundation.same.net.a;
import com.mbridge.msdk.foundation.same.net.b;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.CustomInfoManager;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.network.h;
import com.mbridge.msdk.tracker.network.i;
import com.mbridge.msdk.tracker.network.k;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static final String TAG = "c";
    protected Context mContext;

    public c(Context context) {
        if (context == null) {
            this.mContext = com.mbridge.msdk.foundation.controller.c.m().d();
        } else {
            this.mContext = context.getApplicationContext();
        }
    }

    private String asUrlParams(Map<String, String> map) {
        if (!(map == null || map.size() == 0)) {
            StringBuilder sb = new StringBuilder();
            try {
                for (String next : map.keySet()) {
                    if (!TextUtils.isEmpty(next)) {
                        String str = map.get(next);
                        if (TextUtils.isEmpty(str)) {
                            str = "";
                        }
                        sb.append(d9.i.c);
                        sb.append(next);
                        sb.append(d9.i.f4696b);
                        sb.append(str);
                    }
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(TAG, e.getMessage());
                }
                sb = null;
            }
            if (sb != null && sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    private static h<?> createRequest(int i, int i2, String str, b bVar, String str2, long j) {
        int i3 = i;
        b bVar2 = bVar;
        if (i3 == 0) {
            return new k(i2, str, str2, j, new i(bVar2));
        } else if (i3 != 1) {
            return null;
        } else {
            return new i(i2, str, str2, j, new i(bVar2));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a5 A[SYNTHETIC, Splitter:B:37:0x00a5] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f6 A[Catch:{ Exception -> 0x00d1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x019f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void post(int r14, java.lang.String r15, com.mbridge.msdk.foundation.same.net.wrapper.e r16, com.mbridge.msdk.foundation.same.net.b r17, boolean r18, boolean r19, java.lang.String r20, long r21) {
        /*
            r13 = this;
            r1 = r15
            r8 = r17
            if (r16 != 0) goto L_0x0012
            com.mbridge.msdk.foundation.same.net.wrapper.e r0 = new com.mbridge.msdk.foundation.same.net.wrapper.e     // Catch:{ Exception -> 0x000d }
            r0.<init>()     // Catch:{ Exception -> 0x000d }
            r9 = r13
            r2 = r0
            goto L_0x0015
        L_0x000d:
            r0 = move-exception
            r9 = r13
            r2 = r16
            goto L_0x002f
        L_0x0012:
            r9 = r13
            r2 = r16
        L_0x0015:
            r13.addExtraParams(r15, r2)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.same.net.wrapper.f.k(r2)     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.same.net.utils.c r0 = com.mbridge.msdk.foundation.same.net.utils.c.b()     // Catch:{ Exception -> 0x002b }
            com.mbridge.msdk.foundation.same.net.e r0 = r0.a((com.mbridge.msdk.foundation.same.net.wrapper.e) r2)     // Catch:{ Exception -> 0x002b }
            if (r0 == 0) goto L_0x002d
            if (r8 == 0) goto L_0x002d
            r8.onSuccess(r0)     // Catch:{ Exception -> 0x002b }
            return
        L_0x002b:
            r0 = move-exception
            goto L_0x002f
        L_0x002d:
            r10 = r2
            goto L_0x0039
        L_0x002f:
            java.lang.String r3 = TAG
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r0)
            goto L_0x002d
        L_0x0039:
            java.lang.String r0 = TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "post url = "
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            com.mbridge.msdk.foundation.tools.o0.c(r0, r2)
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()
            java.lang.String r0 = r0.d
            boolean r0 = r15.contains(r0)
            java.lang.String r11 = ""
            r2 = 1
            if (r0 == 0) goto L_0x0118
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()
            com.mbridge.msdk.setting.g r3 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.DxDJysLV5r(r0)
            if (r3 == 0) goto L_0x0098
            int r4 = r3.K()
            java.util.Map r0 = r10.a()     // Catch:{ Exception -> 0x0081 }
            java.lang.String r5 = "data"
            java.lang.Object r0 = r0.get(r5)     // Catch:{ Exception -> 0x0081 }
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0081 }
            if (r19 != 0) goto L_0x0086
            boolean r0 = com.mbridge.msdk.foundation.same.report.b.a(r3, r5)     // Catch:{ Exception -> 0x007f }
            if (r0 != 0) goto L_0x0086
            return
        L_0x007f:
            r0 = move-exception
            goto L_0x0083
        L_0x0081:
            r0 = move-exception
            r5 = r11
        L_0x0083:
            r0.printStackTrace()
        L_0x0086:
            java.lang.String r0 = r3.k()
            int r6 = r3.y0()
            java.lang.String r7 = r3.a()
            java.lang.String r12 = "a_stid"
            r10.a(r12, r7)
            goto L_0x009d
        L_0x0098:
            r6 = 0
            java.lang.String r0 = "UNKNOWN"
            r4 = r2
            r5 = r11
        L_0x009d:
            java.lang.String r7 = "country_code"
            r10.a(r7, r0)
            r0 = 2
            if (r4 != r0) goto L_0x00f6
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x00d1 }
            if (r0 != 0) goto L_0x00f5
            boolean r0 = com.mbridge.msdk.foundation.same.report.b.a(r3, r5)     // Catch:{ Exception -> 0x00d1 }
            r3 = 3
            if (r0 == 0) goto L_0x00d3
            if (r6 == r2) goto L_0x00b6
            if (r6 != r3) goto L_0x0190
        L_0x00b6:
            com.mbridge.msdk.foundation.same.net.f r2 = com.mbridge.msdk.foundation.same.net.f.b()     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = r0.j     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ Exception -> 0x00d1 }
            int r4 = r0.n     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r5 = r10.toString()     // Catch:{ Exception -> 0x00d1 }
            r6 = 0
            r7 = r17
            r2.a(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x00d1 }
            return
        L_0x00d1:
            r0 = move-exception
            goto L_0x0113
        L_0x00d3:
            if (r19 == 0) goto L_0x0190
            if (r6 == r2) goto L_0x00db
            if (r6 != r3) goto L_0x00da
            goto L_0x00db
        L_0x00da:
            return
        L_0x00db:
            com.mbridge.msdk.foundation.same.net.f r2 = com.mbridge.msdk.foundation.same.net.f.b()     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = r0.j     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ Exception -> 0x00d1 }
            int r4 = r0.n     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r5 = r10.toString()     // Catch:{ Exception -> 0x00d1 }
            r6 = 0
            r7 = r17
            r2.a(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x00d1 }
        L_0x00f5:
            return
        L_0x00f6:
            if (r4 != r2) goto L_0x0190
            com.mbridge.msdk.foundation.same.net.f r2 = com.mbridge.msdk.foundation.same.net.f.b()     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = r0.j     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ Exception -> 0x00d1 }
            int r4 = r0.n     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r5 = r10.toString()     // Catch:{ Exception -> 0x00d1 }
            r6 = 0
            r7 = r17
            r2.a(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x00d1 }
            return
        L_0x0113:
            r0.printStackTrace()
            goto L_0x0190
        L_0x0118:
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()
            java.lang.String r0 = r0.h
            boolean r0 = r15.contains(r0)
            if (r0 == 0) goto L_0x0155
            com.mbridge.msdk.setting.h r0 = com.mbridge.msdk.setting.h.b()
            com.mbridge.msdk.setting.g r0 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.DxDJysLV5r(r0)
            if (r0 == 0) goto L_0x0190
            com.mbridge.msdk.setting.a r0 = r0.j()
            if (r0 == 0) goto L_0x0190
            int r0 = r0.h()
            if (r0 != r2) goto L_0x0190
            com.mbridge.msdk.foundation.same.net.f r1 = com.mbridge.msdk.foundation.same.net.f.b()
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()
            java.lang.String r2 = r0.l
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()
            int r3 = r0.p
            java.lang.String r4 = r10.toString()
            r5 = 0
            r6 = r17
            r1.a(r2, r3, r4, r5, r6)
            return
        L_0x0155:
            com.mbridge.msdk.foundation.same.net.utils.d r0 = com.mbridge.msdk.foundation.same.net.utils.d.h()
            java.lang.String r0 = r0.d0
            boolean r0 = r15.contains(r0)
            if (r0 == 0) goto L_0x0190
            if (r10 == 0) goto L_0x0175
            java.lang.String r0 = "?"
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r15, r0)
            java.lang.String r1 = r10.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L_0x0176
        L_0x0175:
            r0 = r1
        L_0x0176:
            com.mbridge.msdk.foundation.db.middle.b r1 = com.mbridge.msdk.foundation.db.middle.b.a()
            org.json.JSONArray r1 = r1.b()
            if (r1 == 0) goto L_0x018e
            java.lang.String r1 = r1.toString()
            com.mbridge.msdk.foundation.same.net.wrapper.e r10 = new com.mbridge.msdk.foundation.same.net.wrapper.e
            r10.<init>()
            java.lang.String r2 = com.mbridge.msdk.foundation.same.net.wrapper.e.k
            r10.a(r2, r1)
        L_0x018e:
            r3 = r0
            goto L_0x0191
        L_0x0190:
            r3 = r1
        L_0x0191:
            r2 = 1
            r1 = r14
            r4 = r17
            r5 = r20
            r6 = r21
            com.mbridge.msdk.tracker.network.h r0 = createRequest(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x01f6
            if (r10 == 0) goto L_0x01dd
            java.util.Map r1 = r10.a()
            if (r1 == 0) goto L_0x01dd
            java.util.Map r1 = r10.a()
            java.lang.String r2 = "local_rid"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x01ba
            r1 = r11
        L_0x01ba:
            java.lang.String r2 = "local_id"
            r0.a((java.lang.String) r2, (java.lang.String) r1)
            java.util.Map r1 = r10.a()
            java.lang.String r2 = "ad_type"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 == 0) goto L_0x01d2
            goto L_0x01d3
        L_0x01d2:
            r11 = r1
        L_0x01d3:
            r0.a((java.lang.String) r2, (java.lang.String) r11)
            java.util.Map r1 = r10.a()
            r0.a(r1)
        L_0x01dd:
            boolean r1 = r13.canTrack()
            r0.d(r1)
            java.lang.String r1 = "Content-Type"
            java.lang.String r2 = "application/x-www-form-urlencoded"
            r0.b(r1, r2)
            com.mbridge.msdk.tracker.network.l r1 = com.mbridge.msdk.tracker.network.l.a()
            com.mbridge.msdk.tracker.network.u r1 = r1.b()
            r1.a(r0)
        L_0x01f6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.wrapper.c.post(int, java.lang.String, com.mbridge.msdk.foundation.same.net.wrapper.e, com.mbridge.msdk.foundation.same.net.b, boolean, boolean, java.lang.String, long):void");
    }

    public void addExtraParams(String str, e eVar) {
        if (eVar != null) {
            String a = Aa.a();
            if (a == null) {
                a = "";
            }
            eVar.a("channel", a);
            eVar.a("band_width", a.b().a() + "");
            eVar.a(MRAIDPresenter.OPEN, com.mbridge.msdk.foundation.same.a.S);
            if (com.mbridge.msdk.util.b.a() && !TextUtils.isEmpty(str) && str.contains("setting")) {
                String b2 = Aa.b();
                if (!TextUtils.isEmpty(b2)) {
                    eVar.a("keyword", b2);
                }
            }
            String str2 = eVar.a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
            if (str2 != null) {
                String customInfoByUnitId = CustomInfoManager.getInstance().getCustomInfoByUnitId(str2, str);
                if (!TextUtils.isEmpty(customInfoByUnitId)) {
                    eVar.a("ch_info", customInfoByUnitId);
                }
                l e = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), str2);
                if (e != null && !TextUtils.isEmpty(e.a())) {
                    eVar.a("u_stid", e.a());
                }
            }
            if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i()) {
                eVar.a("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                eVar.a("re_domain", "1");
                return;
            }
            return;
        }
        o0.b(TAG, "addExtraParams error, params is null,frame work error");
    }

    public boolean canTrack() {
        return true;
    }

    public void choiceV3OrV5BySetting(int i, e eVar, b bVar, String str, long j) {
        e eVar2;
        g b2 = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        int p0 = TextUtils.isEmpty(str) ? b2.p0() : b2.B();
        String str2 = str;
        String a = d.h().a(str, p0);
        if (p0 < 2) {
            postV5(i, a, eVar, bVar, "campaign", j);
            return;
        }
        if (p0 % 2 == 0) {
            eVar2 = eVar == null ? new e() : eVar;
            JSONArray b3 = com.mbridge.msdk.foundation.db.middle.b.a().b();
            if (b3 != null) {
                String jSONArray = b3.toString();
                int i2 = d.h().i();
                if (i2 <= 0 || jSONArray.length() <= i2) {
                    eVar2.a(e.k, jSONArray);
                } else {
                    post(i, a, eVar2, bVar, "campaign", j);
                    return;
                }
            }
        } else {
            eVar2 = eVar;
        }
        getLoadOrSetting(i, a, eVar2, bVar, "campaign", j);
    }

    public void get(int i, String str, e eVar, b bVar, String str2, long j) {
        get(i, str, eVar, bVar, false, false, str2, j);
    }

    public void getCampaign(int i, String str, e eVar, b bVar, long j) {
        e eVar2;
        try {
            g b2 = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
            int p0 = TextUtils.isEmpty(str) ? b2.p0() : b2.B();
            String str2 = str;
            String a = d.h().a(str, p0);
            if (p0 < 2) {
                postV5(i, a, eVar, bVar, true, "campaign", j);
                return;
            }
            if (p0 % 2 == 0) {
                eVar2 = eVar == null ? new e() : eVar;
                JSONArray b3 = com.mbridge.msdk.foundation.db.middle.b.a().b();
                if (b3 != null) {
                    String jSONArray = b3.toString();
                    int i2 = d.h().i();
                    if (i2 <= 0 || jSONArray.length() <= i2) {
                        eVar2.a(e.k, jSONArray);
                    } else {
                        post(i, a, eVar2, bVar, true, false, "campaign", j);
                        return;
                    }
                }
            } else {
                eVar2 = eVar;
            }
            get(i, a, eVar2, bVar, true, true, "campaign", j);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b(TAG, e.getMessage());
            }
        }
    }

    public void getLoadOrSetting(int i, String str, e eVar, b bVar, String str2, long j) {
        getLoadOrSetting(i, str, eVar, bVar, true, str2, j);
    }

    public void postFocusReport(int i, String str, e eVar, b bVar, String str2, long j) {
        post(i, str, eVar, bVar, false, true, str2, j);
    }

    public void postV5(int i, String str, e eVar, b bVar, String str2, long j) {
        e eVar2 = eVar;
        String str3 = eVar.a().get("sign");
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        eVar.a("ts", currentTimeMillis + "");
        eVar.a(UserDataStore.STATE, SameMD5.getMD5(currentTimeMillis + str3));
        post(i, str, eVar, bVar, false, false, str2, j);
    }

    public void get(int i, String str, e eVar, b bVar, boolean z, boolean z2, String str2, long j) {
        e eVar2;
        e eVar3;
        String str3 = str;
        b bVar2 = bVar;
        String str4 = "";
        if (eVar == null) {
            try {
                eVar2 = new e();
            } catch (Exception e) {
                e = e;
                eVar2 = eVar;
                o0.a(TAG, e.getMessage());
                eVar3 = eVar2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    String str5 = d.h().m;
                    String path = Uri.parse(str).getPath();
                    jSONObject.put(ShareConstants.MEDIA_URI, str5 + path);
                    jSONObject.put("data", eVar3.b());
                } catch (Throwable th) {
                    o0.b(TAG, th.getMessage());
                }
                f.b().a(d.h().m, d.h().q, jSONObject.toString(), true, bVar);
                return;
            }
        } else {
            eVar2 = eVar;
        }
        try {
            addExtraParams(str3, eVar2);
            f.k(eVar2);
            String str6 = eVar2.a().get("sign");
            if (TextUtils.isEmpty(str6)) {
                str6 = str4;
            }
            long currentTimeMillis = System.currentTimeMillis();
            eVar2.a("ts", currentTimeMillis + str4);
            if (com.mbridge.msdk.util.b.a()) {
                eVar2.a(UserDataStore.STATE, SameMD5.getMD5(str6 + currentTimeMillis));
            } else {
                eVar2.a(UserDataStore.STATE, SameMD5.getMD5(currentTimeMillis + str6));
            }
            e a = com.mbridge.msdk.foundation.same.net.utils.c.b().a(eVar2);
            if (!(a == null || bVar2 == null)) {
                bVar2.onSuccess(a);
                return;
            }
        } catch (Exception e2) {
            e = e2;
            o0.a(TAG, e.getMessage());
            eVar3 = eVar2;
            JSONObject jSONObject2 = new JSONObject();
            String str52 = d.h().m;
            String path2 = Uri.parse(str).getPath();
            jSONObject2.put(ShareConstants.MEDIA_URI, str52 + path2);
            jSONObject2.put("data", eVar3.b());
            f.b().a(d.h().m, d.h().q, jSONObject2.toString(), true, bVar);
            return;
        }
        eVar3 = eVar2;
        if (str3.contains(d.h().i) && d.h().s) {
            JSONObject jSONObject22 = new JSONObject();
            String str522 = d.h().m;
            String path22 = Uri.parse(str).getPath();
            jSONObject22.put(ShareConstants.MEDIA_URI, str522 + path22);
            jSONObject22.put("data", eVar3.b());
            f.b().a(d.h().m, d.h().q, jSONObject22.toString(), true, bVar);
            return;
        }
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str3, "?");
        OooOO0o.append(eVar3.toString());
        String sb = OooOO0o.toString();
        g b2 = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        if (sb.length() >= b2.m0() && sb.contains(d.h().i)) {
            post(i, str, eVar3, bVar, z2, false, str2, j);
        } else if (sb.length() < b2.L() || !z) {
            h<?> createRequest = createRequest(i, 0, str, bVar, str2, j);
            if (createRequest != null) {
                if (eVar3.a() != null) {
                    String str7 = eVar3.a().get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                    if (TextUtils.isEmpty(str7)) {
                        str7 = str4;
                    }
                    createRequest.a("local_id", str7);
                    String str8 = eVar3.a().get("ad_type");
                    if (!TextUtils.isEmpty(str8)) {
                        str4 = str8;
                    }
                    createRequest.a("ad_type", str4);
                    createRequest.a(eVar3.a());
                }
                createRequest.d(canTrack());
                com.mbridge.msdk.tracker.network.l.a().b().a(createRequest);
            }
        } else {
            post(i, str, eVar3, bVar, z2, false, str2, j);
        }
    }

    public void getLoadOrSetting(int i, String str, e eVar, b bVar, boolean z, String str2, long j) {
        get(i, str, eVar, bVar, z, false, str2, j);
    }

    public void postV5(int i, String str, e eVar, b bVar, boolean z, String str2, long j) {
        e eVar2 = eVar;
        String str3 = eVar.a().get("sign");
        if (str3 == null) {
            str3 = "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        eVar.a("ts", currentTimeMillis + "");
        eVar.a(UserDataStore.STATE, SameMD5.getMD5(currentTimeMillis + str3));
        post(i, str, eVar, bVar, z, false, str2, j);
    }

    public void get(int i, String str, Map<String, String> map, b bVar, String str2, long j) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("app_id", com.mbridge.msdk.foundation.controller.c.m().b());
        map.put("sdk_version", MBConfiguration.SDK_VERSION);
        map.put(ne.G, "1");
        String asUrlParams = asUrlParams(map);
        if (!TextUtils.isEmpty(asUrlParams)) {
            str = C0810OooO0o.OooO0oo(str, "?", asUrlParams);
        }
        String str3 = str;
        if (MBridgeConstans.DEBUG) {
            C5436HISPj7KHQ7.OooO("get wx scheme url = ", str3, "AppletsModel");
        }
        h<?> createRequest = createRequest(i, 0, str3, bVar, str2, j);
        if (createRequest != null) {
            String str4 = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
            String str5 = "";
            if (TextUtils.isEmpty(str4)) {
                str4 = str5;
            }
            createRequest.a("local_id", str4);
            String str6 = map.get("ad_type");
            if (!TextUtils.isEmpty(str6)) {
                str5 = str6;
            }
            createRequest.a("ad_type", str5);
            createRequest.a(map);
            createRequest.d(canTrack());
            com.mbridge.msdk.tracker.network.l.a().b().a(createRequest);
        }
    }

    public void post(int i, String str, e eVar, b bVar, String str2, long j) {
        post(i, str, eVar, bVar, false, false, str2, j);
    }
}
