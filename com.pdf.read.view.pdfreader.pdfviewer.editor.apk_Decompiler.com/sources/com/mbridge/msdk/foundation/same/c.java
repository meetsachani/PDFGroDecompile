package com.mbridge.msdk.foundation.same;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class c {

    public static abstract class a {
        public abstract void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar);
    }

    public static long a(long j, long j2) {
        return j >= 0 ? j : j2;
    }

    public static String b(List<CampaignEx> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (CampaignEx next : list) {
            if (!(next == null || next.getCreativeId() == 0)) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < arrayList.size()) {
            try {
                CampaignEx campaignEx = (CampaignEx) arrayList.get(i);
                if (campaignEx != null) {
                    long creativeId = campaignEx.getCreativeId();
                    if (i == arrayList.size() - 1) {
                        sb.append(creativeId);
                    } else {
                        sb.append(creativeId);
                        sb.append(",");
                    }
                }
                i++;
            } catch (Exception e) {
                o0.b("SameCommon", "getCreativeID", e);
            }
        }
        return sb.toString();
    }

    public static boolean a(Context context, CampaignEx campaignEx) {
        if (!(context == null || campaignEx == null)) {
            boolean c = t0.c(context, campaignEx.getPackageName());
            boolean c2 = t0.c(campaignEx);
            boolean z = !c2;
            if (campaignEx.getWtick() == 1) {
                return true;
            }
            if (!c2 || !c) {
                return z && !c;
            }
            return true;
        }
    }

    public static void a(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.c cVar, a aVar) {
        a(campaignEx, context, cVar, aVar, 1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0097 A[Catch:{ Exception -> 0x0010 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(com.mbridge.msdk.foundation.entity.CampaignEx r9, android.content.Context r10, com.mbridge.msdk.foundation.same.report.metrics.c r11, com.mbridge.msdk.foundation.same.c.a r12, int r13) {
        /*
            java.lang.String r0 = "m_campaign_ind_unretarget"
            java.lang.String r1 = "m_campaign_ind_retarget"
            if (r9 == 0) goto L_0x00ae
            if (r12 == 0) goto L_0x00ae
            if (r11 != 0) goto L_0x0013
            com.mbridge.msdk.foundation.same.report.metrics.c r11 = new com.mbridge.msdk.foundation.same.report.metrics.c     // Catch:{ Exception -> 0x0010 }
            r11.<init>()     // Catch:{ Exception -> 0x0010 }
            goto L_0x0013
        L_0x0010:
            r9 = move-exception
            goto L_0x00a7
        L_0x0013:
            boolean r2 = com.mbridge.msdk.foundation.tools.t0.c((com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0010 }
            java.lang.String r3 = r9.getPackageName()     // Catch:{ Exception -> 0x0010 }
            int r3 = com.mbridge.msdk.foundation.tools.t0.d(r10, r3)     // Catch:{ Exception -> 0x0010 }
            r4 = 0
            r5 = 1
            if (r10 == 0) goto L_0x0037
            boolean r10 = com.mbridge.msdk.foundation.tools.f.b(r10)     // Catch:{ Exception -> 0x002d }
            if (r10 == 0) goto L_0x002b
            r10 = r5
            goto L_0x0038
        L_0x002b:
            r10 = 2
            goto L_0x0038
        L_0x002d:
            r10 = move-exception
            java.lang.String r6 = "SameCommon"
            java.lang.String r10 = r10.getMessage()     // Catch:{ Exception -> 0x0010 }
            com.mbridge.msdk.foundation.tools.o0.b(r6, r10)     // Catch:{ Exception -> 0x0010 }
        L_0x0037:
            r10 = r4
        L_0x0038:
            com.mbridge.msdk.foundation.same.report.metrics.e r6 = new com.mbridge.msdk.foundation.same.report.metrics.e     // Catch:{ Exception -> 0x0010 }
            r6.<init>()     // Catch:{ Exception -> 0x0010 }
            java.lang.String r7 = "cid"
            java.lang.String r8 = r9.getId()     // Catch:{ Exception -> 0x0010 }
            r6.a(r7, r8)     // Catch:{ Exception -> 0x0010 }
            java.lang.String r7 = "wtick"
            int r8 = r9.getWtick()     // Catch:{ Exception -> 0x0010 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ Exception -> 0x0010 }
            r6.a(r7, r8)     // Catch:{ Exception -> 0x0010 }
            java.lang.String r7 = "retarget_offer"
            int r9 = r9.getRetarget_offer()     // Catch:{ Exception -> 0x0010 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ Exception -> 0x0010 }
            r6.a(r7, r9)     // Catch:{ Exception -> 0x0010 }
            java.lang.String r9 = "ind"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x0010 }
            r6.a(r9, r7)     // Catch:{ Exception -> 0x0010 }
            java.lang.String r9 = "stage"
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x0010 }
            r6.a(r9, r13)     // Catch:{ Exception -> 0x0010 }
            java.lang.String r9 = "ac"
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x0010 }
            r6.a(r9, r13)     // Catch:{ Exception -> 0x0010 }
            java.lang.String r9 = "per"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ Exception -> 0x0010 }
            r6.a(r9, r10)     // Catch:{ Exception -> 0x0010 }
            java.lang.String r9 = "m_campaign_filtered"
            if (r2 == 0) goto L_0x0097
            if (r3 == r5) goto L_0x0090
            r11.a(r9, r6)     // Catch:{ Exception -> 0x0010 }
            r12.a(r9, r11)     // Catch:{ Exception -> 0x0010 }
        L_0x0090:
            r11.a(r1, r6)     // Catch:{ Exception -> 0x0010 }
            r12.a(r1, r11)     // Catch:{ Exception -> 0x0010 }
            goto L_0x00ae
        L_0x0097:
            if (r3 == r5) goto L_0x009a
            goto L_0x00a0
        L_0x009a:
            r11.a(r9, r6)     // Catch:{ Exception -> 0x0010 }
            r12.a(r9, r11)     // Catch:{ Exception -> 0x0010 }
        L_0x00a0:
            r11.a(r0, r6)     // Catch:{ Exception -> 0x0010 }
            r12.a(r0, r11)     // Catch:{ Exception -> 0x0010 }
            goto L_0x00ae
        L_0x00a7:
            boolean r10 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r10 == 0) goto L_0x00ae
            r9.printStackTrace()
        L_0x00ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.c.a(com.mbridge.msdk.foundation.entity.CampaignEx, android.content.Context, com.mbridge.msdk.foundation.same.report.metrics.c, com.mbridge.msdk.foundation.same.c$a, int):void");
    }

    public static boolean b(Context context, CampaignEx campaignEx) {
        if (!(context == null || campaignEx == null)) {
            boolean c = t0.c(context, campaignEx.getPackageName());
            if (!t0.c(campaignEx) && campaignEx.getWtick() != 1 && c) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] split = str.split("\\.");
            if (split.length != 4) {
                return null;
            }
            byte[] bArr = new byte[4];
            int i = 0;
            while (i < 4) {
                int parseInt = Integer.parseInt(split[i]);
                if (parseInt >= 0) {
                    if (parseInt <= 255) {
                        bArr[i] = (byte) parseInt;
                        i++;
                    }
                }
                return null;
            }
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String split : str.split(d9.i.c)) {
                String[] split2 = split.split(d9.i.f4696b);
                String str2 = "";
                if (split2.length == 2) {
                    String str3 = split2[0];
                    if (!TextUtils.isEmpty(str3)) {
                        String str4 = split2[1];
                        if (str4 != null) {
                            str2 = str4;
                        }
                        jSONObject.put(str3, str2);
                    }
                } else if (split2.length == 1) {
                    String str5 = split2[0];
                    if (!TextUtils.isEmpty(str5)) {
                        jSONObject.put(str5, str2);
                    }
                }
            }
            return jSONObject;
        } catch (Exception e) {
            o0.a("SameCommon", "coverReportMessage", e);
            return null;
        } catch (Throwable th) {
            o0.a("SameCommon", "coverReportMessage", th);
            return null;
        }
    }

    public static String a(List<CampaignEx> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < list.size()) {
                try {
                    CampaignEx campaignEx = list.get(i);
                    if (campaignEx != null) {
                        String id = campaignEx.getId();
                        if (i == list.size() - 1) {
                            sb.append(id);
                        } else {
                            sb.append(id);
                            sb.append(",");
                        }
                    }
                    i++;
                } catch (Exception unused) {
                }
            }
            return sb.toString();
        }
        return "";
    }

    public static String a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[1024];
            StringBuilder sb = new StringBuilder();
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return sb.toString();
                }
                sb.append(new String(bArr, 0, read));
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
