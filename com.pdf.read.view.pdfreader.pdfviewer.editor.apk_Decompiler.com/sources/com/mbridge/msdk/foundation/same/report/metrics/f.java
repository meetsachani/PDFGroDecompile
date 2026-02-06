package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.b;
import com.mbridge.msdk.foundation.same.report.metrics.callback.a;
import com.mbridge.msdk.tracker.e;
import com.mbridge.msdk.tracker.m;
import com.mbridge.msdk.tracker.network.toolbox.i;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class f {
    private Map<String, String> c(String str, c cVar) {
        return (cVar == null || TextUtils.isEmpty(str)) ? new HashMap() : cVar.b(str);
    }

    private Map<String, String> d(String str, c cVar) {
        e eVar = new e();
        try {
            if (str.equals("2000125")) {
                eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(cVar.a("2000123")));
            } else if (str.equals("2000126")) {
                eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(cVar.a("2000125")));
            } else if (str.equals("2000127")) {
                eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(cVar.a("2000123")));
            } else if (str.equals("2000154")) {
                eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(cVar.a("2000126")));
            } else if (str.equals("2000047")) {
                eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(cVar.a("2000123")));
            } else if (str.equals("2000048")) {
                eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(cVar.a("2000123")));
            } else if (str.equals("2000155")) {
                eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(cVar.a("2000154")));
            } else if (str.equals("2000146")) {
                eVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(cVar.a("2000130")));
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    public void a(String str, m mVar, c cVar, a aVar) {
        Map<String, String> d;
        HashMap hashMap = new HashMap();
        if (cVar != null && !TextUtils.isEmpty(str)) {
            try {
                cVar.i(str);
                Map<String, String> b2 = b(str, cVar);
                if (b2 != null) {
                    hashMap.putAll(b2);
                }
                Map<String, String> a = a(str, cVar.w(), mVar);
                if (a != null) {
                    hashMap.putAll(a);
                }
                if (Arrays.asList(b.d).contains(str) && (d = d(str, cVar)) != null) {
                    hashMap.putAll(d);
                }
                Map<String, String> a2 = a(str, cVar);
                if (a2 != null) {
                    hashMap.putAll(a2);
                }
                if (!hashMap.containsKey("lrid") || TextUtils.isEmpty((CharSequence) hashMap.get("lrid"))) {
                    hashMap.put("lrid", cVar.o());
                }
                if (hashMap.containsKey("lrid")) {
                    String str2 = (String) hashMap.get("lrid");
                    if (!TextUtils.isEmpty(str2) && str2.contains("label_second")) {
                        hashMap.put("lrid", str2.replace("label_second", ""));
                    }
                }
                if (hashMap.containsKey("n_lrid")) {
                    String str3 = (String) hashMap.get("n_lrid");
                    if (!TextUtils.isEmpty(str3) && str3.contains("label_second")) {
                        hashMap.put("n_lrid", str3.replace("n_lrid", ""));
                    }
                }
                Map<String, String> c = c(str, cVar);
                if (c != null) {
                    hashMap.putAll(c);
                }
                String str4 = "1";
                if (cVar.c() != null) {
                    if (cVar.c().equals(str4) && Arrays.asList(b.f5607b).contains(str) && cVar.a() != 296) {
                        return;
                    }
                }
                if (Arrays.asList(b.m).contains(str)) {
                    hashMap.put("use_local_dns", i.b().e() ? str4 : "0");
                    if (!i.b().d()) {
                        str4 = "0";
                    }
                    hashMap.put("local_dns_available", str4);
                }
                e a3 = a(str, (Map<String, String>) hashMap);
                if (!(mVar == null || a3 == null)) {
                    mVar.d(a3);
                }
                if (aVar != null) {
                    aVar.a();
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void b(String str, m mVar, c cVar, a aVar) {
        if (cVar != null && !TextUtils.isEmpty(str)) {
            try {
                HashMap hashMap = new HashMap();
                cVar.i(str);
                Map<String, String> a = a(str, cVar.w(), mVar);
                if (a != null) {
                    hashMap.putAll(a);
                }
                Map<String, String> a2 = a(str, cVar);
                if (a2 != null) {
                    hashMap.putAll(a2);
                }
                Map<String, String> c = c(str, cVar);
                if (c != null) {
                    hashMap.putAll(c);
                }
                e a3 = a(str, (Map<String, String>) hashMap);
                if (!(mVar == null || a3 == null)) {
                    mVar.d(a3);
                }
                if (aVar != null) {
                    aVar.a();
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r13v36, types: [java.util.List] */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0053, code lost:
        if (r23.i().getAdType() == 295) goto L_0x0055;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:306:0x0777 A[Catch:{ Exception -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:307:0x0781 A[Catch:{ Exception -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x0790 A[Catch:{ Exception -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:311:0x0793 A[Catch:{ Exception -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:326:0x0806  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00d0 A[Catch:{ Exception -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00d5 A[Catch:{ Exception -> 0x002c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Map<java.lang.String, java.lang.String> b(java.lang.String r22, com.mbridge.msdk.foundation.same.report.metrics.c r23) {
        /*
            r21 = this;
            r1 = r22
            r2 = r23
            java.lang.String r3 = "126_exclude"
            java.lang.String r4 = "rid_n"
            java.lang.String r5 = "cid"
            java.lang.String r6 = "dspid"
            java.lang.String r7 = "ec_temp_id"
            java.lang.String r8 = "endcard_crid"
            java.lang.String r9 = "video_crid"
            java.lang.String r10 = "crid"
            java.lang.String r11 = "vtid"
            com.mbridge.msdk.foundation.same.report.metrics.e r12 = new com.mbridge.msdk.foundation.same.report.metrics.e
            r12.<init>()
            java.lang.String[] r13 = com.mbridge.msdk.foundation.same.report.metrics.b.g     // Catch:{ Exception -> 0x002c }
            java.util.List r13 = java.util.Arrays.asList(r13)     // Catch:{ Exception -> 0x002c }
            boolean r13 = r13.contains(r1)     // Catch:{ Exception -> 0x002c }
            if (r13 == 0) goto L_0x0030
            java.util.Map r1 = r12.a()     // Catch:{ Exception -> 0x002c }
            return r1
        L_0x002c:
            r0 = move-exception
        L_0x002d:
            r1 = r0
            goto L_0x0802
        L_0x0030:
            if (r2 != 0) goto L_0x003e
            java.lang.String r1 = "metrics_data_reason"
            java.lang.String r2 = "metrics 上报时意外为空"
            r12.a(r1, r2)     // Catch:{ Exception -> 0x002c }
            java.util.Map r1 = r12.a()     // Catch:{ Exception -> 0x002c }
            return r1
        L_0x003e:
            java.util.ArrayList r13 = new java.util.ArrayList     // Catch:{ Exception -> 0x002c }
            r13.<init>()     // Catch:{ Exception -> 0x002c }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r23.i()     // Catch:{ all -> 0x0058 }
            if (r14 == 0) goto L_0x0063
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = r23.i()     // Catch:{ all -> 0x0058 }
            int r14 = r14.getAdType()     // Catch:{ all -> 0x0058 }
            r15 = 295(0x127, float:4.13E-43)
            if (r14 != r15) goto L_0x0063
        L_0x0055:
            r14 = r21
            goto L_0x00a8
        L_0x0058:
            r0 = move-exception
            r14 = r0
            java.lang.String r15 = "SameMetricsReport"
            java.lang.String r14 = r14.getMessage()     // Catch:{ Exception -> 0x002c }
            com.mbridge.msdk.foundation.tools.o0.b(r15, r14)     // Catch:{ Exception -> 0x002c }
        L_0x0063:
            java.lang.String[] r14 = com.mbridge.msdk.foundation.same.report.metrics.b.f     // Catch:{ Exception -> 0x002c }
            java.util.List r14 = java.util.Arrays.asList(r14)     // Catch:{ Exception -> 0x002c }
            boolean r14 = r14.contains(r1)     // Catch:{ Exception -> 0x002c }
            if (r14 == 0) goto L_0x0055
            java.lang.String r14 = "m_download_start"
            boolean r14 = r14.equals(r1)     // Catch:{ Exception -> 0x00a4 }
            if (r14 != 0) goto L_0x007f
            java.lang.String r14 = "m_download_end"
            boolean r14 = r14.equals(r1)     // Catch:{ Exception -> 0x002c }
            if (r14 == 0) goto L_0x0082
        L_0x007f:
            r14 = r21
            goto L_0x009f
        L_0x0082:
            java.util.List r14 = r23.j()     // Catch:{ Exception -> 0x002c }
            if (r14 == 0) goto L_0x008d
            java.util.List r14 = r23.j()     // Catch:{ Exception -> 0x002c }
            goto L_0x0091
        L_0x008d:
            java.util.List r14 = r23.g()     // Catch:{ Exception -> 0x002c }
        L_0x0091:
            if (r14 == 0) goto L_0x009c
            int r15 = r14.size()     // Catch:{ Exception -> 0x002c }
            if (r15 <= 0) goto L_0x009c
            r13.addAll(r14)     // Catch:{ Exception -> 0x002c }
        L_0x009c:
            r14 = r21
            goto L_0x00ca
        L_0x009f:
            java.util.List r13 = r14.a((com.mbridge.msdk.foundation.same.report.metrics.c) r2, (java.lang.String) r1)     // Catch:{ Exception -> 0x002c }
            goto L_0x00ca
        L_0x00a4:
            r0 = move-exception
            r14 = r21
            goto L_0x002d
        L_0x00a8:
            com.mbridge.msdk.foundation.entity.CampaignEx r15 = r23.i()     // Catch:{ Exception -> 0x002c }
            if (r15 == 0) goto L_0x00b6
            com.mbridge.msdk.foundation.entity.CampaignEx r15 = r23.i()     // Catch:{ Exception -> 0x002c }
            r13.add(r15)     // Catch:{ Exception -> 0x002c }
            goto L_0x00ca
        L_0x00b6:
            java.util.List r15 = r23.j()     // Catch:{ Exception -> 0x002c }
            if (r15 == 0) goto L_0x00c1
            java.util.List r15 = r23.j()     // Catch:{ Exception -> 0x002c }
            goto L_0x00c5
        L_0x00c1:
            java.util.List r15 = r23.g()     // Catch:{ Exception -> 0x002c }
        L_0x00c5:
            if (r15 == 0) goto L_0x00ca
            r13.addAll(r15)     // Catch:{ Exception -> 0x002c }
        L_0x00ca:
            boolean r15 = r13.isEmpty()     // Catch:{ Exception -> 0x002c }
            if (r15 == 0) goto L_0x00d5
            java.util.Map r1 = r12.a()     // Catch:{ Exception -> 0x002c }
            return r1
        L_0x00d5:
            java.util.Map r15 = r23.r()     // Catch:{ Exception -> 0x002c }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.String r14 = r23.o()     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            r2.append(r1)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            boolean r14 = r15.containsKey(r2)     // Catch:{ Exception -> 0x002c }
            java.lang.String r1 = "1"
            if (r14 == 0) goto L_0x012f
            java.lang.Object r14 = r15.get(r2)     // Catch:{ Exception -> 0x002c }
            if (r14 == 0) goto L_0x012f
            java.lang.Object r14 = r15.get(r2)     // Catch:{ Exception -> 0x002c }
            java.util.Map r14 = (java.util.Map) r14     // Catch:{ Exception -> 0x002c }
            boolean r14 = r14.containsKey(r3)     // Catch:{ Exception -> 0x002c }
            if (r14 == 0) goto L_0x012f
            java.lang.Object r14 = r15.get(r2)     // Catch:{ Exception -> 0x0126 }
            java.util.Map r14 = (java.util.Map) r14     // Catch:{ Exception -> 0x0126 }
            java.lang.Object r14 = r14.get(r3)     // Catch:{ Exception -> 0x0126 }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ Exception -> 0x0126 }
            java.lang.Object r2 = r15.get(r2)     // Catch:{ Exception -> 0x0126 }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ Exception -> 0x0126 }
            r2.remove(r3)     // Catch:{ Exception -> 0x0126 }
            boolean r2 = r1.equals(r14)     // Catch:{ Exception -> 0x0126 }
            if (r2 == 0) goto L_0x012f
            java.util.Map r1 = r12.a()     // Catch:{ Exception -> 0x0126 }
            return r1
        L_0x0126:
            r0 = move-exception
            r2 = r0
            boolean r3 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x002c }
            if (r3 == 0) goto L_0x012f
            r2.printStackTrace()     // Catch:{ Exception -> 0x002c }
        L_0x012f:
            java.util.Iterator r2 = r13.iterator()     // Catch:{ Exception -> 0x002c }
        L_0x0133:
            boolean r3 = r2.hasNext()     // Catch:{ Exception -> 0x002c }
            if (r3 == 0) goto L_0x0809
            java.lang.Object r3 = r2.next()     // Catch:{ Exception -> 0x002c }
            com.mbridge.msdk.foundation.entity.CampaignEx r3 = (com.mbridge.msdk.foundation.entity.CampaignEx) r3     // Catch:{ Exception -> 0x002c }
            if (r3 != 0) goto L_0x0142
            goto L_0x0133
        L_0x0142:
            java.lang.String r13 = "i_s_c_t"
            int r14 = r3.getFilterCallBackState()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r13 = "r_index"
            int r14 = r3.getSecondRequestIndex()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r13 = "s_show_index"
            int r14 = r3.getSecondShowIndex()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r13 = "f_a_v_c_s"
            int r14 = r3.getFilterAdsVideoCallState()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r13 = "f_a_s_c_s"
            int r14 = r3.getFilterAdsShowCallState()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r14)     // Catch:{ Exception -> 0x002c }
            java.util.ArrayList r13 = r3.getRsIgnoreCheckRule()     // Catch:{ Exception -> 0x002c }
            r14 = 0
            if (r13 == 0) goto L_0x01c9
            java.lang.String r15 = "ignore_video"
            r17 = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            boolean r2 = r13.contains(r2)     // Catch:{ Exception -> 0x002c }
            r16 = 1
            r2 = r2 ^ 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r15, r2)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "ignore_template"
            java.lang.Integer r15 = java.lang.Integer.valueOf(r16)     // Catch:{ Exception -> 0x002c }
            boolean r15 = r13.contains(r15)     // Catch:{ Exception -> 0x002c }
            r15 = r15 ^ 1
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r15)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "ignore_ec"
            r15 = 2
            java.lang.Integer r14 = java.lang.Integer.valueOf(r15)     // Catch:{ Exception -> 0x002c }
            boolean r13 = r13.contains(r14)     // Catch:{ Exception -> 0x002c }
            r13 = r13 ^ 1
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
            goto L_0x01e7
        L_0x01c9:
            r17 = r2
            java.lang.String r2 = "ignore_video"
            r13 = 1
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "ignore_template"
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "ignore_ec"
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r14)     // Catch:{ Exception -> 0x002c }
        L_0x01e7:
            java.lang.String r2 = r3.getNLRid()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x0217
            java.lang.String r2 = "n_lrid"
            java.lang.String r13 = r3.getNLRid()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r3.getNRid()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x020d
            java.lang.String r2 = "n_rid"
            java.lang.String r13 = r3.getNRid()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
        L_0x020d:
            java.lang.String r2 = "lrid"
            java.lang.String r13 = r3.getLocalRequestId()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
            goto L_0x0220
        L_0x0217:
            java.lang.String r2 = "lrid"
            java.lang.String r13 = r3.getLocalRequestId()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
        L_0x0220:
            java.lang.String r2 = "rid"
            java.lang.String r13 = r3.getRequestId()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
            int r2 = r3.getMof_tplid()     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x023c
            java.lang.String r2 = "stid"
            int r13 = r3.getMof_tplid()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
        L_0x023c:
            com.mbridge.msdk.foundation.entity.CampaignEx$c r2 = r3.getRewardTemplateMode()     // Catch:{ Exception -> 0x002c }
            java.lang.String r13 = ","
            if (r2 == 0) goto L_0x0279
            int r14 = r2.f()     // Catch:{ Exception -> 0x002c }
            if (r14 == 0) goto L_0x0279
            boolean r14 = r12.a((java.lang.String) r11)     // Catch:{ Exception -> 0x002c }
            if (r14 == 0) goto L_0x026e
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r14.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r15 = r12.b(r11)     // Catch:{ Exception -> 0x002c }
            r14.append(r15)     // Catch:{ Exception -> 0x002c }
            r14.append(r13)     // Catch:{ Exception -> 0x002c }
            int r2 = r2.f()     // Catch:{ Exception -> 0x002c }
            r14.append(r2)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r14.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r11, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x0279
        L_0x026e:
            int r2 = r2.f()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r11, r2)     // Catch:{ Exception -> 0x002c }
        L_0x0279:
            long r14 = r3.getCreativeId()     // Catch:{ Exception -> 0x002c }
            r18 = 0
            int r2 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x02b2
            boolean r2 = r12.a((java.lang.String) r10)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x02a7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r14 = r12.b(r10)     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            r2.append(r13)     // Catch:{ Exception -> 0x002c }
            long r14 = r3.getCreativeId()     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r10, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x02b2
        L_0x02a7:
            long r14 = r3.getCreativeId()     // Catch:{ Exception -> 0x002c }
            java.lang.Long r2 = java.lang.Long.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r10, r2)     // Catch:{ Exception -> 0x002c }
        L_0x02b2:
            long r14 = r3.getVidCrtvId()     // Catch:{ Exception -> 0x002c }
            int r2 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x02e9
            boolean r2 = r12.a((java.lang.String) r9)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x02de
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r14 = r12.b(r9)     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            r2.append(r13)     // Catch:{ Exception -> 0x002c }
            long r14 = r3.getVidCrtvId()     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r9, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x02e9
        L_0x02de:
            long r14 = r3.getVidCrtvId()     // Catch:{ Exception -> 0x002c }
            java.lang.Long r2 = java.lang.Long.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r9, r2)     // Catch:{ Exception -> 0x002c }
        L_0x02e9:
            long r14 = r3.getEcCrtvId()     // Catch:{ Exception -> 0x002c }
            int r2 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x0320
            boolean r2 = r12.a((java.lang.String) r8)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0315
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r14 = r12.b(r8)     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            r2.append(r13)     // Catch:{ Exception -> 0x002c }
            long r14 = r3.getEcCrtvId()     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r8, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x0320
        L_0x0315:
            long r14 = r3.getEcCrtvId()     // Catch:{ Exception -> 0x002c }
            java.lang.Long r2 = java.lang.Long.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r8, r2)     // Catch:{ Exception -> 0x002c }
        L_0x0320:
            long r14 = r3.getEcTemplateId()     // Catch:{ Exception -> 0x002c }
            int r2 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x0357
            boolean r2 = r12.a((java.lang.String) r7)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x034c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r14 = r12.b(r7)     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            r2.append(r13)     // Catch:{ Exception -> 0x002c }
            long r14 = r3.getEcTemplateId()     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r7, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x0357
        L_0x034c:
            long r14 = r3.getEcTemplateId()     // Catch:{ Exception -> 0x002c }
            java.lang.Long r2 = java.lang.Long.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r7, r2)     // Catch:{ Exception -> 0x002c }
        L_0x0357:
            java.lang.String r2 = "bid_tk"
            java.lang.String r14 = r3.getBidToken()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r3.getMof_template_url()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            java.lang.String r14 = "2"
            if (r2 != 0) goto L_0x0381
            java.lang.String r2 = r3.getMof_template_url()     // Catch:{ Exception -> 0x002c }
            boolean r2 = com.mbridge.msdk.foundation.tools.t0.i((java.lang.String) r2)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x037c
            java.lang.String r2 = "sdyv"
            r12.a(r2, r1)     // Catch:{ Exception -> 0x002c }
            goto L_0x0381
        L_0x037c:
            java.lang.String r2 = "sdyv"
            r12.a(r2, r14)     // Catch:{ Exception -> 0x002c }
        L_0x0381:
            com.mbridge.msdk.foundation.entity.CampaignEx$c r2 = r3.getRewardTemplateMode()     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x03f1
            com.mbridge.msdk.foundation.entity.CampaignEx$c r2 = r3.getRewardTemplateMode()     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.e()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x03f1
            com.mbridge.msdk.foundation.entity.CampaignEx$c r2 = r3.getRewardTemplateMode()     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.e()     // Catch:{ Exception -> 0x002c }
            boolean r2 = com.mbridge.msdk.foundation.tools.t0.i((java.lang.String) r2)     // Catch:{ Exception -> 0x002c }
            java.lang.String r15 = "vdyv"
            if (r2 == 0) goto L_0x03cc
            boolean r2 = r12.a((java.lang.String) r15)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x03c6
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            r18 = r7
            java.lang.Object r7 = r12.b(r15)     // Catch:{ Exception -> 0x002c }
            r2.append(r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = ",1"
            r2.append(r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r15, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x03f3
        L_0x03c6:
            r18 = r7
            r12.a(r15, r1)     // Catch:{ Exception -> 0x002c }
            goto L_0x03f3
        L_0x03cc:
            r18 = r7
            boolean r2 = r12.a((java.lang.String) r15)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x03ed
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r7 = r12.b(r15)     // Catch:{ Exception -> 0x002c }
            r2.append(r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = ",2"
            r2.append(r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r15, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x03f3
        L_0x03ed:
            r12.a(r15, r14)     // Catch:{ Exception -> 0x002c }
            goto L_0x03f3
        L_0x03f1:
            r18 = r7
        L_0x03f3:
            java.lang.String r2 = r3.getendcard_url()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x044e
            java.lang.String r2 = r3.getendcard_url()     // Catch:{ Exception -> 0x002c }
            boolean r2 = com.mbridge.msdk.foundation.tools.t0.i((java.lang.String) r2)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = "edyv"
            if (r2 == 0) goto L_0x042c
            boolean r2 = r12.a((java.lang.String) r7)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0428
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r15 = r12.b(r7)     // Catch:{ Exception -> 0x002c }
            r2.append(r15)     // Catch:{ Exception -> 0x002c }
            java.lang.String r15 = ",1"
            r2.append(r15)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r7, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x044e
        L_0x0428:
            r12.a(r7, r1)     // Catch:{ Exception -> 0x002c }
            goto L_0x044e
        L_0x042c:
            boolean r2 = r12.a((java.lang.String) r7)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x044b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r15 = r12.b(r7)     // Catch:{ Exception -> 0x002c }
            r2.append(r15)     // Catch:{ Exception -> 0x002c }
            java.lang.String r15 = ",2"
            r2.append(r15)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r7, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x044e
        L_0x044b:
            r12.a(r7, r14)     // Catch:{ Exception -> 0x002c }
        L_0x044e:
            java.lang.String r2 = r3.getExt_data()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x0490
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = r3.getExt_data()     // Catch:{ Exception -> 0x002c }
            r2.<init>(r7)     // Catch:{ Exception -> 0x002c }
            boolean r7 = r12.a((java.lang.String) r6)     // Catch:{ Exception -> 0x002c }
            if (r7 == 0) goto L_0x0487
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r7.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r15 = r12.b(r6)     // Catch:{ Exception -> 0x002c }
            r7.append(r15)     // Catch:{ Exception -> 0x002c }
            r7.append(r13)     // Catch:{ Exception -> 0x002c }
            java.lang.String r15 = "par_dspid"
            java.lang.String r2 = r2.optString(r15)     // Catch:{ Exception -> 0x002c }
            r7.append(r2)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r7.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r6, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x0490
        L_0x0487:
            java.lang.String r7 = "par_dspid"
            java.lang.String r2 = r2.optString(r7)     // Catch:{ Exception -> 0x002c }
            r12.a(r6, r2)     // Catch:{ Exception -> 0x002c }
        L_0x0490:
            int r2 = r3.getPlayable_ads_without_video()     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = "only_ec"
            r15 = 2
            if (r2 != r15) goto L_0x04bc
            boolean r2 = r12.a((java.lang.String) r7)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x04b8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r14 = r12.b(r7)     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r14 = ",2"
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r7, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x04de
        L_0x04b8:
            r12.a(r7, r14)     // Catch:{ Exception -> 0x002c }
            goto L_0x04de
        L_0x04bc:
            boolean r2 = r12.a((java.lang.String) r7)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x04db
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r14 = r12.b(r7)     // Catch:{ Exception -> 0x002c }
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r14 = ",1"
            r2.append(r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r7, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x04de
        L_0x04db:
            r12.a(r7, r1)     // Catch:{ Exception -> 0x002c }
        L_0x04de:
            java.lang.String r2 = "hb"
            boolean r7 = r3.isBidCampaign()     // Catch:{ Exception -> 0x002c }
            if (r7 == 0) goto L_0x04e8
            r7 = r1
            goto L_0x04ea
        L_0x04e8:
            java.lang.String r7 = "0"
        L_0x04ea:
            r12.a(r2, r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "adspace_t"
            int r7 = r3.getAdSpaceT()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r7)     // Catch:{ Exception -> 0x002c }
            boolean r2 = r12.a((java.lang.String) r5)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x051e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r7 = r12.b(r5)     // Catch:{ Exception -> 0x002c }
            r2.append(r7)     // Catch:{ Exception -> 0x002c }
            r2.append(r13)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = r3.getId()     // Catch:{ Exception -> 0x002c }
            r2.append(r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r5, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x0525
        L_0x051e:
            java.lang.String r2 = r3.getId()     // Catch:{ Exception -> 0x002c }
            r12.a(r5, r2)     // Catch:{ Exception -> 0x002c }
        L_0x0525:
            boolean r2 = r12.a((java.lang.String) r4)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0549
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002c }
            r2.<init>()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r7 = r12.b(r4)     // Catch:{ Exception -> 0x002c }
            r2.append(r7)     // Catch:{ Exception -> 0x002c }
            r2.append(r13)     // Catch:{ Exception -> 0x002c }
            java.lang.String r7 = r3.getRequestIdNotice()     // Catch:{ Exception -> 0x002c }
            r2.append(r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x002c }
            r12.a(r4, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x0550
        L_0x0549:
            java.lang.String r2 = r3.getRequestIdNotice()     // Catch:{ Exception -> 0x002c }
            r12.a(r4, r2)     // Catch:{ Exception -> 0x002c }
        L_0x0550:
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.mbridge.msdk.foundation.controller.a.r     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0569
            java.lang.String r7 = r3.getCampaignUnitId()     // Catch:{ Exception -> 0x002c }
            java.lang.Object r2 = r2.get(r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x002c }
            boolean r7 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r7 != 0) goto L_0x0569
            java.lang.String r7 = "u_stid"
            r12.a(r7, r2)     // Catch:{ Exception -> 0x002c }
        L_0x0569:
            java.lang.String r2 = r3.getCampaignUnitId()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x057c
            java.lang.String r2 = "unit_id"
            java.lang.String r7 = r3.getCampaignUnitId()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r7)     // Catch:{ Exception -> 0x002c }
        L_0x057c:
            int r2 = r3.getAdType()     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x058f
            java.lang.String r2 = "adtp"
            int r7 = r3.getAdType()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r7)     // Catch:{ Exception -> 0x002c }
        L_0x058f:
            java.lang.String r2 = "hb"
            boolean r7 = r3.isBidCampaign()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "exp_ids"
            java.lang.String r7 = r3.getExpIds()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r7)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "2000047"
            r7 = r1
            r1 = r22
            boolean r2 = r2.contains(r1)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x05d7
            int r2 = r3.getTyped()     // Catch:{ Exception -> 0x002c }
            r13 = -1
            if (r2 == r13) goto L_0x05c4
            java.lang.String r2 = "type_d"
            int r13 = r3.getTyped()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
        L_0x05c4:
            java.lang.String r2 = r3.getReasond()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x05d7
            java.lang.String r2 = "reason_d"
            java.lang.String r13 = r3.getReasond()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
        L_0x05d7:
            java.lang.String r2 = "2000048"
            boolean r2 = r2.contains(r1)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0613
            int r2 = r3.getTyped()     // Catch:{ Exception -> 0x002c }
            r13 = -1
            if (r2 == r13) goto L_0x05f3
            java.lang.String r2 = "type"
            int r13 = r3.getTyped()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
        L_0x05f3:
            java.lang.String r2 = r3.getReasond()     // Catch:{ Exception -> 0x002c }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 != 0) goto L_0x0606
            java.lang.String r2 = "reason"
            java.lang.String r13 = r3.getReasond()     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
        L_0x0606:
            java.lang.String r2 = "rtins_type"
            int r13 = r3.getRtinsType()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r13)     // Catch:{ Exception -> 0x002c }
        L_0x0613:
            int r2 = r3.getAdType()     // Catch:{ Exception -> 0x002c }
            r13 = 94
            if (r2 == r13) goto L_0x062b
            int r2 = r3.getAdType()     // Catch:{ Exception -> 0x002c }
            r13 = 287(0x11f, float:4.02E-43)
            if (r2 != r13) goto L_0x0624
            goto L_0x062b
        L_0x0624:
            r1 = r7
            r2 = r17
            r7 = r18
            goto L_0x0133
        L_0x062b:
            java.lang.String[] r2 = com.mbridge.msdk.foundation.same.report.metrics.b.j     // Catch:{ Exception -> 0x002c }
            java.util.List r2 = java.util.Arrays.asList(r2)     // Catch:{ Exception -> 0x002c }
            boolean r2 = r2.contains(r1)     // Catch:{ Exception -> 0x002c }
            java.lang.String r13 = "temp_display_type"
            if (r2 == 0) goto L_0x068b
            java.lang.String r2 = "show_index"
            int r14 = r3.getShowIndex()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "trigger_show_type"
            int r14 = r3.getShowType()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r14)     // Catch:{ Exception -> 0x002c }
            java.lang.String[] r2 = com.mbridge.msdk.foundation.same.report.metrics.b.l     // Catch:{ Exception -> 0x002c }
            java.util.List r2 = java.util.Arrays.asList(r2)     // Catch:{ Exception -> 0x002c }
            boolean r2 = r2.contains(r1)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0671
            boolean r2 = r3.isTemplateRenderSucc()     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0668
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.e     // Catch:{ Exception -> 0x002c }
            goto L_0x066a
        L_0x0668:
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.f     // Catch:{ Exception -> 0x002c }
        L_0x066a:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r2)     // Catch:{ Exception -> 0x002c }
        L_0x0671:
            java.lang.String r2 = "2000147"
            boolean r2 = r1.equals(r2)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x068b
            boolean r2 = r3.isECTemplateRenderSucc()     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0682
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.e     // Catch:{ Exception -> 0x002c }
            goto L_0x0684
        L_0x0682:
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.f     // Catch:{ Exception -> 0x002c }
        L_0x0684:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r2)     // Catch:{ Exception -> 0x002c }
        L_0x068b:
            java.lang.String r2 = "2000130"
            boolean r2 = android.text.TextUtils.equals(r1, r2)     // Catch:{ Exception -> 0x002c }
            java.lang.String r14 = "alecfc=1"
            if (r2 == 0) goto L_0x072b
            java.lang.String r2 = ""
            com.mbridge.msdk.foundation.entity.CampaignEx$c r15 = r3.getRewardTemplateMode()     // Catch:{ Exception -> 0x002c }
            if (r15 == 0) goto L_0x06a5
            com.mbridge.msdk.foundation.entity.CampaignEx$c r2 = r3.getRewardTemplateMode()     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.e()     // Catch:{ Exception -> 0x002c }
        L_0x06a5:
            java.lang.String r15 = r3.getendcard_url()     // Catch:{ Exception -> 0x002c }
            r19 = r4
            java.lang.String r4 = "ec_full_screen_click"
            boolean r20 = android.text.TextUtils.isEmpty(r15)     // Catch:{ Exception -> 0x002c }
            if (r20 != 0) goto L_0x06bc
            boolean r15 = r15.contains(r14)     // Catch:{ Exception -> 0x002c }
            if (r15 == 0) goto L_0x06bc
            int r15 = com.mbridge.msdk.foundation.same.report.metrics.a.g     // Catch:{ Exception -> 0x002c }
            goto L_0x06be
        L_0x06bc:
            int r15 = com.mbridge.msdk.foundation.same.report.metrics.a.h     // Catch:{ Exception -> 0x002c }
        L_0x06be:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ Exception -> 0x002c }
            r12.a(r4, r15)     // Catch:{ Exception -> 0x002c }
            java.lang.String r4 = "temp_full_screen_click"
            boolean r15 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r15 != 0) goto L_0x06d6
            boolean r2 = r2.contains(r14)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x06d6
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.g     // Catch:{ Exception -> 0x002c }
            goto L_0x06d8
        L_0x06d6:
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.h     // Catch:{ Exception -> 0x002c }
        L_0x06d8:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r4, r2)     // Catch:{ Exception -> 0x002c }
            int r2 = r3.getPlayable_ads_without_video()     // Catch:{ Exception -> 0x002c }
            r4 = 2
            if (r2 != r4) goto L_0x06e8
            r2 = 1
            goto L_0x06e9
        L_0x06e8:
            r2 = 0
        L_0x06e9:
            com.mbridge.msdk.videocommon.setting.b r4 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ Exception -> 0x002c }
            com.mbridge.msdk.foundation.controller.c r15 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002c }
            java.lang.String r15 = r15.b()     // Catch:{ Exception -> 0x002c }
            r20 = r5
            java.lang.String r5 = r23.w()     // Catch:{ Exception -> 0x002c }
            com.mbridge.msdk.videocommon.setting.c r4 = r4.c(r15, r5)     // Catch:{ Exception -> 0x002c }
            java.lang.String r5 = "video_skip_result"
            if (r4 != 0) goto L_0x0705
            r4 = 2
            goto L_0x0709
        L_0x0705:
            int r4 = r4.E()     // Catch:{ Exception -> 0x002c }
        L_0x0709:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x002c }
            r12.a(r5, r4)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x071d
            java.lang.String r2 = "video_end_type"
            r4 = 2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r5)     // Catch:{ Exception -> 0x002c }
            goto L_0x072f
        L_0x071d:
            java.lang.String r2 = "video_end_type"
            int r4 = r3.getVideo_end_type()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r4)     // Catch:{ Exception -> 0x002c }
            goto L_0x072f
        L_0x072b:
            r19 = r4
            r20 = r5
        L_0x072f:
            java.lang.String[] r2 = com.mbridge.msdk.foundation.same.report.metrics.b.k     // Catch:{ Exception -> 0x002c }
            java.util.List r2 = java.util.Arrays.asList(r2)     // Catch:{ Exception -> 0x002c }
            boolean r2 = r2.contains(r1)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x07f7
            int r2 = r3.getClickTempSource()     // Catch:{ Exception -> 0x002c }
            java.lang.String r4 = "full_screen_click"
            r5 = 1
            if (r2 == r5) goto L_0x079d
            r5 = 2
            if (r2 == r5) goto L_0x0749
            goto L_0x07d0
        L_0x0749:
            java.lang.String r2 = r3.getendcard_url()     // Catch:{ Exception -> 0x002c }
            int r5 = r3.getMof_tplid()     // Catch:{ Exception -> 0x002c }
            r15 = 501(0x1f5, float:7.02E-43)
            if (r5 != r15) goto L_0x0769
            java.lang.String r5 = r3.getMof_template_url()     // Catch:{ Exception -> 0x002c }
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x002c }
            if (r5 != 0) goto L_0x0769
            java.lang.String r2 = r3.getMof_template_url()     // Catch:{ Exception -> 0x002c }
            boolean r2 = r2.contains(r14)     // Catch:{ Exception -> 0x002c }
        L_0x0767:
            r14 = r2
            goto L_0x0775
        L_0x0769:
            boolean r5 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x002c }
            if (r5 != 0) goto L_0x0774
            boolean r2 = r2.contains(r14)     // Catch:{ Exception -> 0x002c }
            goto L_0x0767
        L_0x0774:
            r14 = 0
        L_0x0775:
            if (r14 == 0) goto L_0x0781
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.g     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r4, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x078a
        L_0x0781:
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.h     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r4, r2)     // Catch:{ Exception -> 0x002c }
        L_0x078a:
            boolean r2 = r3.isECTemplateRenderSucc()     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x0793
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.e     // Catch:{ Exception -> 0x002c }
            goto L_0x0795
        L_0x0793:
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.f     // Catch:{ Exception -> 0x002c }
        L_0x0795:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x07d0
        L_0x079d:
            com.mbridge.msdk.foundation.entity.CampaignEx$c r2 = r3.getRewardTemplateMode()     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = r2.e()     // Catch:{ Exception -> 0x002c }
            boolean r2 = r2.contains(r14)     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x07b5
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.g     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r4, r2)     // Catch:{ Exception -> 0x002c }
            goto L_0x07be
        L_0x07b5:
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.h     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r4, r2)     // Catch:{ Exception -> 0x002c }
        L_0x07be:
            boolean r2 = r3.isTemplateRenderSucc()     // Catch:{ Exception -> 0x002c }
            if (r2 == 0) goto L_0x07c7
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.e     // Catch:{ Exception -> 0x002c }
            goto L_0x07c9
        L_0x07c7:
            int r2 = com.mbridge.msdk.foundation.same.report.metrics.a.f     // Catch:{ Exception -> 0x002c }
        L_0x07c9:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x002c }
            r12.a(r13, r2)     // Catch:{ Exception -> 0x002c }
        L_0x07d0:
            java.lang.String r2 = "click_temp_source"
            int r4 = r3.getClickTempSource()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r4)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "trigger_click_type"
            int r4 = r3.getClickType()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r4)     // Catch:{ Exception -> 0x002c }
            java.lang.String r2 = "trigger_click_source"
            int r3 = r3.getTriggerClickSource()     // Catch:{ Exception -> 0x002c }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x002c }
            r12.a(r2, r3)     // Catch:{ Exception -> 0x002c }
        L_0x07f7:
            r1 = r7
            r2 = r17
            r7 = r18
            r4 = r19
            r5 = r20
            goto L_0x0133
        L_0x0802:
            boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r2 == 0) goto L_0x0809
            r1.printStackTrace()
        L_0x0809:
            java.util.Map r1 = r12.a()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.metrics.f.b(java.lang.String, com.mbridge.msdk.foundation.same.report.metrics.c):java.util.Map");
    }

    private e a(String str, Map<String, String> map) {
        if (map == null || TextUtils.isEmpty(str)) {
            return null;
        }
        e eVar = new e(str);
        try {
            JSONObject jSONObject = new JSONObject(map);
            Boolean a = b.b().a();
            if (a != null) {
                jSONObject.put("r_v_r", a.booleanValue() ? 1 : 0);
            }
            eVar.a(jSONObject);
            eVar.b(0);
            eVar.a(0);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:(2:41|42)|43|44) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00cd */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Map<java.lang.String, java.lang.String> a(java.lang.String r7, java.lang.String r8, com.mbridge.msdk.tracker.m r9) {
        /*
            r6 = this;
            java.lang.String r0 = "r_stid"
            com.mbridge.msdk.foundation.same.report.metrics.e r1 = new com.mbridge.msdk.foundation.same.report.metrics.e
            r1.<init>()
            com.mbridge.msdk.setting.h r2 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.foundation.controller.c r3 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0022 }
            java.lang.String r3 = r3.b()     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.setting.g r2 = r2.d(r3)     // Catch:{ Exception -> 0x0022 }
            if (r2 != 0) goto L_0x0025
            com.mbridge.msdk.setting.h r2 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.setting.g r2 = r2.a()     // Catch:{ Exception -> 0x0022 }
            goto L_0x0025
        L_0x0022:
            r7 = move-exception
            goto L_0x00d1
        L_0x0025:
            java.lang.String r3 = r2.k0()     // Catch:{ Exception -> 0x0022 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0022 }
            if (r3 != 0) goto L_0x0038
            java.lang.String r3 = "as_rid"
            java.lang.String r4 = r2.k0()     // Catch:{ Exception -> 0x0022 }
            r1.a(r3, r4)     // Catch:{ Exception -> 0x0022 }
        L_0x0038:
            java.lang.String r3 = r2.J()     // Catch:{ Exception -> 0x0022 }
            org.json.JSONArray r2 = r2.I()     // Catch:{ Exception -> 0x0022 }
            if (r2 == 0) goto L_0x0059
            r4 = 0
        L_0x0043:
            int r5 = r2.length()     // Catch:{ Exception -> 0x0022 }
            if (r4 >= r5) goto L_0x0059
            java.lang.String r5 = r2.getString(r4)     // Catch:{ Exception -> 0x0022 }
            boolean r5 = r7.equals(r5)     // Catch:{ Exception -> 0x0022 }
            if (r5 == 0) goto L_0x0056
            java.lang.String r3 = "1.0"
            goto L_0x0059
        L_0x0056:
            int r4 = r4 + 1
            goto L_0x0043
        L_0x0059:
            boolean r7 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r2 = "log_rate"
            if (r7 != 0) goto L_0x0065
            r1.a(r2, r3)     // Catch:{ Exception -> 0x0022 }
            goto L_0x006d
        L_0x0065:
            r7 = -1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x0022 }
            r1.a(r2, r7)     // Catch:{ Exception -> 0x0022 }
        L_0x006d:
            boolean r7 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x0022 }
            if (r7 != 0) goto L_0x00d8
            com.mbridge.msdk.setting.h r7 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0022 }
            java.lang.String r2 = r2.b()     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.setting.l r7 = r7.d(r2, r8)     // Catch:{ Exception -> 0x0022 }
            if (r7 == 0) goto L_0x0098
            java.lang.String r2 = r7.I()     // Catch:{ Exception -> 0x0022 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0022 }
            if (r2 != 0) goto L_0x0098
            java.lang.String r2 = "us_rid"
            java.lang.String r3 = r7.I()     // Catch:{ Exception -> 0x0022 }
            r1.a(r2, r3)     // Catch:{ Exception -> 0x0022 }
        L_0x0098:
            if (r7 == 0) goto L_0x00ad
            java.lang.String r2 = r7.a()     // Catch:{ Exception -> 0x0022 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0022 }
            if (r2 != 0) goto L_0x00ad
            java.lang.String r2 = "u_stid"
            java.lang.String r7 = r7.a()     // Catch:{ Exception -> 0x0022 }
            r1.a(r2, r7)     // Catch:{ Exception -> 0x0022 }
        L_0x00ad:
            com.mbridge.msdk.foundation.same.report.metrics.d r7 = com.mbridge.msdk.foundation.same.report.metrics.d.b()     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.foundation.same.report.metrics.e r7 = r7.b((java.lang.String) r8)     // Catch:{ Exception -> 0x0022 }
            if (r7 == 0) goto L_0x00d8
            if (r9 == 0) goto L_0x00cd
            org.json.JSONObject r8 = r9.c()     // Catch:{ Exception -> 0x0022 }
            if (r8 == 0) goto L_0x00cd
            org.json.JSONObject r8 = r9.c()     // Catch:{ JSONException -> 0x00cd }
            java.lang.Object r9 = r7.b(r0)     // Catch:{ JSONException -> 0x00cd }
            r8.put(r0, r9)     // Catch:{ JSONException -> 0x00cd }
            r7.c(r0)     // Catch:{ JSONException -> 0x00cd }
        L_0x00cd:
            r1.a((com.mbridge.msdk.foundation.same.report.metrics.e) r7)     // Catch:{ Exception -> 0x0022 }
            goto L_0x00d8
        L_0x00d1:
            boolean r8 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r8 == 0) goto L_0x00d8
            r7.printStackTrace()
        L_0x00d8:
            java.util.Map r7 = r1.a()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.metrics.f.a(java.lang.String, java.lang.String, com.mbridge.msdk.tracker.m):java.util.Map");
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0057 A[Catch:{ Exception -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0072 A[Catch:{ Exception -> 0x003d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> a(com.mbridge.msdk.foundation.same.report.metrics.c r4, java.lang.String r5) {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r4 == 0) goto L_0x00a2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003d }
            r1.<init>()     // Catch:{ Exception -> 0x003d }
            java.lang.String r2 = r4.o()     // Catch:{ Exception -> 0x003d }
            r1.append(r2)     // Catch:{ Exception -> 0x003d }
            r1.append(r5)     // Catch:{ Exception -> 0x003d }
            java.lang.String r5 = r1.toString()     // Catch:{ Exception -> 0x003d }
            java.util.Map r1 = r4.r()     // Catch:{ Exception -> 0x003d }
            if (r1 == 0) goto L_0x0053
            boolean r2 = r1.containsKey(r5)     // Catch:{ Exception -> 0x003d }
            if (r2 == 0) goto L_0x0053
            java.lang.Object r5 = r1.get(r5)     // Catch:{ NumberFormatException -> 0x003f }
            java.util.Map r5 = (java.util.Map) r5     // Catch:{ NumberFormatException -> 0x003f }
            java.lang.String r1 = "resource_type"
            java.lang.Object r5 = r5.get(r1)     // Catch:{ NumberFormatException -> 0x003f }
            boolean r1 = r5 instanceof java.lang.String     // Catch:{ NumberFormatException -> 0x003f }
            if (r1 == 0) goto L_0x0041
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ NumberFormatException -> 0x003f }
            int r5 = java.lang.Integer.parseInt(r5)     // Catch:{ NumberFormatException -> 0x003f }
            goto L_0x0054
        L_0x003d:
            r4 = move-exception
            goto L_0x009b
        L_0x003f:
            r5 = move-exception
            goto L_0x004c
        L_0x0041:
            boolean r1 = r5 instanceof java.lang.Integer     // Catch:{ NumberFormatException -> 0x003f }
            if (r1 == 0) goto L_0x0053
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ NumberFormatException -> 0x003f }
            int r5 = r5.intValue()     // Catch:{ NumberFormatException -> 0x003f }
            goto L_0x0054
        L_0x004c:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x003d }
            if (r1 == 0) goto L_0x0053
            r5.printStackTrace()     // Catch:{ Exception -> 0x003d }
        L_0x0053:
            r5 = -1
        L_0x0054:
            r1 = 1
            if (r5 != r1) goto L_0x0072
            java.util.List r5 = r4.j()     // Catch:{ Exception -> 0x003d }
            if (r5 == 0) goto L_0x0062
            java.util.List r4 = r4.j()     // Catch:{ Exception -> 0x003d }
            goto L_0x0066
        L_0x0062:
            java.util.List r4 = r4.g()     // Catch:{ Exception -> 0x003d }
        L_0x0066:
            if (r4 == 0) goto L_0x00a2
            int r5 = r4.size()     // Catch:{ Exception -> 0x003d }
            if (r5 <= 0) goto L_0x00a2
            r0.addAll(r4)     // Catch:{ Exception -> 0x003d }
            goto L_0x00a2
        L_0x0072:
            com.mbridge.msdk.foundation.entity.CampaignEx r5 = r4.i()     // Catch:{ Exception -> 0x003d }
            if (r5 == 0) goto L_0x0080
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.i()     // Catch:{ Exception -> 0x003d }
            r0.add(r4)     // Catch:{ Exception -> 0x003d }
            goto L_0x00a2
        L_0x0080:
            java.util.List r5 = r4.j()     // Catch:{ Exception -> 0x003d }
            if (r5 == 0) goto L_0x008b
            java.util.List r4 = r4.j()     // Catch:{ Exception -> 0x003d }
            goto L_0x008f
        L_0x008b:
            java.util.List r4 = r4.g()     // Catch:{ Exception -> 0x003d }
        L_0x008f:
            if (r4 == 0) goto L_0x00a2
            int r5 = r4.size()     // Catch:{ Exception -> 0x003d }
            if (r5 <= 0) goto L_0x00a2
            r0.addAll(r4)     // Catch:{ Exception -> 0x003d }
            goto L_0x00a2
        L_0x009b:
            boolean r5 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r5 == 0) goto L_0x00a2
            r4.printStackTrace()
        L_0x00a2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.metrics.f.a(com.mbridge.msdk.foundation.same.report.metrics.c, java.lang.String):java.util.List");
    }

    public Map<String, String> a(String str, c cVar) {
        HashMap hashMap = new HashMap();
        try {
            if (Arrays.asList(b.e).contains(str)) {
                String str2 = "";
                if (cVar != null) {
                    str2 = cVar.c();
                }
                hashMap.put("auto_load", str2);
            }
            if (cVar != null) {
                Map<String, Map<String, String>> r = cVar.r();
                String str3 = cVar.o() + str;
                if (r.containsKey(str3) && r.get(str3) != null) {
                    hashMap.putAll(r.get(str3));
                }
                try {
                    Map<String, Map<String, String>> q = cVar.q();
                    String str4 = cVar.o() + "_" + cVar.l() + "_" + str;
                    if (q.containsKey(str4) && q.get(str4) != null) {
                        hashMap.putAll(q.get(str4));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return hashMap;
    }
}
