package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.videocommon.setting.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class k {
    private com.mbridge.msdk.videocommon.listener.a a;

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> f6245b;
    private final Context c = c.m().d();
    private final String d;
    private com.mbridge.msdk.videocommon.setting.c e;
    private final int f;
    private final CopyOnWriteArrayList<CampaignEx> g;
    private final ConcurrentHashMap<String, a> h = new ConcurrentHashMap<>();

    public static final class a implements com.mbridge.msdk.videocommon.listener.a {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> f6246b;
        private final com.mbridge.msdk.videocommon.listener.a c;

        public a(String str, ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap, com.mbridge.msdk.videocommon.listener.a aVar) {
            this.a = str;
            this.f6246b = concurrentHashMap;
            this.c = aVar;
        }

        private void b(String str) {
            com.mbridge.msdk.videocommon.listener.a aVar = this.c;
            if (aVar != null) {
                try {
                    aVar.a(str);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardVideoRefactorManager", this.a + " videoDownloadListener onDownLoadDone error: " + e.getMessage());
                    }
                }
            }
            ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap = this.f6246b;
            if (concurrentHashMap != null) {
                for (com.mbridge.msdk.videocommon.listener.a a2 : concurrentHashMap.values()) {
                    try {
                        a2.a(str);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoRefactorManager", this.a + " videoDownloadListener onDownLoadDone error: " + e2.getMessage());
                        }
                    }
                }
            }
        }

        public void a(String str) {
            b(str);
        }

        public void a(String str, String str2) {
            b(str, str2);
        }

        private void b(String str, String str2) {
            com.mbridge.msdk.videocommon.listener.a aVar = this.c;
            if (aVar != null) {
                try {
                    aVar.a(str, str2);
                } catch (Exception e) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardVideoRefactorManager", this.a + " videoDownloadListener onDownLoadFailed error: " + e.getMessage());
                    }
                }
            }
            ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> concurrentHashMap = this.f6246b;
            if (concurrentHashMap != null) {
                for (com.mbridge.msdk.videocommon.listener.a a2 : concurrentHashMap.values()) {
                    try {
                        a2.a(str, str2);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            o0.b("RewardVideoRefactorManager", this.a + " videoDownloadListener onDownLoadFailed error: " + e2.getMessage());
                        }
                    }
                }
            }
        }
    }

    public k(List<CampaignEx> list, String str, int i) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.g = copyOnWriteArrayList;
        this.d = str;
        this.f = i;
        if (list != null) {
            copyOnWriteArrayList.addAll(list);
        }
    }

    private String b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        return campaignEx.getendcard_url();
    }

    private int c() {
        com.mbridge.msdk.videocommon.setting.c b2 = b(h());
        if (b2 == null) {
            return 0;
        }
        try {
            return b2.g();
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return 0;
            }
            o0.a("RewardVideoRefactorManager", h() + " getCDRate error " + e2.getMessage());
            return 0;
        }
    }

    private int d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 1;
        }
        try {
            return campaignEx.getVideoCtnType();
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return 1;
            }
            o0.a("RewardVideoRefactorManager", h() + " getVideoCtnType error " + e2.getMessage());
            return 1;
        }
    }

    private String e(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        try {
            CampaignEx.c rewardTemplateMode = campaignEx.getRewardTemplateMode();
            if (rewardTemplateMode != null) {
                return rewardTemplateMode.e();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardVideoRefactorManager", h() + " getVideoTemplateUrl error", e2);
            }
        }
        return "";
    }

    private void f(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                String str = campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
                if (!this.h.containsKey(str)) {
                    a(campaignEx, str, (a) null);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoRefactorManager", h() + " handlerCampaignLoadEvent error", e2);
                }
            }
        }
    }

    private boolean g(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            if (campaignEx.getPlayable_ads_without_video() == 2) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            o0.a("RewardVideoRefactorManager", h() + " isPlayerAbleAds error:" + th.getMessage());
            return false;
        }
    }

    public void a() {
    }

    public void h(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                this.g.add(campaignEx);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoRefactorManager", h() + " update error", e2);
                }
            }
        }
    }

    public a i() {
        List<a> list;
        if (this.g.size() == 0) {
            o0.a("RewardVideoRefactorManager", h() + " isReady campaignExes is null");
            return null;
        }
        try {
            list = a((List<CampaignEx>) this.g, false);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardVideoRefactorManager", h() + " isReady error", e2);
            }
            list = null;
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public void j() {
        a(this.g);
    }

    public void k() {
    }

    public void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        this.a = aVar;
    }

    private com.mbridge.msdk.videocommon.setting.c b(String str) {
        try {
            if (this.e == null) {
                this.e = b.b().a(c.m().b(), str, b() == 287);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.a("RewardVideoRefactorManager", h() + " getRewardUnitSetting error " + e2.getMessage());
            }
        }
        return this.e;
    }

    public void a(String str, com.mbridge.msdk.videocommon.listener.a aVar) {
        if (this.f6245b == null) {
            this.f6245b = new ConcurrentHashMap<>();
        }
        if (aVar != null && !TextUtils.isEmpty(str)) {
            this.f6245b.put(str, aVar);
        }
    }

    private int g() {
        try {
            return b(this.d).w();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return 100;
            }
            o0.a("RewardVideoRefactorManager", h() + " getRewardReadyRate error:" + th.getMessage());
            return 100;
        }
    }

    public a d() {
        try {
            return i();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            o0.b("RewardVideoRefactorManager", h() + " getCampaignDownLoadTask error:" + th.getMessage());
            return null;
        }
    }

    public String h() {
        return this.d;
    }

    public void c(String str) {
        a remove;
        CampaignEx c2;
        if (!TextUtils.isEmpty(str)) {
            try {
                if (this.h.containsKey(str) && (remove = this.h.remove(str)) != null && (c2 = remove.c()) != null) {
                    this.g.remove(c2);
                    if (MBridgeConstans.DEBUG) {
                        o0.a("RewardVideoRefactorManager", h() + " removeCampaignDownloadTask campaign name: " + c2.getAppName());
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoRefactorManager", h() + " removeCampaignDownloadTask error:" + e2.getMessage());
                }
            }
        }
    }

    public CopyOnWriteArrayList<Map<String, a>> e() {
        try {
            CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(this.h);
            return copyOnWriteArrayList;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            o0.b("RewardVideoRefactorManager", h() + " getCampaignDownLoadTaskList error:" + e2.getMessage());
            return null;
        }
    }

    private int f() {
        if (TextUtils.isEmpty(h())) {
            return 1;
        }
        try {
            com.mbridge.msdk.videocommon.setting.c b2 = b(h());
            if (b2 != null) {
                return b2.l();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.a("RewardVideoRefactorManager", h() + " getDlnet error " + e2.getMessage());
            }
        }
        return 1;
    }

    public void a(List<CampaignEx> list) {
        if (list != null) {
            try {
                this.g.addAll(list);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardVideoRefactorManager", h() + " update error", e2);
                }
            }
        }
    }

    public k(CampaignEx campaignEx, String str, int i) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.g = copyOnWriteArrayList;
        this.d = str;
        this.f = i;
        if (campaignEx != null) {
            copyOnWriteArrayList.add(campaignEx);
        }
    }

    public int b() {
        return this.f;
    }

    private boolean b(CampaignEx campaignEx, String str, a aVar) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if ((aVar != null && aVar.s()) || campaignEx.isDynamicView()) {
            return true;
        }
        if ((campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(1)) && campaignEx.getLoadTimeoutState() == 0 && g.a(str) == null) {
            return false;
        }
        return true;
    }

    private void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            o0.a("RewardVideoRefactorManager", h() + " load campaignExes is null");
            return;
        }
        Iterator<CampaignEx> it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            CampaignEx next = it2.next();
            if (next != null) {
                f(next);
            }
        }
    }

    private int c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return g();
    }

    public List<a> a(List<CampaignEx> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() == 0) {
            o0.a("RewardVideoRefactorManager", h() + " isReady campaignExes is null");
            return arrayList;
        }
        int size = list.size();
        for (CampaignEx next : list) {
            if (next != null) {
                a(z, arrayList, size, next);
            }
        }
        return arrayList;
    }

    private void a(boolean z, List<a> list, int i, CampaignEx campaignEx) {
        try {
            String str = campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode();
            a(z, list, campaignEx, a(campaignEx, str, this.h.get(str)), i);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardVideoRefactorManager", h() + " isReady error", e2);
            }
        }
    }

    private a a(CampaignEx campaignEx, String str, a aVar) {
        if (aVar != null) {
            return aVar;
        }
        a a2 = a(campaignEx);
        a2.x();
        this.h.put(str, a2);
        return a2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x009e A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(boolean r15, java.util.List<com.mbridge.msdk.videocommon.download.a> r16, com.mbridge.msdk.foundation.entity.CampaignEx r17, com.mbridge.msdk.videocommon.download.a r18, int r19) {
        /*
            r14 = this;
            r7 = r14
            r8 = r16
            r9 = r17
            r10 = r18
            java.lang.String r11 = "RewardVideoRefactorManager"
            if (r8 == 0) goto L_0x0210
            if (r9 == 0) goto L_0x0210
            if (r10 != 0) goto L_0x0011
            goto L_0x0210
        L_0x0011:
            r12 = 1
            r13 = 0
            int r0 = r17.getLoadTimeoutState()     // Catch:{ Exception -> 0x0034 }
            boolean r1 = r18.r()     // Catch:{ Exception -> 0x0034 }
            if (r1 != 0) goto L_0x0039
            int r4 = r14.c((com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0034 }
            int r6 = r14.f()     // Catch:{ Exception -> 0x0034 }
            r1 = r14
            r2 = r17
            r3 = r18
            r5 = r15
            boolean r1 = r1.a((com.mbridge.msdk.foundation.entity.CampaignEx) r2, (com.mbridge.msdk.videocommon.download.a) r3, (int) r4, (boolean) r5, (int) r6)     // Catch:{ Exception -> 0x0034 }
            if (r1 == 0) goto L_0x0032
            goto L_0x0039
        L_0x0032:
            r1 = r13
            goto L_0x003a
        L_0x0034:
            r0 = move-exception
            r1 = r13
            r2 = r1
        L_0x0037:
            r3 = r2
            goto L_0x007c
        L_0x0039:
            r1 = r12
        L_0x003a:
            r10.e((boolean) r1)     // Catch:{ Exception -> 0x0050 }
            boolean r2 = r18.p()     // Catch:{ Exception -> 0x0050 }
            if (r2 != 0) goto L_0x0053
            java.lang.String r2 = r14.b((com.mbridge.msdk.foundation.entity.CampaignEx) r9)     // Catch:{ Exception -> 0x0050 }
            boolean r2 = r14.a((java.lang.String) r2, (com.mbridge.msdk.foundation.entity.CampaignEx) r9, (com.mbridge.msdk.videocommon.download.a) r10)     // Catch:{ Exception -> 0x0050 }
            if (r2 == 0) goto L_0x004e
            goto L_0x0053
        L_0x004e:
            r2 = r13
            goto L_0x0054
        L_0x0050:
            r0 = move-exception
            r2 = r13
            goto L_0x0037
        L_0x0053:
            r2 = r12
        L_0x0054:
            if (r0 != 0) goto L_0x005f
            if (r2 == 0) goto L_0x005f
            r10.c((boolean) r12)     // Catch:{ Exception -> 0x005c }
            goto L_0x005f
        L_0x005c:
            r0 = move-exception
            r3 = r13
            goto L_0x007c
        L_0x005f:
            boolean r3 = r18.s()     // Catch:{ Exception -> 0x005c }
            if (r3 != 0) goto L_0x0072
            java.lang.String r3 = r14.e(r9)     // Catch:{ Exception -> 0x005c }
            boolean r3 = r14.b(r9, r3, r10)     // Catch:{ Exception -> 0x005c }
            if (r3 == 0) goto L_0x0070
            goto L_0x0072
        L_0x0070:
            r3 = r13
            goto L_0x0073
        L_0x0072:
            r3 = r12
        L_0x0073:
            if (r0 != 0) goto L_0x0098
            if (r3 == 0) goto L_0x0098
            r10.f((boolean) r12)     // Catch:{ Exception -> 0x007b }
            goto L_0x0098
        L_0x007b:
            r0 = move-exception
        L_0x007c:
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r4 == 0) goto L_0x0098
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r14.h()
            r4.append(r5)
            java.lang.String r5 = " checkResourceReadyState error"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r11, r4, r0)
        L_0x0098:
            boolean r0 = r18.n()
            if (r0 != 0) goto L_0x00a7
            if (r1 == 0) goto L_0x00a5
            if (r2 == 0) goto L_0x00a5
            if (r3 == 0) goto L_0x00a5
            goto L_0x00a7
        L_0x00a5:
            r0 = r13
            goto L_0x00a8
        L_0x00a7:
            r0 = r12
        L_0x00a8:
            r10.a((boolean) r0)
            if (r0 == 0) goto L_0x00b0
            r8.add(r10)
        L_0x00b0:
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r4 == 0) goto L_0x0210
            java.util.ArrayList r4 = r17.getRsIgnoreCheckRule()
            if (r4 != 0) goto L_0x00bf
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x00bf:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r14.h()
            r5.append(r6)
            java.lang.String r6 = "  campaign name = "
            r5.append(r6)
            java.lang.String r6 = r17.getAppName()
            r5.append(r6)
            java.lang.String r6 = "\n\t\tcampaign id = "
            r5.append(r6)
            java.lang.String r6 = r17.getId()
            r5.append(r6)
            java.lang.String r6 = "\n\t\trequest id = "
            r5.append(r6)
            java.lang.String r6 = r17.getRequestId()
            r5.append(r6)
            java.lang.String r6 = "\n\t\tadType = "
            r5.append(r6)
            int r6 = r14.b()
            r5.append(r6)
            java.lang.String r6 = "\n\t\tunitID = "
            r5.append(r6)
            java.lang.String r6 = r14.h()
            r5.append(r6)
            java.lang.String r6 = "\n\t\tisReady = "
            r5.append(r6)
            r5.append(r0)
            java.lang.String r0 = "\n\t\tisDynamicView = "
            r5.append(r0)
            boolean r0 = r17.isDynamicView()
            r5.append(r0)
            java.lang.String r0 = "\n\t\tisTPL = "
            r5.append(r0)
            java.lang.String r0 = r17.getCMPTEntryUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r0 = r0 ^ r12
            r5.append(r0)
            java.lang.String r0 = "\n\t\tcurrentSuccessSize = "
            r5.append(r0)
            int r0 = r16.size()
            r5.append(r0)
            java.lang.String r0 = "\n\t\tisReadyCheckSize = "
            r5.append(r0)
            r6 = r19
            r5.append(r6)
            java.lang.String r0 = "\n\t\ttotalCampaignSize = "
            r5.append(r0)
            java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx> r0 = r7.g
            int r0 = r0.size()
            r5.append(r0)
            java.lang.String r0 = "\n\t\tlinkType = "
            r5.append(r0)
            int r0 = r17.getLinkType()
            r5.append(r0)
            java.lang.String r0 = "\n\t\tloadTimeoutState = "
            r5.append(r0)
            int r0 = r17.getLoadTimeoutState()
            r5.append(r0)
            java.lang.String r0 = "\n\t\tisVideoReady = "
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = "\n\t\t\tisIgnore = "
            r5.append(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            boolean r1 = r4.contains(r1)
            r5.append(r1)
            java.lang.String r1 = "\n\t\t\treadyRate == "
            r5.append(r1)
            int r1 = r14.c((com.mbridge.msdk.foundation.entity.CampaignEx) r9)
            r5.append(r1)
            java.lang.String r1 = "\n\t\t\tCDRate = "
            r5.append(r1)
            int r1 = r14.c()
            r5.append(r1)
            java.lang.String r1 = "\n\t\t\tdlnet = "
            r5.append(r1)
            int r1 = r14.f()
            r5.append(r1)
            java.lang.String r1 = "\n\t\t\tctn = "
            r5.append(r1)
            int r1 = r14.d(r9)
            r5.append(r1)
            java.lang.String r1 = "\n\t\t\tdownloadState = "
            r5.append(r1)
            int r1 = r18.j()
            java.lang.String r1 = r14.a((int) r1)
            r5.append(r1)
            java.lang.String r1 = "\n\t\tisTemplateReady = "
            r5.append(r1)
            r5.append(r3)
            r5.append(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            boolean r1 = r4.contains(r1)
            r5.append(r1)
            java.lang.String r1 = "\n\t\tisEndCardReady = "
            r5.append(r1)
            r5.append(r2)
            r5.append(r0)
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r4.contains(r0)
            r5.append(r0)
            java.lang.String r0 = "\n\t\t\tisOnlyPlayable = "
            r5.append(r0)
            boolean r0 = r14.g(r9)
            r5.append(r0)
            java.lang.String r0 = "\n\t\t\tisPlayableEndCard(dynamicView) = "
            r5.append(r0)
            java.lang.String r0 = r17.getendcard_url()
            boolean r0 = com.mbridge.msdk.foundation.tools.t0.l((java.lang.String) r0)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r11, r0)
        L_0x0210:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.k.a(boolean, java.util.List, com.mbridge.msdk.foundation.entity.CampaignEx, com.mbridge.msdk.videocommon.download.a, int):void");
    }

    private String a(int i) {
        if (i == 0) {
            return "DOWNLOAD_READY";
        }
        if (i == 1) {
            return "DOWNLOAD_RUN";
        }
        if (i == 2) {
            return "DOWNLOAD_PAUSE";
        }
        if (i == 4) {
            return "DOWNLOAD_STOP";
        }
        if (i != 5) {
            return "Unknown";
        }
        return "DOWNLOAD_DONE";
    }

    private a a(CampaignEx campaignEx) {
        a aVar = null;
        try {
            a aVar2 = new a(this.c, campaignEx, h(), f());
            try {
                aVar2.e(campaignEx);
                aVar2.a(b());
                aVar2.d(c(campaignEx));
                aVar2.b(c());
                aVar2.e(d(campaignEx));
                aVar2.a((c) null);
                aVar2.a((com.mbridge.msdk.videocommon.listener.a) new a(h(), this.f6245b, this.a));
                return aVar2;
            } catch (Exception e2) {
                e = e2;
                aVar = aVar2;
            }
        } catch (Exception e3) {
            e = e3;
            if (MBridgeConstans.DEBUG) {
                o0.a("RewardVideoRefactorManager", h() + " createAndStartCampaignDownloadTask error " + e.getMessage());
            }
            return aVar;
        }
    }

    private boolean a(a aVar, int i) {
        if (aVar == null || TextUtils.isEmpty(aVar.d())) {
            return true;
        }
        if (i == 0) {
            if (aVar.c() == null || TextUtils.isEmpty(aVar.c().getVideoUrlEncode())) {
                return false;
            }
            return true;
        } else if (Utils.getDownloadRate(aVar.e(), aVar.h()) >= i) {
            return true;
        } else {
            return false;
        }
    }

    private boolean a(CampaignEx campaignEx, a aVar, int i, boolean z, int i2) {
        if (aVar == null || campaignEx == null) {
            return false;
        }
        if (aVar.r() || g(campaignEx) || TextUtils.isEmpty(aVar.d()) || i2 == 3) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(0)) {
            return true;
        }
        if (campaignEx.getIsTimeoutCheckVideoStatus() == 1 && campaignEx.getVideoCheckType() == 1) {
            return true;
        }
        long h2 = aVar.h();
        long e2 = aVar.e();
        if (z && campaignEx.getVideoCheckType() == 1) {
            if (i == 0) {
                return true;
            }
            if (!(e2 == 0 && h2 == 0) && h2 >= ((long) (i / 100)) * e2) {
                campaignEx.setIsTimeoutCheckVideoStatus(1);
                return true;
            }
        }
        return a(aVar, i);
    }

    private boolean a(String str, CampaignEx campaignEx, a aVar) {
        if (!(campaignEx == null || aVar == null)) {
            try {
                if (aVar.p()) {
                    o0.a("RewardVideoRefactorManager", h() + " checkEndCardZipOrSourceDownLoad endCard download success");
                    return true;
                } else if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                    return (campaignEx.isDynamicView() && !t0.l(str)) || y0.a(str) || a(str, campaignEx);
                } else {
                    return true;
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    o0.a("RewardVideoRefactorManager", h() + " checkEndCardDownload error " + th.getMessage());
                }
            }
        }
    }

    private boolean a(String str, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !g(campaignEx)) {
            return true;
        }
        if ((campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) && !y0.b(g.a(str))) {
            return y0.b(g.b(str));
        }
        return true;
    }

    public a a(String str) {
        if (!TextUtils.isEmpty(str) && this.h.containsKey(str)) {
            return this.h.get(str);
        }
        return null;
    }
}
