package com.mbridge.msdk.reward.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.e4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.cache.a;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.reward.adapter.b;
import com.mbridge.msdk.reward.controller.a;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.mbridge.msdk.videocommon.a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class c {
    /* access modifiers changed from: private */
    public boolean A = false;
    /* access modifiers changed from: private */
    public long B = 0;
    /* access modifiers changed from: private */
    public String C;
    /* access modifiers changed from: private */
    public h D;
    /* access modifiers changed from: private */
    public boolean E = false;
    /* access modifiers changed from: private */
    public boolean F = false;
    public String G = "";
    public String H = "";
    public String I = "";
    public int J = 0;
    public String K;
    /* access modifiers changed from: private */
    public Handler L = new a(Looper.getMainLooper());
    /* access modifiers changed from: private */
    public boolean M = false;
    private long N = 0;
    volatile boolean O = false;
    volatile boolean P = false;
    volatile boolean Q = false;
    volatile boolean R = false;
    volatile boolean S = false;
    public volatile boolean T = false;
    private String U = "";
    /* access modifiers changed from: private */
    public List<CampaignEx> V;
    /* access modifiers changed from: private */
    public CopyOnWriteArrayList<CampaignEx> W;
    /* access modifiers changed from: private */
    public List<CampaignEx> X;
    /* access modifiers changed from: private */
    public Context a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f5800b;
    /* access modifiers changed from: private */
    public String c;
    private int d;
    private int e;
    private int f;
    private boolean g;
    /* access modifiers changed from: private */
    public String h;
    private com.mbridge.msdk.video.bt.module.orglistener.h i;
    /* access modifiers changed from: private */
    public volatile a j;
    /* access modifiers changed from: private */
    public volatile a.j k;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.videocommon.setting.c l;
    private boolean m = false;
    private boolean n = false;
    public Object o = new Object();
    private CopyOnWriteArrayList<CampaignEx> p = new CopyOnWriteArrayList<>();
    /* access modifiers changed from: private */
    public int q = 2;
    /* access modifiers changed from: private */
    public boolean r;
    /* access modifiers changed from: private */
    public boolean s;
    private String t = "";
    /* access modifiers changed from: private */
    public String u;
    private int v;
    private int w;
    private int x;
    private CampaignUnit y;
    /* access modifiers changed from: private */
    public CopyOnWriteArrayList<CampaignEx> z;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:123:0x0301, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:124:0x0302, code lost:
            r2 = r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x005d, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:160:0x03c7, code lost:
            if (com.mbridge.msdk.reward.adapter.c.v(r1.a) != null) goto L_0x03c9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:161:0x03c9, code lost:
            com.mbridge.msdk.reward.adapter.c.v(r1.a).removeMessages(5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:162:0x03d2, code lost:
            removeMessages(6);
            r7 = r1.a;
            com.mbridge.msdk.reward.adapter.c.a(r7, com.mbridge.msdk.reward.adapter.c.s(r7), com.mbridge.msdk.reward.adapter.c.g(r1.a), com.mbridge.msdk.reward.adapter.c.u(r1.a), "");
            r2 = com.mbridge.msdk.foundation.error.a.a(880002, "errorCode: 3508 errorMessage: data load failed, exception is: " + r2.getMessage());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:163:0x03fe, code lost:
            if (r6 != null) goto L_0x0400;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:164:0x0400, code lost:
            r6.b((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) com.mbridge.msdk.reward.adapter.c.g(r1.a));
            r6.a(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:165:0x040c, code lost:
            com.mbridge.msdk.reward.adapter.c.a(r1.a).a(com.mbridge.msdk.reward.adapter.c.g(r1.a), r2, r6);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0061, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:184:0x04a2, code lost:
            com.mbridge.msdk.foundation.tools.o0.a("RewardMVVideoAdapter", r0.getMessage());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:185:0x04aa, code lost:
            r0.printStackTrace();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:200:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:212:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:220:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Removed duplicated region for block: B:104:0x02a1 A[Catch:{ Exception -> 0x01fc, all -> 0x005d }] */
        /* JADX WARNING: Removed duplicated region for block: B:105:0x02a3 A[Catch:{ Exception -> 0x01fc, all -> 0x005d }] */
        /* JADX WARNING: Removed duplicated region for block: B:153:0x0399 A[Catch:{ Exception -> 0x0301, all -> 0x005d }] */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x005d A[Catch:{ Exception -> 0x0061, all -> 0x005d }, ExcHandler: all (r0v1 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ Exception -> 0x0061, all -> 0x005d }]), Splitter:B:1:0x0010] */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x0236 A[Catch:{ Exception -> 0x01fc, all -> 0x005d }] */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x0238 A[ADDED_TO_REGION, Catch:{ Exception -> 0x01fc, all -> 0x005d }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void handleMessage(android.os.Message r20) {
            /*
                r19 = this;
                r1 = r19
                r2 = r20
                java.lang.String r3 = "_"
                java.lang.String r4 = "RewardMVVideoAdapter"
                java.lang.String r5 = "errorCode: 3508 errorMessage: data load failed, exception is: "
                com.mbridge.msdk.reward.adapter.c r6 = com.mbridge.msdk.reward.adapter.c.this
                com.mbridge.msdk.foundation.same.report.metrics.c r6 = r6.a((android.os.Message) r2)
                int r7 = r2.what     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r8 = 8
                if (r7 == r8) goto L_0x0473
                r8 = 18
                if (r7 == r8) goto L_0x045b
                java.lang.String r8 = ""
                r9 = 1
                r10 = 5
                r11 = 6
                r12 = 0
                switch(r7) {
                    case 1: goto L_0x0451;
                    case 2: goto L_0x0451;
                    case 3: goto L_0x041d;
                    case 4: goto L_0x02c5;
                    case 5: goto L_0x0088;
                    case 6: goto L_0x0025;
                    default: goto L_0x0023;
                }
            L_0x0023:
                goto L_0x04ad
            L_0x0025:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r3 = r2.f5800b     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r5 = r5.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r7 = r7.X     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r8 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r8 = r8.s     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.a((java.lang.String) r3, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r5, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r7, (boolean) r8)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r2 = r2.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x04ad
                r1.removeMessages(r11)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x0065
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.removeMessages(r10)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x0065
            L_0x005d:
                r0 = move-exception
                r2 = r0
                goto L_0x04a2
            L_0x0061:
                r0 = move-exception
                r2 = r0
                goto L_0x04aa
            L_0x0065:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r2 = r2.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r2 = r2.R     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 != 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.R = r9     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r2 = r2.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r3 = r3.z     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r3, (com.mbridge.msdk.foundation.same.report.metrics.c) r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x04ad
            L_0x0088:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r2 = r2.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r2 = r2.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x0109
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r2 = r2.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                int r2 = r2.size()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 <= 0) goto L_0x0109
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r2 = r2.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.Object r2 = r2.get(r12)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r5 = r2.getCMPTEntryUrl()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r15 = r5 ^ 1
                int r16 = r2.getNscpt()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r13 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r14 = r13.z     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r17 = 1
                r18 = 0
                boolean r2 = r13.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r14, (boolean) r15, (int) r16, (boolean) r17, (boolean) r18)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x0109
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r3 = r2.f5800b     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r5 = r5.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r7 = r7.X     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r8 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r8 = r8.s     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.a((java.lang.String) r3, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r5, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r7, (boolean) r8)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r1.sendEmptyMessage(r11)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r1.removeMessages(r10)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r2 = r2.R     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 != 0) goto L_0x0108
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.R = r9     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r2 = r2.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r3 = r3.z     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.a((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r3, (com.mbridge.msdk.foundation.same.report.metrics.c) r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
            L_0x0108:
                return
            L_0x0109:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r5 = r2.f5800b     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r7 = r7.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r13 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r13 = r13.s     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.a((java.lang.String) r5, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r7, (boolean) r13, (java.lang.String) r8)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x0138
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.removeMessages(r10)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.removeMessages(r11)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
            L_0x0138:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r2 = r2.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x0159
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r2 = r2.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                int r2 = r2.size()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 <= 0) goto L_0x0159
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r2 = r2.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.Object r2 = r2.get(r12)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x015a
            L_0x0159:
                r2 = 0
            L_0x015a:
                if (r2 != 0) goto L_0x017c
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r5 = r5.W     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r5 == 0) goto L_0x017c
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r5 = r5.W     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                int r5 = r5.size()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r5 <= 0) goto L_0x017c
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r2 = r2.W     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.Object r2 = r2.get(r12)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch:{ Exception -> 0x0061, all -> 0x005d }
            L_0x017c:
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r5 = r5.S     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r5 == 0) goto L_0x0194
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r5 = r5.T     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r5 == 0) goto L_0x04ad
                if (r2 == 0) goto L_0x04ad
                java.lang.String r2 = r2.getNLRid()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 != 0) goto L_0x04ad
            L_0x0194:
                java.lang.String r2 = "errorCode: 3401 errorMessage: resource load timeout"
                r5 = 880010(0xd6d8a, float:1.233157E-39)
                com.mbridge.msdk.foundation.error.b r2 = com.mbridge.msdk.foundation.error.a.a(r5, r2)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r5.S = r12     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r6 == 0) goto L_0x01a6
                r6.a((com.mbridge.msdk.foundation.error.b) r2)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
            L_0x01a6:
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r5 = r5.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r7 = r7.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r5.a(r7, r2, r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r2 = r2.z     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r2 = r2.z     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                int r2 = r2.size()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 <= 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.concurrent.CopyOnWriteArrayList r2 = r2.z     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r5 = r12
            L_0x01d4:
                boolean r6 = r2.hasNext()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r6 == 0) goto L_0x04ad
                java.lang.Object r6 = r2.next()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r6 = (com.mbridge.msdk.foundation.entity.CampaignEx) r6     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r6 == 0) goto L_0x0200
                java.lang.String r7 = r6.getVideoUrlEncode()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r7 != 0) goto L_0x0200
                com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager r7 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r8 = r6.getVideoUrlEncode()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r7 = r7.containsVideoKey(r8)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r7 != 0) goto L_0x0200
                r7 = r9
                goto L_0x0201
            L_0x01fc:
                r0 = move-exception
                r6 = r0
                goto L_0x02b8
            L_0x0200:
                r7 = r12
            L_0x0201:
                if (r6 == 0) goto L_0x021c
                java.lang.String r8 = r6.getendcard_url()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 != 0) goto L_0x021c
                com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager r8 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r10 = r6.getendcard_url()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r8 = r8.containsZipKey(r10)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 != 0) goto L_0x021c
                r7 = r9
            L_0x021c:
                if (r6 == 0) goto L_0x0269
                java.lang.String r8 = r6.getCMPTEntryUrl()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 != 0) goto L_0x0269
                com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager r8 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r10 = r6.getCMPTEntryUrl()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r8 = r8.containsZipKey(r10)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 != 0) goto L_0x0238
                r7 = r9
                goto L_0x0269
            L_0x0238:
                if (r5 != 0) goto L_0x0269
                if (r7 != 0) goto L_0x0269
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                r8.<init>()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r10 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r10 = r10.f5800b     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                r8.append(r10)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                r8.append(r3)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r10 = r6.getRequestId()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                r8.append(r10)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                r8.append(r3)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r10 = r6.getCMPTEntryUrl()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                r8.append(r10)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                com.mbridge.msdk.videocommon.a$a r8 = com.mbridge.msdk.videocommon.a.b(r8)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 != 0) goto L_0x0269
                r5 = r9
            L_0x0269:
                if (r6 == 0) goto L_0x01d4
                com.mbridge.msdk.foundation.entity.CampaignEx$c r8 = r6.getRewardTemplateMode()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 == 0) goto L_0x01d4
                com.mbridge.msdk.foundation.entity.CampaignEx$c r8 = r6.getRewardTemplateMode()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r8 = r8.e()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 != 0) goto L_0x01d4
                com.mbridge.msdk.foundation.entity.CampaignEx$c r8 = r6.getRewardTemplateMode()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r8 = r8.e()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r10 = "cmpt=1"
                boolean r8 = r8.contains(r10)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 != 0) goto L_0x01d4
                com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager r8 = com.mbridge.msdk.foundation.download.download.ResDownloadCheckManager.getInstance()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx$c r10 = r6.getRewardTemplateMode()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                java.lang.String r10 = r10.e()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r8 = r8.containsZipKey(r10)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 != 0) goto L_0x02a3
                goto L_0x01d4
            L_0x02a3:
                java.lang.String r8 = r6.getCMPTEntryUrl()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                if (r8 == 0) goto L_0x01d4
                if (r7 != 0) goto L_0x01d4
                int r7 = r6.getAdType()     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                com.mbridge.msdk.videocommon.a.a(r7, r6)     // Catch:{ Exception -> 0x01fc, all -> 0x005d }
                goto L_0x01d4
            L_0x02b8:
                boolean r7 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r7 == 0) goto L_0x01d4
                java.lang.String r6 = r6.getMessage()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.foundation.tools.o0.b(r4, r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x01d4
            L_0x02c5:
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r3 = r3.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r3 == 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r7 = r3.f5800b     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r9 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r9 = r9.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r13 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r13 = r13.s     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r3.a((java.lang.String) r7, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r9, (boolean) r13, (java.lang.String) r8)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r3 = 880002(0xd6d82, float:1.233145E-39)
                java.lang.String r7 = "unknow error in load failed"
                com.mbridge.msdk.foundation.error.b r7 = com.mbridge.msdk.foundation.error.a.a(r3, r7)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                java.lang.Object r9 = r2.obj     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r9 != 0) goto L_0x0320
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r2 == 0) goto L_0x0305
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r2.removeMessages(r10)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                goto L_0x0305
            L_0x0301:
                r0 = move-exception
                r2 = r0
                goto L_0x03c1
            L_0x0305:
                r1.removeMessages(r11)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                java.lang.String r2 = "=====================onVideoLoadFail=====================00000"
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r4, (java.lang.String) r2)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                boolean r2 = r2.S     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r2 != 0) goto L_0x0393
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r2.S = r12     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                java.lang.String r2 = "errorCode: 3506 errorMessage: data load failed"
                com.mbridge.msdk.foundation.error.b r2 = com.mbridge.msdk.foundation.error.a.a(r3, r2)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
            L_0x031d:
                r7 = r2
                goto L_0x0393
            L_0x0320:
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                int r2 = r2.arg1     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                boolean r13 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r13 == 0) goto L_0x0354
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r2 == 0) goto L_0x033b
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                android.os.Handler r2 = r2.L     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r2.removeMessages(r10)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
            L_0x033b:
                r1.removeMessages(r11)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                java.lang.String r2 = "=====================onVideoLoadFail=====================11111"
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r4, (java.lang.String) r2)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                boolean r2 = r2.S     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r2 != 0) goto L_0x0393
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r2.S = r12     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                java.lang.String r2 = "errorCode: 3507 errorMessage: data load failed, errorMsg null"
                com.mbridge.msdk.foundation.error.b r2 = com.mbridge.msdk.foundation.error.a.a(r3, r2)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                goto L_0x031d
            L_0x0354:
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                android.os.Handler r7 = r7.L     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r7 == 0) goto L_0x0365
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                android.os.Handler r7 = r7.L     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r7.removeMessages(r10)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
            L_0x0365:
                r1.removeMessages(r11)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r7 = 880021(0xd6d95, float:1.233172E-39)
                if (r2 != r7) goto L_0x0374
                java.lang.String r2 = "errorCode: 3507 errorMessage: data load failed, errorMsg is APP ALREADY INSTALLED"
                com.mbridge.msdk.foundation.error.b r2 = com.mbridge.msdk.foundation.error.a.a(r7, r2)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                goto L_0x031d
            L_0x0374:
                r7 = 880003(0xd6d83, float:1.233147E-39)
                java.lang.String r13 = "errorCode: 3507 errorMessage: data load failed, errorMsg is "
                if (r2 == r7) goto L_0x038a
                if (r2 == r11) goto L_0x038a
                r14 = 7
                if (r2 != r14) goto L_0x0381
                goto L_0x038a
            L_0x0381:
                java.lang.String r2 = r13.concat(r9)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                com.mbridge.msdk.foundation.error.b r2 = com.mbridge.msdk.foundation.error.a.a(r3, r2)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                goto L_0x031d
            L_0x038a:
                java.lang.String r2 = r13.concat(r9)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                com.mbridge.msdk.foundation.error.b r2 = com.mbridge.msdk.foundation.error.a.a(r7, r2)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                goto L_0x031d
            L_0x0393:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r2.S = r12     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r6 == 0) goto L_0x03b0
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                java.util.List r2 = r2.V     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r6.b((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r2)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                com.mbridge.msdk.foundation.error.b r2 = r6.p()     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                if (r2 != 0) goto L_0x03ac
                r6.a((com.mbridge.msdk.foundation.error.b) r7)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                goto L_0x03b0
            L_0x03ac:
                com.mbridge.msdk.foundation.error.b r7 = r6.p()     // Catch:{ Exception -> 0x0301, all -> 0x005d }
            L_0x03b0:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r2 = r2.j     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r9 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                java.util.List r9 = r9.V     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                r2.a(r9, r7, r6)     // Catch:{ Exception -> 0x0301, all -> 0x005d }
                goto L_0x04ad
            L_0x03c1:
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                android.os.Handler r7 = r7.L     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r7 == 0) goto L_0x03d2
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                android.os.Handler r7 = r7.L     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r7.removeMessages(r10)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
            L_0x03d2:
                r1.removeMessages(r11)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r7 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r9 = r7.f5800b     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r10 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r10 = r10.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r11 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r11 = r11.s     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r7.a((java.lang.String) r9, (java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r10, (boolean) r11, (java.lang.String) r8)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r7.<init>(r5)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r2 = r2.getMessage()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r7.append(r2)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r2 = r7.toString()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.foundation.error.b r2 = com.mbridge.msdk.foundation.error.a.a(r3, r2)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r6 == 0) goto L_0x040c
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r3 = r3.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r6.b((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r3)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r6.a((com.mbridge.msdk.foundation.error.b) r2)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
            L_0x040c:
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r3 = r3.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.util.List r5 = r5.V     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r3.a(r5, r2, r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x04ad
            L_0x041d:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r2 = r2.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x0430
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r2 = r2.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r3 = "campaign is ok"
                r2.a((java.lang.String) r3, (com.mbridge.msdk.foundation.same.report.metrics.c) r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
            L_0x0430:
                android.os.Message r2 = new android.os.Message     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.<init>()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.what = r10     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r6 == 0) goto L_0x044a
                android.os.Bundle r3 = new android.os.Bundle     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r3.<init>()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r5 = "metrics_data_lrid"
                java.lang.String r6 = r6.o()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r3.putString(r5, r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.setData(r3)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
            L_0x044a:
                int r3 = com.mbridge.msdk.foundation.same.a.L     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                long r5 = (long) r3     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r1.sendMessageDelayed(r2, r5)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x04ad
            L_0x0451:
                java.lang.Object r2 = r2.obj     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r3.a((java.lang.String) r2, (com.mbridge.msdk.foundation.same.report.metrics.c) r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x04ad
            L_0x045b:
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.controller.a$j r2 = r2.k     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.controller.a$j r2 = r2.k     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r3 = r3.C     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.a(r3, r6)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x04ad
            L_0x0473:
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.a r3 = r3.j     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r3 == 0) goto L_0x04ad
                java.lang.Object r2 = r2.obj     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.foundation.entity.CampaignEx r2 = (com.mbridge.msdk.foundation.entity.CampaignEx) r2     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r2 == 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r3 = r3.f5800b     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                if (r3 != 0) goto L_0x04ad
                com.mbridge.msdk.reward.adapter.c r3 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                android.content.Context r3 = r3.a     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r5 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                java.lang.String r5 = r5.f5800b     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.report.a.a(r3, r2, r5)     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                com.mbridge.msdk.reward.adapter.c r2 = com.mbridge.msdk.reward.adapter.c.this     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                r2.l()     // Catch:{ Exception -> 0x0061, all -> 0x005d }
                goto L_0x04ad
            L_0x04a2:
                java.lang.String r2 = r2.getMessage()
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r4, (java.lang.String) r2)
                goto L_0x04ad
            L_0x04aa:
                r2.printStackTrace()
            L_0x04ad:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a.handleMessage(android.os.Message):void");
        }
    }

    public class b extends com.mbridge.msdk.reward.request.a {
        final /* synthetic */ com.mbridge.msdk.foundation.same.report.metrics.c e;

        public b(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.e = cVar;
        }

        public void a(CampaignUnit campaignUnit) {
            CampaignEx campaignEx;
            try {
                c.this.c(campaignUnit);
                d unused = c.this.a(campaignUnit);
                if (campaignUnit != null) {
                    c.this.G = campaignUnit.getRequestId();
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
                if (c.this.z != null && c.this.z.size() > 0 && (campaignEx = (CampaignEx) c.this.z.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                    c.this.z.clear();
                }
                if (c.this.V != null) {
                    c.this.V.clear();
                }
                c.this.O = false;
                c.this.P = false;
                synchronized (c.this.o) {
                    if (c.this.Q) {
                        c.this.Q = false;
                    }
                    c.this.S = false;
                    c.this.R = false;
                    c.this.b("exception after load success", this.e);
                    c.this.n();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }

        public void b(int i, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            CampaignEx campaignEx;
            if (i == -1) {
                long unused = c.this.B = System.currentTimeMillis();
            }
            if (c.this.z != null && c.this.z.size() > 0 && (campaignEx = (CampaignEx) c.this.z.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                c.this.z.clear();
            }
            if (c.this.V != null) {
                c.this.V.clear();
            }
            c.this.O = false;
            c.this.P = false;
            synchronized (c.this.o) {
                try {
                    if (c.this.Q) {
                        c.this.Q = false;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            c.this.a(cVar, i);
            c.this.S = false;
            c.this.R = false;
            if (!c.this.M) {
                c.this.a(i, str, cVar);
            }
            c.this.n();
        }
    }

    public class d implements b.n {
        com.mbridge.msdk.foundation.same.report.metrics.c a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5805b;
        final /* synthetic */ boolean c;
        final /* synthetic */ CopyOnWriteArrayList d;
        final /* synthetic */ int e;

        public class a implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.foundation.error.b f5806b;

            public a(String str, com.mbridge.msdk.foundation.error.b bVar) {
                this.a = str;
                this.f5806b = bVar;
            }

            public void run() {
                c cVar = c.this;
                cVar.a(cVar.f5800b, (List<CampaignEx>) c.this.V, c.this.s, this.a);
                if (c.this.L != null) {
                    c.this.L.removeMessages(5);
                }
                if (!c.this.S && c.this.j != null) {
                    c.this.S = false;
                    com.mbridge.msdk.foundation.error.b bVar = this.f5806b;
                    if (bVar != null) {
                        bVar.c("errorCode: 3202 errorMessage: temp resource download failed");
                    }
                    d dVar = d.this;
                    if (dVar.a == null) {
                        dVar.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    d dVar2 = d.this;
                    dVar2.a.b((List<CampaignEx>) dVar2.d);
                    d.this.a.a(this.f5806b);
                    c.this.j.a(c.this.V, this.f5806b, d.this.a);
                    o0.a("RewardMVVideoAdapter", "播放模板下载失败，非大模板 onVideoLoadFail");
                }
            }
        }

        public class b implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.foundation.error.b f5807b;

            public b(String str, com.mbridge.msdk.foundation.error.b bVar) {
                this.a = str;
                this.f5807b = bVar;
            }

            public void run() {
                c cVar = c.this;
                cVar.a(cVar.f5800b, (List<CampaignEx>) c.this.V, c.this.s, this.a);
                if (c.this.L != null) {
                    c.this.L.removeMessages(5);
                }
                if (!c.this.S && c.this.j != null) {
                    c.this.S = false;
                    com.mbridge.msdk.foundation.error.b bVar = this.f5807b;
                    if (bVar != null) {
                        bVar.c("errorCode: 3203 errorMessage: tpl temp resource download failed");
                    }
                    d dVar = d.this;
                    if (dVar.a == null) {
                        dVar.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    d dVar2 = d.this;
                    dVar2.a.b((List<CampaignEx>) dVar2.d);
                    d.this.a.a(this.f5807b);
                    c.this.j.a(c.this.V, this.f5807b, d.this.a);
                    o0.a("RewardMVVideoAdapter", "播放模板下载失败，大模板，nscpt 1 onVideoLoadFail");
                }
            }
        }

        public d(CampaignEx campaignEx, boolean z, CopyOnWriteArrayList copyOnWriteArrayList, int i) {
            this.f5805b = campaignEx;
            this.c = z;
            this.d = copyOnWriteArrayList;
            this.e = i;
            this.a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        public void a(String str, String str2, String str3, String str4) {
        }

        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            o0.a("RewardMVVideoAdapter", "template 下载失败： ");
            if (bVar != null) {
                bVar.c("errorCode: 3202 errorMessage: temp resource download failed");
            }
            if (!this.c && c.this.j != null && c.this.L != null) {
                o0.a("RewardMVVideoAdapter", "播放模板下载失败，非大模板");
                if (this.f5805b.getRsIgnoreCheckRule() == null || this.f5805b.getRsIgnoreCheckRule().size() <= 0 || !this.f5805b.getRsIgnoreCheckRule().contains(1)) {
                    c.this.L.post(new a(str2, bVar));
                } else {
                    o0.c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                }
            } else if (this.e == 1) {
                if (this.f5805b.getRsIgnoreCheckRule() != null && this.f5805b.getRsIgnoreCheckRule().size() > 0) {
                    if (this.f5805b.getRsIgnoreCheckRule().contains(3)) {
                        o0.c("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                        return;
                    } else if (this.f5805b.getCMPTEntryUrl().equals(this.f5805b.getendcard_url()) && this.f5805b.getRsIgnoreCheckRule().contains(2)) {
                        o0.c("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                        return;
                    }
                }
                if (c.this.j != null && c.this.L != null) {
                    c.this.L.post(new b(str2, bVar));
                }
            }
        }
    }

    public class f extends c.a {
        public f() {
        }

        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            com.mbridge.msdk.reward.report.metrics.a.a().a(str, cVar);
        }
    }

    public class g implements Runnable {
        final /* synthetic */ CampaignUnit a;

        public g(CampaignUnit campaignUnit) {
            this.a = campaignUnit;
        }

        public void run() {
            j.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(c.this.a)).a();
            CampaignUnit campaignUnit = this.a;
            if (campaignUnit != null && campaignUnit.getAds() != null && this.a.getAds().size() > 0) {
                c.this.d((List<CampaignEx>) this.a.getAds());
            }
        }
    }

    public class h implements Runnable {
        private String a;

        /* renamed from: b  reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.report.metrics.c f5811b;

        public h(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.a = str;
            this.f5811b = cVar;
        }

        public void run() {
            try {
                if (!c.this.E) {
                    boolean unused = c.this.F = true;
                    if (c.this.L != null) {
                        Message obtainMessage = c.this.L.obtainMessage();
                        obtainMessage.obj = this.a;
                        obtainMessage.what = 2;
                        if (this.f5811b != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("metrics_data_lrid", this.f5811b.o());
                            obtainMessage.setData(bundle);
                        }
                        c.this.L.sendMessage(obtainMessage);
                    }
                }
            } catch (Exception e) {
                o0.b("RewardMVVideoAdapter", e.getMessage());
            }
        }
    }

    public class i implements Runnable {
        private String a;

        /* renamed from: b  reason: collision with root package name */
        private com.mbridge.msdk.foundation.same.report.metrics.c f5812b;

        public i(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            this.a = str;
            this.f5812b = cVar;
        }

        public void run() {
            try {
                if (com.mbridge.msdk.util.b.a()) {
                    c cVar = c.this;
                    String unused = cVar.u = com.mbridge.msdk.b.a(cVar.f5800b, c.this.a);
                }
                c cVar2 = c.this;
                String unused2 = cVar2.h = t0.a(cVar2.a, c.this.f5800b);
                if (!c.this.F) {
                    if (!(c.this.D == null || c.this.L == null)) {
                        c.this.L.removeCallbacks(c.this.D);
                    }
                    boolean unused3 = c.this.E = true;
                    if (c.this.L != null) {
                        Message obtainMessage = c.this.L.obtainMessage();
                        obtainMessage.obj = this.a;
                        obtainMessage.what = 1;
                        if (this.f5812b != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("metrics_data_lrid", this.f5812b.o());
                            obtainMessage.setData(bundle);
                        }
                        c.this.L.sendMessage(obtainMessage);
                    }
                    if (!TextUtils.isEmpty(c.this.h)) {
                        o0.b("RewardMVVideoAdapter", "excludeId : " + c.this.h);
                    }
                }
            } catch (Exception e) {
                o0.b("RewardMVVideoAdapter", e.getMessage());
            }
        }
    }

    public c(Context context, String str, String str2) {
        try {
            this.a = context.getApplicationContext();
            this.f5800b = str2;
            this.c = str;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private String i() {
        try {
            if (y0.b(com.mbridge.msdk.reward.controller.a.c0)) {
                return com.mbridge.msdk.reward.controller.a.c0;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return "";
    }

    private String k() {
        int i2;
        com.mbridge.msdk.setting.g b2 = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        if (TextUtils.isEmpty(this.C)) {
            i2 = b2.p0();
        } else {
            i2 = b2.B();
        }
        return com.mbridge.msdk.foundation.same.net.utils.d.h().a(this.C, i2);
    }

    /* access modifiers changed from: private */
    public void n() {
        try {
            if (y0.b(this.f5800b)) {
                com.mbridge.msdk.reward.controller.a.a(this.f5800b, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void c(String str) {
        this.t = str;
    }

    public void d(boolean z2) {
        this.r = z2;
    }

    public void e(boolean z2) {
        this.s = z2;
    }

    public void f(boolean z2) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList;
        if (!z2 && (copyOnWriteArrayList = this.z) != null && copyOnWriteArrayList.size() > 0) {
            com.mbridge.msdk.videocommon.cache.a.a().a(this.f5800b, (List<CampaignEx>) this.z);
        }
    }

    public boolean g(boolean z2) {
        if (z2) {
            List<CampaignEx> list = this.X;
            if (list == null || list.size() <= 0) {
                return false;
            }
            for (CampaignEx next : this.X) {
                if (next != null) {
                    next.setLoadTimeoutState(1);
                    if (next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e())) {
                        ResDownloadCheckManager instance = ResDownloadCheckManager.getInstance();
                        instance.setTemplatePreLoadDone(this.f5800b + "_" + next.getRequestId() + "_" + next.getRewardTemplateMode().e(), true);
                    }
                }
            }
            com.mbridge.msdk.videocommon.cache.a.a().a(this.f5800b, this.X, "load_timeout", 1);
            return true;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.z;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        Iterator<CampaignEx> it2 = this.z.iterator();
        while (it2.hasNext()) {
            CampaignEx next2 = it2.next();
            if (next2 != null) {
                next2.setLoadTimeoutState(1);
                if (next2.getRewardTemplateMode() != null && !TextUtils.isEmpty(next2.getRewardTemplateMode().e())) {
                    ResDownloadCheckManager instance2 = ResDownloadCheckManager.getInstance();
                    instance2.setTemplatePreLoadDone(this.f5800b + "_" + next2.getRequestId() + "_" + next2.getRewardTemplateMode().e(), true);
                }
            }
        }
        com.mbridge.msdk.videocommon.cache.a.a().a(this.f5800b, (List<CampaignEx>) this.z, "load_timeout", 1);
        return true;
    }

    public void h(boolean z2) {
        if (z2) {
            List<CampaignEx> list = this.X;
            if (list != null && list.size() > 0) {
                for (CampaignEx next : this.X) {
                    if (next != null) {
                        next.setLoadTimeoutState(0);
                        if (next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e())) {
                            ResDownloadCheckManager instance = ResDownloadCheckManager.getInstance();
                            instance.setTemplatePreLoadDone(this.f5800b + "_" + next.getRequestId() + "_" + next.getRewardTemplateMode().e(), false);
                        }
                    }
                }
                com.mbridge.msdk.videocommon.cache.a.a().a(this.f5800b, this.X, "load_timeout", 0);
                return;
            }
            return;
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.z;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            Iterator<CampaignEx> it2 = this.z.iterator();
            while (it2.hasNext()) {
                CampaignEx next2 = it2.next();
                if (next2 != null) {
                    next2.setLoadTimeoutState(0);
                    if (next2.getRewardTemplateMode() != null && !TextUtils.isEmpty(next2.getRewardTemplateMode().e())) {
                        ResDownloadCheckManager instance2 = ResDownloadCheckManager.getInstance();
                        instance2.setTemplatePreLoadDone(this.f5800b + "_" + next2.getRequestId() + "_" + next2.getRewardTemplateMode().e(), false);
                    }
                }
            }
            com.mbridge.msdk.videocommon.cache.a.a().a(this.f5800b, (List<CampaignEx>) this.z, "load_timeout", 0);
        }
    }

    public String j() {
        return this.f5800b;
    }

    public boolean l() {
        return b(false);
    }

    public boolean m() {
        List<CampaignEx> c2 = com.mbridge.msdk.videocommon.cache.a.a().c(this.f5800b, 1, this.s, this.t);
        if (c2 == null || c2.size() <= 0) {
            o0.a("test_isReay_db", "database has not can use data");
            return false;
        }
        CampaignEx campaignEx = c2.get(0);
        int a2 = com.mbridge.msdk.videocommon.cache.a.a().a(this.f5800b, 1, this.s, this.t);
        if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || c2.size() >= a2) {
            return a(c2, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt());
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void d(List<CampaignEx> list) {
        if (this.a != null && list != null && list.size() != 0) {
            j a2 = j.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.a));
            for (int i2 = 0; i2 < list.size(); i2++) {
                CampaignEx campaignEx = list.get(i2);
                if (campaignEx != null) {
                    if (!com.mbridge.msdk.util.b.a()) {
                        a(a2, campaignEx);
                    } else if (t0.c(this.a, campaignEx.getPackageName())) {
                        com.mbridge.msdk.b.a(campaignEx);
                    } else {
                        a(a2, campaignEx);
                    }
                }
            }
        }
    }

    private String e() {
        return com.mbridge.msdk.b.a();
    }

    public void c(boolean z2) {
        this.M = z2;
    }

    /* access modifiers changed from: private */
    public void c(CampaignUnit campaignUnit) {
        if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.c metricsData = campaignUnit.getMetricsData();
                if (metricsData != null) {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a("result", 1);
                    eVar.a(e4.f, Integer.valueOf(this.f));
                    eVar.a("hst", k());
                    metricsData.b((List<CampaignEx>) campaignUnit.getAds());
                    metricsData.a("2000126", eVar);
                    campaignUnit.setLocalRequestId(metricsData.o());
                    com.mbridge.msdk.reward.report.metrics.a.a().a("2000126", metricsData);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardMVVideoAdapter", e2.getMessage());
                }
            }
        }
    }

    public CopyOnWriteArrayList<CampaignEx> f() {
        return this.W;
    }

    public void b(String str) {
        this.I = str;
    }

    public boolean b(boolean z2) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        CopyOnWriteArrayList<CampaignEx> b2 = com.mbridge.msdk.videocommon.cache.a.a().b(this.f5800b, 1, this.s, this.t);
        if (b2 == null || b2.size() <= 0) {
            o0.a("RewardVideoController", "database has not can use data");
            if (z2) {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("event_name", "is_ready_cse");
                eVar.a("reason", "no effective campaign list");
                eVar.a("type", 8);
                a(cVar, eVar, (List<CampaignEx>) b2);
            }
            return false;
        }
        CampaignEx campaignEx = b2.get(0);
        cVar.h(campaignEx.getCurrentLocalRid());
        int a2 = com.mbridge.msdk.videocommon.cache.a.a().a(this.f5800b, 1, this.s, this.t);
        if (TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()) || campaignEx.getNscpt() != 1 || b2.size() >= a2) {
            boolean a3 = a((List<CampaignEx>) b2, !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl()), campaignEx.getNscpt(), z2);
            if (z2) {
                a(a3, cVar, (List<CampaignEx>) b2);
            }
            return a3;
        }
        if (z2) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar2.a("event_name", "is_ready_cltr");
            eVar2.a("reason", "nscpt error");
            eVar2.a("type", 8);
            a(cVar, eVar2, (List<CampaignEx>) b2);
        }
        return false;
    }

    public class e implements b.n {
        com.mbridge.msdk.foundation.same.report.metrics.c a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5808b;
        final /* synthetic */ CopyOnWriteArrayList c;
        final /* synthetic */ boolean d;
        final /* synthetic */ int e;

        public e(CampaignEx campaignEx, CopyOnWriteArrayList copyOnWriteArrayList, boolean z, int i) {
            this.f5808b = campaignEx;
            this.c = copyOnWriteArrayList;
            this.d = z;
            this.e = i;
            this.a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        public void a(String str, String str2, String str3, String str4) {
            o0.a("RewardMVVideoAdapter", "大模板业务，大模板下载成功");
            c.this.P = true;
            if (c.this.O && !c.this.Q && c.this.L != null) {
                synchronized (c.this.o) {
                    try {
                        if (!c.this.Q) {
                            c.this.Q = true;
                            c.this.L.post(new a(str3, str, str2));
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
            }
        }

        public void a(String str, String str2, com.mbridge.msdk.foundation.error.b bVar) {
            o0.a("RewardMVVideoAdapter", "大模板业务，大模板下载失败");
            if (this.f5808b.getRsIgnoreCheckRule() != null && this.f5808b.getRsIgnoreCheckRule().size() > 0) {
                if (this.f5808b.getRsIgnoreCheckRule().contains(3)) {
                    o0.c("RewardMVVideoAdapter", "tpl download fail but hit ignoreCheckRule");
                    return;
                } else if (this.f5808b.getCMPTEntryUrl().equals(this.f5808b.getendcard_url()) && this.f5808b.getRsIgnoreCheckRule().contains(2)) {
                    o0.c("RewardMVVideoAdapter", "endcard download fail but hit ignoreCheckRule at 3203");
                    return;
                }
            }
            c cVar = c.this;
            cVar.a(cVar.f5800b, (List<CampaignEx>) c.this.V, c.this.s, str2);
            c.this.P = false;
            if (c.this.L != null) {
                c.this.L.removeMessages(5);
            }
            if (c.this.j != null && !c.this.S) {
                c.this.S = false;
                if (bVar != null) {
                    bVar.c("errorCode: 3203 errorMessage: tpl temp resource download failed");
                }
                if (this.a == null) {
                    this.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                }
                this.a.b((List<CampaignEx>) this.c);
                this.a.a(bVar);
                c.this.j.a(c.this.V, bVar, this.a);
                o0.a("RewardMVVideoAdapter", "大模板业务，大模板下载失败 onVideoLoadFail");
            }
        }

        public class a implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5809b;
            final /* synthetic */ String c;

            public a(String str, String str2, String str3) {
                this.a = str;
                this.f5809b = str2;
                this.c = str3;
            }

            public void run() {
                b b2 = b.b();
                boolean i = c.this.A;
                Handler v = c.this.L;
                boolean j = c.this.r;
                boolean u = c.this.s;
                String str = this.a;
                String requestIdNotice = e.this.f5808b.getRequestIdNotice();
                String str2 = this.f5809b;
                String str3 = this.c;
                String cMPTEntryUrl = e.this.f5808b.getCMPTEntryUrl();
                int k = c.this.q;
                e eVar = e.this;
                CampaignEx campaignEx = eVar.f5808b;
                CopyOnWriteArrayList copyOnWriteArrayList = eVar.c;
                String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(e.this.f5808b.getCMPTEntryUrl());
                String str4 = this.c;
                b bVar = b2;
                com.mbridge.msdk.videocommon.setting.c l = c.this.l;
                C0212a aVar = r1;
                C0212a aVar2 = new C0212a();
                bVar.a(i, v, j, u, str, requestIdNotice, str2, str3, cMPTEntryUrl, k, campaignEx, copyOnWriteArrayList, h5ResAddress, str4, l, aVar, false);
            }

            /* renamed from: com.mbridge.msdk.reward.adapter.c$e$a$a  reason: collision with other inner class name */
            public class C0212a implements b.o {
                public C0212a() {
                }

                public void a(String str, String str2, String str3, String str4, String str5, a.C0258a aVar) {
                    C5436HISPj7KHQ7.OooO("模板加载成功 requestId ", str4, "HBOPTIMIZE");
                    e eVar = e.this;
                    if (c.this.a((List<CampaignEx>) eVar.c, eVar.d, eVar.e)) {
                        c cVar = c.this;
                        cVar.a(cVar.f5800b, (List<CampaignEx>) c.this.V, (List<CampaignEx>) c.this.X, c.this.s);
                        if (c.this.L != null) {
                            c.this.L.removeMessages(5);
                        }
                        if (c.this.j != null && !c.this.R) {
                            c.this.R = true;
                            e eVar2 = e.this;
                            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = eVar2.a;
                            if (cVar2 != null) {
                                cVar2.b((List<CampaignEx>) eVar2.c);
                            }
                            a a2 = c.this.j;
                            e eVar3 = e.this;
                            a2.a((List<CampaignEx>) eVar3.c, eVar3.a);
                            return;
                        }
                        return;
                    }
                    c cVar3 = c.this;
                    cVar3.a(str3, (List<CampaignEx>) cVar3.V, c.this.s, a.this.a);
                    if (c.this.L != null) {
                        c.this.L.removeMessages(5);
                    }
                    if (c.this.j != null && !c.this.S) {
                        c.this.S = false;
                        com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880008, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                        e eVar4 = e.this;
                        if (eVar4.a == null) {
                            eVar4.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        }
                        e eVar5 = e.this;
                        eVar5.a.b((List<CampaignEx>) eVar5.c);
                        e.this.a.a(a3);
                        c.this.j.a(c.this.V, a3, e.this.a);
                        o0.a("RewardMVVideoAdapter", "大模板业务，大模板预加载成功 isReady false  onVideoLoadFail");
                    }
                }

                public void a(String str, String str2, String str3, a.C0258a aVar, com.mbridge.msdk.foundation.error.b bVar) {
                    o0.a("RewardMVVideoAdapter", "大模板业务，大模板预加载失败");
                    o0.b("HBOPTIMIZE", "模板加载失败 requestId " + str2);
                    a aVar2 = a.this;
                    c cVar = c.this;
                    cVar.a(aVar2.c, (List<CampaignEx>) cVar.V, c.this.s, str2);
                    if (c.this.L != null) {
                        c.this.L.removeMessages(5);
                    }
                    if (c.this.j != null && !c.this.S) {
                        c.this.S = false;
                        e eVar = e.this;
                        if (eVar.a == null) {
                            eVar.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        }
                        e eVar2 = e.this;
                        eVar2.a.b((List<CampaignEx>) eVar2.c);
                        e.this.a.a(bVar);
                        c.this.j.a(c.this.V, bVar, e.this.a);
                        o0.a("RewardMVVideoAdapter", "大模板业务，大模板预加载失败 onVideoLoadFail");
                    }
                }
            }
        }
    }

    private void d() {
        try {
            Map<String, Long> map = com.mbridge.msdk.foundation.same.buffer.b.l;
            if (map != null && map.size() > 0) {
                com.mbridge.msdk.foundation.same.buffer.b.l.clear();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public String a(boolean z2) {
        CopyOnWriteArrayList<CampaignEx> b2;
        CampaignEx campaignEx;
        if (!z2) {
            return this.G;
        }
        if (TextUtils.isEmpty(this.H) && (b2 = com.mbridge.msdk.videocommon.download.b.getInstance().b(this.f5800b)) != null && b2.size() > 0 && (campaignEx = b2.get(0)) != null) {
            this.H = campaignEx.getRequestId();
        }
        return this.H;
    }

    public String g() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.z;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return com.mbridge.msdk.foundation.same.c.b(this.X);
        }
        return com.mbridge.msdk.foundation.same.c.b((List<CampaignEx>) this.z);
    }

    public CopyOnWriteArrayList<CampaignEx> h() {
        return this.z;
    }

    private void c() {
        try {
            com.mbridge.msdk.foundation.db.i.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(this.a)).a(this.f5800b);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public void a(int i2) {
        this.q = i2;
    }

    /* renamed from: com.mbridge.msdk.reward.adapter.c$c  reason: collision with other inner class name */
    public class C0209c implements b.h {
        com.mbridge.msdk.foundation.same.report.metrics.c a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f5801b;
        final /* synthetic */ boolean c;
        final /* synthetic */ CopyOnWriteArrayList d;
        final /* synthetic */ int e;

        /* renamed from: com.mbridge.msdk.reward.adapter.c$c$c  reason: collision with other inner class name */
        public class C0211c implements Runnable {
            final /* synthetic */ CopyOnWriteArrayList a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ com.mbridge.msdk.foundation.error.b f5804b;

            public C0211c(CopyOnWriteArrayList copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar) {
                this.a = copyOnWriteArrayList;
                this.f5804b = bVar;
            }

            public void run() {
                c cVar = c.this;
                cVar.a(cVar.f5800b, (List<CampaignEx>) this.a, c.this.s, "");
                if (c.this.L != null) {
                    c.this.L.removeMessages(5);
                }
                if (!c.this.S && c.this.j != null) {
                    c.this.S = false;
                    C0209c cVar2 = C0209c.this;
                    if (cVar2.a == null) {
                        cVar2.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                    }
                    C0209c cVar3 = C0209c.this;
                    cVar3.a.b((List<CampaignEx>) cVar3.d);
                    com.mbridge.msdk.foundation.error.b bVar = this.f5804b;
                    if (bVar != null) {
                        bVar.c("errorCode: 3201 errorMessage: campaign resource download failed");
                    }
                    C0209c.this.a.a(this.f5804b);
                    c.this.j.a(this.a, this.f5804b, C0209c.this.a);
                    o0.a("RewardMVVideoAdapter", "Campaign 下载失败：onVideoLoadFail");
                }
            }
        }

        public C0209c(CampaignEx campaignEx, boolean z, CopyOnWriteArrayList copyOnWriteArrayList, int i) {
            this.f5801b = campaignEx;
            this.c = z;
            this.d = copyOnWriteArrayList;
            this.e = i;
            this.a = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(campaignEx.getLocalRequestId());
        }

        public void a(String str, String str2, String str3, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
            c.this.O = true;
            if (!this.c) {
                Iterator<CampaignEx> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    CampaignEx next = it2.next();
                    if (next != null && next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e()) && !next.getRewardTemplateMode().e().contains(CampaignEx.KEY_IS_CMPT_ENTRY) && c.this.L != null) {
                        c.this.L.post(new a(next, str, str2, str3, copyOnWriteArrayList));
                    } else if (c.this.a((List<CampaignEx>) this.d, this.c, this.e)) {
                        c cVar = c.this;
                        cVar.a(cVar.f5800b, (List<CampaignEx>) copyOnWriteArrayList, (List<CampaignEx>) c.this.X, c.this.s);
                        if (c.this.L != null) {
                            c.this.L.removeMessages(5);
                        }
                        if (c.this.j != null && !c.this.R) {
                            c.this.R = true;
                            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = this.a;
                            if (cVar2 != null) {
                                cVar2.b((List<CampaignEx>) this.d);
                            }
                            c.this.j.a((List<CampaignEx>) this.d, this.a);
                        }
                    } else {
                        c cVar3 = c.this;
                        cVar3.a(str2, (List<CampaignEx>) cVar3.V, c.this.s, str3);
                        if (c.this.L != null) {
                            c.this.L.removeMessages(5);
                        }
                        if (c.this.j != null && !c.this.S) {
                            c.this.S = false;
                            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3503 errorMessage: have no temp but isReady false");
                            if (this.a == null) {
                                this.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            }
                            this.a.b((List<CampaignEx>) this.d);
                            this.a.a(a2);
                            c.this.j.a(this.d, a2, this.a);
                            o0.a("RewardMVVideoAdapter", "Campaign 下载成功： 非大模板，不存在播放模板,isReay false onVideoLoadFail");
                        }
                    }
                }
            } else if (c.this.P && !c.this.Q && c.this.L != null) {
                synchronized (c.this.o) {
                    try {
                        if (!c.this.Q) {
                            c.this.Q = true;
                            c.this.L.post(new b(str3, str2, copyOnWriteArrayList));
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
            }
        }

        /* renamed from: com.mbridge.msdk.reward.adapter.c$c$a */
        public class a implements Runnable {
            final /* synthetic */ CampaignEx a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5802b;
            final /* synthetic */ String c;
            final /* synthetic */ String d;
            final /* synthetic */ CopyOnWriteArrayList e;

            public a(CampaignEx campaignEx, String str, String str2, String str3, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.a = campaignEx;
                this.f5802b = str;
                this.c = str2;
                this.d = str3;
                this.e = copyOnWriteArrayList;
            }

            public void run() {
                b b2 = b.b();
                boolean i = c.this.A;
                Handler v = c.this.L;
                boolean j = c.this.r;
                boolean u = c.this.s;
                String e2 = this.a.getRewardTemplateMode().e();
                int k = c.this.q;
                C0209c cVar = C0209c.this;
                CampaignEx campaignEx = cVar.f5801b;
                CopyOnWriteArrayList copyOnWriteArrayList = cVar.d;
                String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(this.a.getRewardTemplateMode().e());
                String str = this.f5802b;
                String str2 = this.c;
                String str3 = this.d;
                String requestIdNotice = this.a.getRequestIdNotice();
                com.mbridge.msdk.videocommon.setting.c l = c.this.l;
                C0210a aVar = r6;
                C0210a aVar2 = new C0210a();
                b2.a(i, v, j, u, (WindVaneWebView) null, e2, k, campaignEx, copyOnWriteArrayList, h5ResAddress, str, str2, str3, requestIdNotice, l, aVar);
            }

            /* renamed from: com.mbridge.msdk.reward.adapter.c$c$a$a  reason: collision with other inner class name */
            public class C0210a implements b.o {
                public C0210a() {
                }

                public void a(String str, String str2, String str3, String str4, String str5, a.C0258a aVar) {
                    C0209c cVar = C0209c.this;
                    if (c.this.a((List<CampaignEx>) cVar.d, cVar.c, cVar.e)) {
                        c cVar2 = c.this;
                        String s = cVar2.f5800b;
                        a aVar2 = a.this;
                        cVar2.a(s, (List<CampaignEx>) aVar2.e, (List<CampaignEx>) c.this.X, c.this.s);
                        if (c.this.L != null) {
                            c.this.L.removeMessages(5);
                        }
                        if (c.this.j != null && !c.this.R) {
                            c.this.R = true;
                            C0209c cVar3 = C0209c.this;
                            com.mbridge.msdk.foundation.same.report.metrics.c cVar4 = cVar3.a;
                            if (cVar4 != null) {
                                cVar4.b((List<CampaignEx>) cVar3.d);
                            }
                            a a2 = c.this.j;
                            C0209c cVar5 = C0209c.this;
                            a2.a((List<CampaignEx>) cVar5.d, cVar5.a);
                            return;
                        }
                        return;
                    }
                    c cVar6 = c.this;
                    cVar6.a(str3, (List<CampaignEx>) cVar6.V, c.this.s, str4);
                    if (c.this.L != null) {
                        c.this.L.removeMessages(5);
                    }
                    if (c.this.j != null && !c.this.S) {
                        c.this.S = false;
                        com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3502 errorMessage: temp preload success but isReady false");
                        C0209c cVar7 = C0209c.this;
                        if (cVar7.a == null) {
                            cVar7.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        }
                        C0209c cVar8 = C0209c.this;
                        cVar8.a.b((List<CampaignEx>) cVar8.d);
                        C0209c.this.a.a(a3);
                        a a4 = c.this.j;
                        C0209c cVar9 = C0209c.this;
                        a4.a(cVar9.d, a3, cVar9.a);
                        o0.a("RewardMVVideoAdapter", "Campaign 下载成功： 非大模板，播放模板预加载成功,isReay false onVideoLoadFail");
                    }
                }

                public void a(String str, String str2, String str3, a.C0258a aVar, com.mbridge.msdk.foundation.error.b bVar) {
                    if (bVar != null) {
                        bVar.a("his_reason", "preload template failed is tpl :" + C0209c.this.c);
                    }
                    if (C0209c.this.f5801b.getRsIgnoreCheckRule() == null || C0209c.this.f5801b.getRsIgnoreCheckRule().size() <= 0 || !C0209c.this.f5801b.getRsIgnoreCheckRule().contains(1)) {
                        a aVar2 = a.this;
                        c cVar = c.this;
                        cVar.a(aVar2.c, (List<CampaignEx>) cVar.V, c.this.s, str2);
                        if (c.this.L != null) {
                            c.this.L.removeMessages(5);
                        }
                        if (c.this.j != null && !c.this.S) {
                            c.this.S = false;
                            C0209c cVar2 = C0209c.this;
                            if (cVar2.a == null) {
                                cVar2.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            }
                            C0209c cVar3 = C0209c.this;
                            cVar3.a.b((List<CampaignEx>) cVar3.d);
                            C0209c.this.a.a(bVar);
                            c.this.j.a(c.this.V, bVar, C0209c.this.a);
                            o0.a("RewardMVVideoAdapter", "Campaign 下载失败： 非大模板，播放模板预加载失败 onVideoLoadFail");
                            return;
                        }
                        return;
                    }
                    o0.c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                }
            }
        }

        /* renamed from: com.mbridge.msdk.reward.adapter.c$c$b */
        public class b implements Runnable {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f5803b;
            final /* synthetic */ CopyOnWriteArrayList c;

            public b(String str, String str2, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.a = str;
                this.f5803b = str2;
                this.c = copyOnWriteArrayList;
            }

            public void run() {
                b b2 = b.b();
                boolean i = c.this.A;
                Handler v = c.this.L;
                boolean j = c.this.r;
                boolean u = c.this.s;
                String str = this.a;
                String requestIdNotice = C0209c.this.f5801b.getRequestIdNotice();
                String m = c.this.c;
                String str2 = this.f5803b;
                String cMPTEntryUrl = C0209c.this.f5801b.getCMPTEntryUrl();
                int k = c.this.q;
                C0209c cVar = C0209c.this;
                CampaignEx campaignEx = cVar.f5801b;
                CopyOnWriteArrayList copyOnWriteArrayList = cVar.d;
                String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(C0209c.this.f5801b.getCMPTEntryUrl());
                String str3 = this.f5803b;
                b bVar = b2;
                com.mbridge.msdk.videocommon.setting.c l = c.this.l;
                a aVar = r1;
                a aVar2 = new a();
                bVar.a(i, v, j, u, str, requestIdNotice, m, str2, cMPTEntryUrl, k, campaignEx, copyOnWriteArrayList, h5ResAddress, str3, l, aVar, false);
            }

            /* renamed from: com.mbridge.msdk.reward.adapter.c$c$b$a */
            public class a implements b.o {
                public a() {
                }

                public void a(String str, String str2, String str3, String str4, String str5, a.C0258a aVar) {
                    C0209c cVar = C0209c.this;
                    if (c.this.a((List<CampaignEx>) cVar.d, cVar.c, cVar.e)) {
                        c cVar2 = c.this;
                        String s = cVar2.f5800b;
                        b bVar = b.this;
                        cVar2.a(s, (List<CampaignEx>) bVar.c, (List<CampaignEx>) c.this.X, c.this.s);
                        if (c.this.L != null) {
                            c.this.L.removeMessages(5);
                        }
                        if (c.this.j != null && !c.this.R) {
                            c.this.R = true;
                            C0209c cVar3 = C0209c.this;
                            com.mbridge.msdk.foundation.same.report.metrics.c cVar4 = cVar3.a;
                            if (cVar4 != null) {
                                cVar4.b((List<CampaignEx>) cVar3.d);
                            }
                            a a2 = c.this.j;
                            C0209c cVar5 = C0209c.this;
                            a2.a((List<CampaignEx>) cVar5.d, cVar5.a);
                            return;
                        }
                        return;
                    }
                    c cVar6 = c.this;
                    cVar6.a(str3, (List<CampaignEx>) cVar6.V, c.this.s, str4);
                    if (c.this.L != null) {
                        c.this.L.removeMessages(5);
                    }
                    if (c.this.j != null && !c.this.S) {
                        c.this.S = false;
                        com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880015, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false");
                        C0209c cVar7 = C0209c.this;
                        if (cVar7.a == null) {
                            cVar7.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                        }
                        C0209c cVar8 = C0209c.this;
                        cVar8.a.b((List<CampaignEx>) cVar8.d);
                        C0209c.this.a.a(a3);
                        c.this.j.a(c.this.V, a3, C0209c.this.a);
                        o0.a("RewardMVVideoAdapter", "Campaign 下载成功： 大模板预加载成功,isReady false onVideoLoadFail");
                    }
                }

                public void a(String str, String str2, String str3, a.C0258a aVar, com.mbridge.msdk.foundation.error.b bVar) {
                    if (bVar != null) {
                        bVar.a("his_reason", "errorCode: 3303 errorMessage: tpl temp preload failed");
                    }
                    if (C0209c.this.f5801b.getRsIgnoreCheckRule() == null || C0209c.this.f5801b.getRsIgnoreCheckRule().size() <= 0 || !C0209c.this.f5801b.getRsIgnoreCheckRule().contains(3)) {
                        b bVar2 = b.this;
                        c cVar = c.this;
                        cVar.a(bVar2.f5803b, (List<CampaignEx>) cVar.V, c.this.s, str2);
                        if (c.this.L != null) {
                            c.this.L.removeMessages(5);
                        }
                        if (c.this.j != null && !c.this.S) {
                            c.this.S = false;
                            C0209c cVar2 = C0209c.this;
                            if (cVar2.a == null) {
                                cVar2.a = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            }
                            C0209c cVar3 = C0209c.this;
                            cVar3.a.b((List<CampaignEx>) cVar3.d);
                            C0209c.this.a.a(bVar);
                            c.this.j.a(c.this.V, bVar, C0209c.this.a);
                            o0.a("RewardMVVideoAdapter", "Campaign 下载成功： 大模板预加载失败 onVideoLoadFail");
                            return;
                        }
                        return;
                    }
                    o0.c("RewardMVVideoAdapter", "template download fail but hit ignoreCheckRule");
                }
            }
        }

        public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, com.mbridge.msdk.foundation.error.b bVar) {
            c.this.O = false;
            if (c.this.j != null && c.this.L != null) {
                c.this.L.post(new C0211c(copyOnWriteArrayList, bVar));
            }
        }
    }

    public void a(int i2, String str) {
        this.J = i2;
        this.K = str;
    }

    public void c(List<CampaignEx> list) {
        this.X = list;
    }

    public boolean a(CampaignEx campaignEx, boolean z2, com.mbridge.msdk.foundation.error.b bVar, int i2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.foundation.cache.c cVar2;
        com.mbridge.msdk.foundation.cache.c cVar3 = new com.mbridge.msdk.foundation.cache.c();
        com.mbridge.msdk.reward.candidate.a aVar = new com.mbridge.msdk.reward.candidate.a(this.f5800b, this.r);
        boolean z3 = false;
        if (aVar.a(this.C)) {
            return false;
        }
        if (!this.T) {
            this.T = true;
            cVar3 = aVar.a(this.C, cVar, campaignEx, bVar, i2, this);
            if (cVar3 != null && cVar3.g() > com.mbridge.msdk.foundation.cache.c.i) {
                if (cVar3.c() != null && cVar3.c().size() > 0) {
                    a(cVar3.c(), true, true, true);
                } else if (cVar3.g() == com.mbridge.msdk.foundation.cache.c.k && bVar != null) {
                    bVar.a(com.mbridge.msdk.foundation.error.a.b(880038));
                    bVar.d(cVar3.e());
                }
            }
            cVar2 = cVar3;
            aVar.a(cVar, this.C, cVar2, (List<a.b>) null, (JSONObject) null, 3);
            return z3;
        }
        cVar3.d("isCandidate:false");
        cVar3.a(com.mbridge.msdk.foundation.cache.c.k);
        cVar2 = cVar3;
        z3 = true;
        aVar.a(cVar, this.C, cVar2, (List<a.b>) null, (JSONObject) null, 3);
        return z3;
    }

    public void b(String str, boolean z2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        String str2;
        boolean z3;
        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = cVar;
        try {
            if (this.a == null) {
                com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null");
                if (cVar2 != null) {
                    cVar2.a(a2);
                }
                b("errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null", cVar2);
            } else if (y0.a(this.f5800b)) {
                com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null");
                if (cVar2 != null) {
                    cVar2.a(a3);
                }
                b("errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null", cVar2);
            } else if (this.l == null) {
                com.mbridge.msdk.foundation.error.b a4 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null");
                if (cVar2 != null) {
                    cVar2.a(a4);
                }
                b("errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null", cVar2);
            } else if (!TextUtils.isEmpty(str) || System.currentTimeMillis() - this.B >= ((long) (this.l.p() * 1000))) {
                if (cVar2 != null) {
                    str2 = cVar.o();
                } else {
                    str2 = "";
                }
                com.mbridge.msdk.foundation.same.net.wrapper.e a5 = new e(this.c, this.f5800b, this.r, this.l, str2).a(this.g, this.h, this.d, i(), e(), this.u, str, z2, this.v);
                if (a5 == null) {
                    com.mbridge.msdk.foundation.error.b a6 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Load param is null");
                    if (cVar2 != null) {
                        cVar2.a(a6);
                    }
                    b("errorCode: 3507 errorMessage: data load failed, errorMsg is Load param is null", cVar2);
                    return;
                }
                if (this.J != 0) {
                    a5.a("r_index", this.J + "");
                }
                if (!TextUtils.isEmpty(this.K)) {
                    a5.a("invalid_ad_ids", this.K);
                }
                this.N = System.currentTimeMillis();
                com.mbridge.msdk.reward.request.b bVar = new com.mbridge.msdk.reward.request.b(this.a);
                b bVar2 = new b(cVar2);
                bVar2.a(str);
                bVar2.setUnitId(this.f5800b);
                bVar2.setPlacementId(this.c);
                int i2 = 94;
                bVar2.setAdType(this.r ? 287 : 94);
                bVar2.a(cVar2);
                try {
                    com.mbridge.msdk.videocommon.download.j a7 = com.mbridge.msdk.videocommon.download.j.a();
                    if (this.r) {
                        i2 = 287;
                    }
                    z3 = a7.a(i2);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        o0.b("RewardMVVideoAdapter", "isRewardVideoRefactorForCampaignRequest exception " + e2.getMessage());
                    }
                    z3 = false;
                }
                boolean z4 = z3;
                try {
                    if (com.mbridge.msdk.foundation.same.net.utils.c.b().a(a5) == null) {
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("hst", k());
                        if (this.J != 0) {
                            eVar.a("r_index", this.J + "");
                        }
                        cVar2.a("2000125", eVar);
                        com.mbridge.msdk.reward.report.metrics.a.a().a("2000125", cVar2);
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
                if (z4) {
                    bVar.getCampaign(1, str, a5, bVar2, com.mbridge.msdk.foundation.same.c.a((long) (this.f * 1000), (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
                } else {
                    bVar.choiceV3OrV5BySetting(1, a5, bVar2, str, com.mbridge.msdk.foundation.same.c.a((long) (this.f * 1000), (long) CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
                }
            } else {
                com.mbridge.msdk.foundation.error.b a8 = com.mbridge.msdk.foundation.error.a.a(880018, "errorCode: 3507 errorMessage: data load failed, errorMsg is EXCEPTION_RETURN_EMPTY");
                if (cVar2 != null) {
                    cVar2.a(a8);
                    cVar2.b(true);
                }
                b("errorCode: 3507 errorMessage: data load failed, errorMsg is EXCEPTION_RETURN_EMPTY", cVar2);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            b("Load exception", cVar2);
            n();
        }
    }

    public void a(com.mbridge.msdk.videocommon.setting.c cVar) {
        try {
            this.l = cVar;
            if (cVar != null && cVar.o() * 1000 != com.mbridge.msdk.foundation.same.a.L) {
                com.mbridge.msdk.foundation.same.a.L = this.l.o() * 1000;
            }
        } catch (Throwable th) {
            o0.b("RewardMVVideoAdapter", th.getMessage(), th);
        }
    }

    public boolean a(List<CampaignEx> list, boolean z2, int i2, boolean z3) {
        return a(list, z2, i2, false, z3);
    }

    public boolean a(List<CampaignEx> list, boolean z2, int i2) {
        return a(list, z2, i2, false, false);
    }

    public boolean a(List<CampaignEx> list, boolean z2) {
        if (list == null || list.size() <= 0) {
            o0.a("RewardVideoController", "数据为空");
        } else {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null && com.mbridge.msdk.videocommon.download.b.getInstance().a(94, this.f5800b, list)) {
                if (z2) {
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            o0.c("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        } else if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            o0.c("RewardMVVideoAdapter", "Is not check big template ENDCARD download status");
                            return true;
                        }
                    }
                    ResDownloadCheckManager instance = ResDownloadCheckManager.getInstance();
                    if (instance.checkPreLoadState(this.f5800b + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        o0.a("RewardVideoController", "大模板业务，开始检查大模板预加载情况，大模板预加载成功");
                        return true;
                    }
                } else if (campaignEx.isDynamicView()) {
                    return true;
                } else {
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        o0.c("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    } else if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        o0.a("RewardVideoController", "非大模板 没有 template");
                        return true;
                    } else {
                        ResDownloadCheckManager instance2 = ResDownloadCheckManager.getInstance();
                        if (instance2.checkPreLoadState(this.f5800b + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e())) {
                            o0.a("RewardVideoController", "非大模板业务，存在播放模板，播放模板预加载成功");
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean a(List<CampaignEx> list, boolean z2, int i2, boolean z3, boolean z4) {
        List<CampaignEx> list2;
        List<CampaignEx> list3 = list;
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        if (list3 == null || list.size() <= 0) {
            list2 = list3;
            eVar.a("event_name", "is_ready_crwtpl_empty");
            eVar.a("reason", "campaign list is empty error");
            eVar.a("type", 8);
        } else {
            CampaignEx campaignEx = list3.get(0);
            cVar.h(campaignEx.getCurrentLocalRid());
            String str = "event_name";
            String str2 = "reason";
            boolean a2 = com.mbridge.msdk.videocommon.download.b.getInstance().a(94, this.f5800b, this.s, list.size(), z2, i2, list, z3, eVar);
            eVar.a(str, "is_ready_crwtpl_" + a2);
            if (a2) {
                if (!z2) {
                    list2 = list;
                    String str3 = str2;
                    if (campaignEx.isDynamicView()) {
                        return true;
                    }
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(1)) {
                        o0.c("RewardMVVideoAdapter", "Is not check template download status");
                        return true;
                    } else if (campaignEx.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignEx.getRewardTemplateMode().e())) {
                        return true;
                    } else {
                        String str4 = this.f5800b + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e();
                        if (z4) {
                            ResDownloadCheckManager.getInstance().setTemplatePreLoadDone(str4, true);
                        }
                        if (ResDownloadCheckManager.getInstance().checkPreLoadState(str4)) {
                            return true;
                        }
                        if (z4) {
                            eVar.a(str, "is_ready_crwtpl_" + a2);
                            eVar.a(str3, "h5 template checkPreLoadState error");
                            eVar.a("type", 5);
                            a(cVar, eVar, list2);
                        }
                    }
                } else if (campaignEx.isDynamicView()) {
                    return true;
                } else {
                    if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0) {
                        if (campaignEx.getRsIgnoreCheckRule().contains(3)) {
                            o0.c("RewardMVVideoAdapter", "Is not check big template download status");
                            return true;
                        } else if (campaignEx.getCMPTEntryUrl().equals(campaignEx.getendcard_url()) && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                            o0.c("RewardMVVideoAdapter", "Is not check big template of ENDCARD download status");
                            return true;
                        }
                    }
                    if (ResDownloadCheckManager.getInstance().checkPreLoadState(this.f5800b + "_" + campaignEx.getRequestId() + "_" + campaignEx.getCMPTEntryUrl())) {
                        return true;
                    }
                    if (z4) {
                        eVar.a(str, "is_ready_crwtpl_" + a2);
                        eVar.a(str2, "h5 big template checkPreLoadState error");
                        eVar.a("type", 5);
                        list2 = list;
                        a(cVar, eVar, list2);
                    }
                }
            }
            list2 = list;
        }
        a(cVar, eVar, list2);
        return false;
    }

    private void b(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.L != null) {
            Message obtain = Message.obtain();
            obtain.what = 18;
            if (cVar != null) {
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", cVar.o());
                obtain.setData(bundle);
            }
            this.L.sendMessage(obtain);
        }
    }

    /* access modifiers changed from: private */
    public void b(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.L != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message obtain = Message.obtain();
            obtain.what = 4;
            obtain.obj = str;
            if (cVar != null) {
                cVar.b(true);
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", cVar.o());
                obtain.setData(bundle);
            }
            if (str.contains("exception")) {
                this.L.sendMessageAtFrontOfQueue(obtain);
            } else {
                this.L.sendMessage(obtain);
            }
        }
    }

    public void a(com.mbridge.msdk.video.bt.module.orglistener.h hVar, String str, String str2, int i2, String str3, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        try {
            this.i = hVar;
            if (this.a != null) {
                if (!y0.a(this.f5800b)) {
                    Intent intent = new Intent(this.a, MBRewardVideoActivity.class);
                    intent.putExtra(MBRewardVideoActivity.INTENT_UNITID, this.f5800b);
                    intent.putExtra(MBridgeConstans.PLACEMENT_ID, this.c);
                    intent.putExtra(MBRewardVideoActivity.INTENT_REWARD, str);
                    intent.putExtra(MBRewardVideoActivity.INTENT_MUTE, i2);
                    intent.putExtra(MBRewardVideoActivity.INTENT_ISIV, this.r);
                    intent.putExtra(MBRewardVideoActivity.INTENT_ISBID, this.s);
                    intent.putExtra(MBRewardVideoActivity.INTENT_EXTRADATA, str3);
                    CopyOnWriteArrayList<CampaignEx> b2 = com.mbridge.msdk.videocommon.download.b.getInstance().b(this.f5800b);
                    boolean z2 = false;
                    if (b2 == null || b2.size() <= 0) {
                        com.mbridge.msdk.video.bt.module.orglistener.h hVar2 = this.i;
                        if (hVar2 != null) {
                            hVar2.a(cVar, "load failed");
                            return;
                        }
                    } else {
                        CampaignEx campaignEx = b2.get(0);
                        if (b2.size() == 1 && !com.mbridge.msdk.foundation.same.c.a(this.a, campaignEx) && campaignEx.getFilterAdsShowCallState() == 1) {
                            com.mbridge.msdk.videocommon.cache.a.a().b(this.f5800b, campaignEx);
                            com.mbridge.msdk.video.bt.module.orglistener.h hVar3 = this.i;
                            if (hVar3 != null) {
                                hVar3.a(cVar, "show_campaign_filtered");
                                return;
                            }
                        }
                        if (campaignEx != null) {
                            this.H = campaignEx.getRequestId();
                        }
                        if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl())) {
                            z2 = true;
                        }
                        a();
                    }
                    intent.putExtra(MBRewardVideoActivity.INTENT_ISBIG_OFFER, z2);
                    if (this.r) {
                        intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_MODETYPE, this.v);
                        intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUETYPE, this.w);
                        intent.putExtra(MBRewardVideoActivity.INTENT_IVREWARD_VALUE, this.x);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        intent.putExtra(MBRewardVideoActivity.INTENT_USERID, str2);
                    }
                    RewardUnitCacheManager.getInstance().add(this.c, this.f5800b, this.l);
                    try {
                        if (com.mbridge.msdk.foundation.controller.c.m() == null || com.mbridge.msdk.foundation.controller.c.m().f() == null) {
                            if (!(com.mbridge.msdk.foundation.controller.c.m() == null || com.mbridge.msdk.foundation.controller.c.m().d() == null || !(com.mbridge.msdk.foundation.controller.c.m().d() instanceof Activity))) {
                                ((Activity) com.mbridge.msdk.foundation.controller.c.m().d()).startActivity(intent);
                                return;
                            }
                            intent.addFlags(268435456);
                            this.a.startActivity(intent);
                            return;
                        }
                        ((Activity) com.mbridge.msdk.foundation.controller.c.m().f()).startActivity(intent);
                        return;
                    } catch (Throwable th) {
                        o0.b("RewardMVVideoAdapter", th.getMessage());
                    }
                }
            }
            com.mbridge.msdk.video.bt.module.orglistener.h hVar4 = this.i;
            if (hVar4 != null) {
                hVar4.a(cVar, "context or unitid is null");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            com.mbridge.msdk.video.bt.module.orglistener.h hVar5 = this.i;
            if (hVar5 != null) {
                hVar5.a(cVar, "show failed, exception is " + e2.getMessage());
            }
        }
    }

    private void b() {
        if (com.mbridge.msdk.videocommon.cache.a.a() != null) {
            try {
                com.mbridge.msdk.setting.g d2 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (d2 == null) {
                    d2 = com.mbridge.msdk.setting.h.b().a();
                }
                com.mbridge.msdk.videocommon.cache.a.a().a(d2.a0() * 1000, this.f5800b);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0225, code lost:
        if (com.mbridge.msdk.MBridgeConstans.DEBUG == false) goto L_0x023d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0234, code lost:
        if (com.mbridge.msdk.MBridgeConstans.DEBUG == false) goto L_0x023d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0236, code lost:
        com.mbridge.msdk.foundation.tools.o0.b("RewardMVVideoAdapter", r15.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01ba, code lost:
        if (com.mbridge.msdk.foundation.tools.y0.a(r15.getVideoUrlEncode()) != false) goto L_0x01bc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x022d A[SYNTHETIC, Splitter:B:130:0x022d] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0241 A[SYNTHETIC, Splitter:B:139:0x0241] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0164 A[SYNTHETIC, Splitter:B:77:0x0164] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x018b A[Catch:{ Exception -> 0x0026 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.reward.adapter.d b(com.mbridge.msdk.foundation.entity.CampaignUnit r15) {
        /*
            r14 = this;
            java.lang.String r0 = "RewardMVVideoAdapter"
            java.lang.String r1 = "m_download_end"
            java.util.concurrent.CopyOnWriteArrayList r2 = new java.util.concurrent.CopyOnWriteArrayList
            r2.<init>()
            com.mbridge.msdk.reward.adapter.d r3 = new com.mbridge.msdk.reward.adapter.d
            r3.<init>()
            r3.a((java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>) r2)
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r4 == 0) goto L_0x001a
            boolean r4 = com.mbridge.msdk.util.e.a
            if (r4 == 0) goto L_0x001a
            return r3
        L_0x001a:
            r4 = 0
            com.mbridge.msdk.videocommon.setting.c r5 = r14.l     // Catch:{ Exception -> 0x0026 }
            if (r5 == 0) goto L_0x0029
            r5.b()     // Catch:{ Exception -> 0x0026 }
            goto L_0x0029
        L_0x0023:
            r15 = move-exception
            goto L_0x023e
        L_0x0026:
            r15 = move-exception
            goto L_0x0228
        L_0x0029:
            if (r15 == 0) goto L_0x021c
            java.util.ArrayList r5 = r15.getAds()     // Catch:{ Exception -> 0x0026 }
            if (r5 == 0) goto L_0x021c
            java.util.ArrayList r5 = r15.getAds()     // Catch:{ Exception -> 0x0026 }
            int r5 = r5.size()     // Catch:{ Exception -> 0x0026 }
            if (r5 <= 0) goto L_0x021c
            java.util.ArrayList r5 = r15.getAds()     // Catch:{ Exception -> 0x0026 }
            r14.V = r5     // Catch:{ Exception -> 0x0026 }
            java.util.ArrayList r6 = r15.getAds()     // Catch:{ Exception -> 0x0026 }
            r7 = 0
            if (r6 == 0) goto L_0x0080
            java.util.ArrayList r6 = r15.getAds()     // Catch:{ Exception -> 0x0026 }
            int r6 = r6.size()     // Catch:{ Exception -> 0x0026 }
            if (r6 <= 0) goto L_0x0080
            java.util.ArrayList r6 = r15.getAds()     // Catch:{ Exception -> 0x0026 }
            r8 = r7
        L_0x0057:
            int r9 = r6.size()     // Catch:{ Exception -> 0x0026 }
            if (r8 >= r9) goto L_0x006e
            java.lang.Object r9 = r6.get(r8)     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = (com.mbridge.msdk.foundation.entity.CampaignEx) r9     // Catch:{ Exception -> 0x0026 }
            java.lang.String r10 = r14.f5800b     // Catch:{ Exception -> 0x0026 }
            r9.setCampaignUnitId(r10)     // Catch:{ Exception -> 0x0026 }
            r6.set(r8, r9)     // Catch:{ Exception -> 0x0026 }
            int r8 = r8 + 1
            goto L_0x0057
        L_0x006e:
            com.mbridge.msdk.foundation.same.report.metrics.c r8 = r15.getMetricsData()     // Catch:{ Exception -> 0x0026 }
            if (r8 != 0) goto L_0x007c
            com.mbridge.msdk.foundation.same.report.metrics.c r8 = new com.mbridge.msdk.foundation.same.report.metrics.c     // Catch:{ Exception -> 0x0026 }
            r8.<init>()     // Catch:{ Exception -> 0x0026 }
            r15.setMetricsData(r8)     // Catch:{ Exception -> 0x0026 }
        L_0x007c:
            r8.b((java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx>) r6)     // Catch:{ Exception -> 0x0026 }
            goto L_0x0081
        L_0x0080:
            r8 = r4
        L_0x0081:
            int r15 = r5.size()     // Catch:{ Exception -> 0x0026 }
            if (r7 >= r15) goto L_0x021c
            r15 = 2147483647(0x7fffffff, float:NaN)
            if (r7 >= r15) goto L_0x021c
            java.lang.Object r15 = r5.get(r7)     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.foundation.entity.CampaignEx r15 = (com.mbridge.msdk.foundation.entity.CampaignEx) r15     // Catch:{ Exception -> 0x0026 }
            boolean r6 = r15.isMraid()     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x018f
            java.lang.String r6 = r15.getMraid()     // Catch:{ Exception -> 0x0026 }
            java.lang.String r6 = r6.trim()     // Catch:{ Exception -> 0x0026 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x0026 }
            if (r6 != 0) goto L_0x0218
            int r6 = r15.getAdType()     // Catch:{ Exception -> 0x0026 }
            r9 = 287(0x11f, float:4.02E-43)
            java.lang.String r10 = ""
            if (r6 != r9) goto L_0x00b3
            java.lang.String r6 = "3"
            goto L_0x00ca
        L_0x00b3:
            int r6 = r15.getAdType()     // Catch:{ Exception -> 0x0026 }
            r9 = 94
            if (r6 != r9) goto L_0x00be
            java.lang.String r6 = "1"
            goto L_0x00ca
        L_0x00be:
            int r6 = r15.getAdType()     // Catch:{ Exception -> 0x0026 }
            r9 = 42
            if (r6 != r9) goto L_0x00c9
            java.lang.String r6 = "2"
            goto L_0x00ca
        L_0x00c9:
            r6 = r10
        L_0x00ca:
            java.lang.String r9 = "m_download_start"
            java.lang.String r11 = r14.f5800b     // Catch:{ Exception -> 0x00f1 }
            com.mbridge.msdk.foundation.same.report.g.a(r9, r15, r10, r11, r6)     // Catch:{ Exception -> 0x00f1 }
            com.mbridge.msdk.foundation.same.directory.c r9 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_HTML     // Catch:{ Exception -> 0x00f1 }
            java.lang.String r9 = com.mbridge.msdk.foundation.same.directory.e.b(r9)     // Catch:{ Exception -> 0x00f1 }
            java.lang.String r11 = r15.getMraid()     // Catch:{ Exception -> 0x00f1 }
            java.lang.String r11 = com.mbridge.msdk.foundation.tools.SameMD5.getMD5(r11)     // Catch:{ Exception -> 0x00f1 }
            boolean r12 = android.text.TextUtils.isEmpty(r11)     // Catch:{ Exception -> 0x00f1 }
            if (r12 == 0) goto L_0x00f3
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00f1 }
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch:{ Exception -> 0x00f1 }
            goto L_0x00f3
        L_0x00ee:
            r15 = move-exception
            goto L_0x0189
        L_0x00f1:
            r9 = move-exception
            goto L_0x0153
        L_0x00f3:
            java.lang.String r12 = ".html"
            java.lang.String r11 = r11.concat(r12)     // Catch:{ Exception -> 0x00f1 }
            java.io.File r12 = new java.io.File     // Catch:{ Exception -> 0x00f1 }
            r12.<init>(r9, r11)     // Catch:{ Exception -> 0x00f1 }
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00f1 }
            r9.<init>(r12)     // Catch:{ Exception -> 0x00f1 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            r4.<init>()     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            java.lang.String r11 = "<script>"
            r4.append(r11)     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            com.mbridge.msdk.setting.util.a r11 = com.mbridge.msdk.setting.util.a.a()     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            java.lang.String r11 = r11.b()     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            r4.append(r11)     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            java.lang.String r11 = "</script>"
            r4.append(r11)     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            java.lang.String r11 = r15.getMraid()     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            r4.append(r11)     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            byte[] r4 = r4.getBytes()     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            r9.write(r4)     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            r9.flush()     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            java.lang.String r4 = r12.getAbsolutePath()     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            r15.setMraid(r4)     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            java.lang.String r4 = r14.f5800b     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            com.mbridge.msdk.foundation.same.report.g.a(r1, r15, r10, r4, r6)     // Catch:{ Exception -> 0x014c, all -> 0x014a }
            r9.close()     // Catch:{ Exception -> 0x0146, all -> 0x0143 }
            r4 = r9
            goto L_0x0167
        L_0x0143:
            r15 = move-exception
            goto L_0x023f
        L_0x0146:
            r15 = move-exception
            r4 = r9
            goto L_0x0228
        L_0x014a:
            r15 = move-exception
            goto L_0x014e
        L_0x014c:
            r4 = move-exception
            goto L_0x0150
        L_0x014e:
            r4 = r9
            goto L_0x0189
        L_0x0150:
            r13 = r9
            r9 = r4
            r4 = r13
        L_0x0153:
            r9.printStackTrace()     // Catch:{ all -> 0x00ee }
            r15.setMraid(r10)     // Catch:{ all -> 0x00ee }
            java.lang.String r9 = r9.getMessage()     // Catch:{ all -> 0x00ee }
            java.lang.String r10 = r14.f5800b     // Catch:{ all -> 0x00ee }
            com.mbridge.msdk.foundation.same.report.g.a(r1, r15, r9, r10, r6)     // Catch:{ all -> 0x00ee }
            if (r4 == 0) goto L_0x0167
            r4.close()     // Catch:{ Exception -> 0x0026 }
        L_0x0167:
            java.io.File r6 = new java.io.File     // Catch:{ Exception -> 0x0026 }
            java.lang.String r9 = r15.getMraid()     // Catch:{ Exception -> 0x0026 }
            r6.<init>(r9)     // Catch:{ Exception -> 0x0026 }
            boolean r9 = r6.exists()     // Catch:{ Exception -> 0x0026 }
            if (r9 == 0) goto L_0x0182
            boolean r9 = r6.isFile()     // Catch:{ Exception -> 0x0026 }
            if (r9 == 0) goto L_0x0182
            boolean r6 = r6.canRead()     // Catch:{ Exception -> 0x0026 }
            if (r6 != 0) goto L_0x018f
        L_0x0182:
            java.lang.String r15 = "mraid resource write fail"
            r14.b((java.lang.String) r15, (com.mbridge.msdk.foundation.same.report.metrics.c) r8)     // Catch:{ Exception -> 0x0026 }
            goto L_0x0218
        L_0x0189:
            if (r4 == 0) goto L_0x018e
            r4.close()     // Catch:{ Exception -> 0x0026 }
        L_0x018e:
            throw r15     // Catch:{ Exception -> 0x0026 }
        L_0x018f:
            int r6 = r15.getOfferType()     // Catch:{ Exception -> 0x0026 }
            r9 = 99
            if (r6 == r9) goto L_0x0218
            boolean r6 = r14.b((com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x01b2
            java.lang.String r6 = r15.getendcard_url()     // Catch:{ Exception -> 0x0026 }
            boolean r6 = com.mbridge.msdk.foundation.tools.y0.a(r6)     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x01c1
            java.lang.String r6 = r15.getMraid()     // Catch:{ Exception -> 0x0026 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x01c1
            goto L_0x01bc
        L_0x01b2:
            java.lang.String r6 = r15.getVideoUrlEncode()     // Catch:{ Exception -> 0x0026 }
            boolean r6 = com.mbridge.msdk.foundation.tools.y0.a(r6)     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x01c1
        L_0x01bc:
            java.lang.String r15 = "No video campaign"
            r14.U = r15     // Catch:{ Exception -> 0x0026 }
            goto L_0x0218
        L_0x01c1:
            boolean r6 = com.mbridge.msdk.util.b.a()     // Catch:{ Exception -> 0x0026 }
            r9 = 1
            if (r6 == 0) goto L_0x01e0
            boolean r6 = com.mbridge.msdk.foundation.tools.t0.c((com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x01e0
            android.content.Context r6 = r14.a     // Catch:{ Exception -> 0x0026 }
            java.lang.String r10 = r15.getPackageName()     // Catch:{ Exception -> 0x0026 }
            boolean r6 = com.mbridge.msdk.foundation.tools.t0.c((android.content.Context) r6, (java.lang.String) r10)     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x01dc
            r6 = r9
            goto L_0x01dd
        L_0x01dc:
            r6 = 2
        L_0x01dd:
            r15.setRtinsType(r6)     // Catch:{ Exception -> 0x0026 }
        L_0x01e0:
            android.content.Context r6 = r14.a     // Catch:{ Exception -> 0x0026 }
            boolean r6 = com.mbridge.msdk.foundation.same.c.a((android.content.Context) r6, (com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x01ec
            r2.add(r15)     // Catch:{ Exception -> 0x0026 }
            goto L_0x0215
        L_0x01ec:
            r3.a((boolean) r9)     // Catch:{ Exception -> 0x0026 }
            int r6 = r5.size()     // Catch:{ Exception -> 0x0026 }
            if (r6 != r9) goto L_0x020a
            int r6 = r15.getFilterCallBackState()     // Catch:{ Exception -> 0x0026 }
            if (r6 != r9) goto L_0x020a
            r3.a((com.mbridge.msdk.foundation.entity.CampaignEx) r15)     // Catch:{ Exception -> 0x0026 }
            java.util.concurrent.CopyOnWriteArrayList r6 = new java.util.concurrent.CopyOnWriteArrayList     // Catch:{ Exception -> 0x0026 }
            r6.<init>()     // Catch:{ Exception -> 0x0026 }
            r6.add(r15)     // Catch:{ Exception -> 0x0026 }
            r3.a((java.util.concurrent.CopyOnWriteArrayList<com.mbridge.msdk.foundation.entity.CampaignEx>) r6)     // Catch:{ Exception -> 0x0026 }
            goto L_0x0215
        L_0x020a:
            java.lang.String r6 = r14.f5800b     // Catch:{ Exception -> 0x0026 }
            int r9 = com.mbridge.msdk.foundation.same.a.x     // Catch:{ Exception -> 0x0026 }
            com.mbridge.msdk.foundation.tools.t0.a((java.lang.String) r6, (com.mbridge.msdk.foundation.entity.CampaignEx) r15, (int) r9)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r6 = "APP ALREADY INSTALLED"
            r14.U = r6     // Catch:{ Exception -> 0x0026 }
        L_0x0215:
            r14.a((com.mbridge.msdk.foundation.entity.CampaignEx) r15, (com.mbridge.msdk.foundation.same.report.metrics.c) r8)     // Catch:{ Exception -> 0x0026 }
        L_0x0218:
            int r7 = r7 + 1
            goto L_0x0081
        L_0x021c:
            if (r4 == 0) goto L_0x023d
            r4.close()     // Catch:{ IOException -> 0x0222 }
            goto L_0x023d
        L_0x0222:
            r15 = move-exception
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L_0x023d
            goto L_0x0236
        L_0x0228:
            r15.printStackTrace()     // Catch:{ all -> 0x0023 }
            if (r4 == 0) goto L_0x023d
            r4.close()     // Catch:{ IOException -> 0x0231 }
            goto L_0x023d
        L_0x0231:
            r15 = move-exception
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r1 == 0) goto L_0x023d
        L_0x0236:
            java.lang.String r15 = r15.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r0, r15)
        L_0x023d:
            return r3
        L_0x023e:
            r9 = r4
        L_0x023f:
            if (r9 == 0) goto L_0x0251
            r9.close()     // Catch:{ IOException -> 0x0245 }
            goto L_0x0251
        L_0x0245:
            r1 = move-exception
            boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r2 == 0) goto L_0x0251
            java.lang.String r1 = r1.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r0, r1)
        L_0x0251:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.b(com.mbridge.msdk.foundation.entity.CampaignUnit):com.mbridge.msdk.reward.adapter.d");
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0080 A[Catch:{ Exception -> 0x0042 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a() {
        /*
            r4 = this;
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()
            android.content.Context r0 = r0.d()
            com.mbridge.msdk.foundation.db.b r0 = com.mbridge.msdk.foundation.db.b.a((android.content.Context) r0)
            java.lang.String r1 = r4.f5800b
            java.lang.String r2 = r4.H
            java.util.List r0 = r0.a((java.lang.String) r1, (java.lang.String) r2)
            if (r0 == 0) goto L_0x00a7
            int r1 = r0.size()
            java.lang.String r2 = r4.f5800b
            java.lang.String r2 = com.mbridge.msdk.foundation.same.buffer.b.d(r2)
            if (r1 != 0) goto L_0x0023
            return
        L_0x0023:
            r3 = 1
            if (r1 != r3) goto L_0x0044
            r1 = 0
            java.lang.Object r3 = r0.get(r1)     // Catch:{ Exception -> 0x0042 }
            if (r3 == 0) goto L_0x006f
            java.lang.Object r3 = r0.get(r1)     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.foundation.entity.d r3 = (com.mbridge.msdk.foundation.entity.d) r3     // Catch:{ Exception -> 0x0042 }
            java.lang.String r3 = r3.d()     // Catch:{ Exception -> 0x0042 }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.foundation.entity.d r0 = (com.mbridge.msdk.foundation.entity.d) r0     // Catch:{ Exception -> 0x0042 }
            java.lang.String r0 = r0.b()     // Catch:{ Exception -> 0x0042 }
            goto L_0x0072
        L_0x0042:
            r0 = move-exception
            goto L_0x009e
        L_0x0044:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch:{ Exception -> 0x0042 }
            if (r1 != 0) goto L_0x006f
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x0042 }
        L_0x004e:
            boolean r1 = r0.hasNext()     // Catch:{ Exception -> 0x0042 }
            if (r1 == 0) goto L_0x006f
            java.lang.Object r1 = r0.next()     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.foundation.entity.d r1 = (com.mbridge.msdk.foundation.entity.d) r1     // Catch:{ Exception -> 0x0042 }
            if (r1 == 0) goto L_0x004e
            java.lang.String r3 = r1.a()     // Catch:{ Exception -> 0x0042 }
            boolean r3 = r2.equals(r3)     // Catch:{ Exception -> 0x0042 }
            if (r3 == 0) goto L_0x004e
            java.lang.String r3 = r1.d()     // Catch:{ Exception -> 0x0042 }
            java.lang.String r0 = r1.b()     // Catch:{ Exception -> 0x0042 }
            goto L_0x0072
        L_0x006f:
            java.lang.String r0 = ""
            r3 = r0
        L_0x0072:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0042 }
            if (r1 != 0) goto L_0x00a7
            java.lang.String r1 = r4.H     // Catch:{ Exception -> 0x0042 }
            boolean r1 = r3.equals(r1)     // Catch:{ Exception -> 0x0042 }
            if (r1 == 0) goto L_0x00a7
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0042 }
            android.content.Context r1 = r1.d()     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.foundation.db.b r1 = com.mbridge.msdk.foundation.db.b.a((android.content.Context) r1)     // Catch:{ Exception -> 0x0042 }
            java.lang.String r3 = r4.f5800b     // Catch:{ Exception -> 0x0042 }
            r1.b(r2, r3)     // Catch:{ Exception -> 0x0042 }
            java.lang.String r1 = r4.f5800b     // Catch:{ Exception -> 0x0042 }
            java.lang.String r2 = r4.H     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.foundation.same.buffer.b.a((java.lang.String) r1, (java.lang.String) r2, (java.lang.String) r0)     // Catch:{ Exception -> 0x0042 }
            java.lang.String r0 = r4.f5800b     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.foundation.same.buffer.b.e(r0)     // Catch:{ Exception -> 0x0042 }
            goto L_0x00a7
        L_0x009e:
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = "RewardMVVideoAdapter"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r1, (java.lang.String) r0)
        L_0x00a7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a():void");
    }

    public void a(int i2, int i3, boolean z2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        a(i2, i3, z2, "", this.A, cVar);
    }

    public void a(int i2, int i3, boolean z2, String str, boolean z3, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        CampaignEx campaignEx;
        this.e = i2;
        this.f = i3;
        this.g = z2;
        this.C = str;
        this.A = z3;
        boolean z4 = false;
        this.T = false;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.z;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0 && (campaignEx = this.z.get(0)) != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
            this.z.clear();
        }
        List<CampaignEx> list = this.V;
        if (list != null) {
            list.clear();
        }
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.W;
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.clear();
        }
        this.O = false;
        this.P = false;
        synchronized (this.o) {
            try {
                if (this.Q) {
                    this.Q = false;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.S = false;
        this.R = false;
        try {
            z4 = com.mbridge.msdk.mbsignalcommon.webEnvCheck.a.b(this.a);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardMVVideoAdapter", e2.getMessage());
            }
        }
        if (!z4) {
            com.mbridge.msdk.foundation.error.b a2 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is WebView is not available");
            if (cVar != null) {
                cVar.a(a2);
            }
            b("errorCode: 3507 errorMessage: data load failed, errorMsg is WebView is not available", cVar);
        } else if (this.a == null) {
            com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null");
            if (cVar != null) {
                cVar.a(a3);
            }
            b("errorCode: 3507 errorMessage: data load failed, errorMsg is Context is null", cVar);
        } else if (y0.a(this.f5800b)) {
            com.mbridge.msdk.foundation.error.b a4 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null");
            if (cVar != null) {
                cVar.a(a4);
            }
            b("errorCode: 3507 errorMessage: data load failed, errorMsg is UnitId is null", cVar);
        } else if (this.l == null) {
            com.mbridge.msdk.foundation.error.b a5 = com.mbridge.msdk.foundation.error.a.a(880001, "errorCode: 3507 errorMessage: data load failed, errorMsg is RewardUnitSetting is null");
            if (cVar != null) {
                cVar.a(a5);
            }
            b("RewardUnitSetting is null", cVar);
        } else {
            d();
            c();
            o0.c("RewardMVVideoAdapter", "load 开始清除过期数据");
            b();
            a(str, z3, cVar);
        }
    }

    private void b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.d += list.size();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        com.mbridge.msdk.videocommon.setting.c cVar = this.l;
        if (cVar == null || this.d > cVar.r()) {
            this.d = 0;
        }
        if (y0.b(this.f5800b)) {
            com.mbridge.msdk.reward.controller.a.a(this.f5800b, this.d);
        }
    }

    private boolean b(CampaignEx campaignEx) {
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
            th.printStackTrace();
            return false;
        }
    }

    /* access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, int i2) {
        Object a2;
        if (cVar != null) {
            try {
                if (!cVar.A()) {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    if (!(i2 == 3 || i2 == 880023 || i2 == 880041)) {
                        switch (i2) {
                            case 10:
                            case 11:
                            case 12:
                                break;
                            default:
                                eVar.a("result", "1");
                                break;
                        }
                    }
                    eVar.a("result", "2");
                    eVar.a(e4.f, this.f + "");
                    com.mbridge.msdk.foundation.error.b p2 = cVar.p();
                    if (!(p2 == null || (a2 = p2.a((Object) "campaign_request_error")) == null || !(a2 instanceof com.mbridge.msdk.foundation.same.net.exception.a))) {
                        if (((com.mbridge.msdk.foundation.same.net.exception.a) a2).c != null) {
                            eVar.a("code", Integer.valueOf(((com.mbridge.msdk.foundation.same.net.exception.a) a2).c.d));
                        } else {
                            eVar.a("code", Integer.valueOf(p2.b()));
                        }
                        eVar.a("reason", p2.g());
                        eVar.a("err_desc", p2.d());
                        cVar.a((com.mbridge.msdk.foundation.error.b) null);
                    }
                    eVar.a("hst", k());
                    eVar.a("126_exclude", 1);
                    cVar.a("2000126", eVar);
                    com.mbridge.msdk.reward.report.metrics.a.a().a("2000126", cVar);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.L != null) {
            Message obtain = Message.obtain();
            obtain.what = 3;
            if (cVar != null) {
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", cVar.o());
                obtain.setData(bundle);
            }
            this.L.sendMessage(obtain);
        }
    }

    /* access modifiers changed from: private */
    public void a(int i2, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.L != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message obtain = Message.obtain();
            obtain.what = 4;
            obtain.obj = str;
            obtain.arg1 = i2;
            if (cVar != null) {
                cVar.b(true);
                Bundle bundle = new Bundle();
                bundle.putString("metrics_data_lrid", cVar.o());
                obtain.setData(bundle);
            }
            if (str.contains("exception")) {
                this.L.sendMessageAtFrontOfQueue(obtain);
            } else {
                this.L.sendMessage(obtain);
            }
        }
    }

    private void a(j jVar, CampaignEx campaignEx) {
        if (jVar != null && !jVar.a(campaignEx.getId())) {
            com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
            gVar.a(campaignEx.getId());
            gVar.b(campaignEx.getFca());
            gVar.c(campaignEx.getFcb());
            gVar.a(0);
            gVar.d(0);
            gVar.a(System.currentTimeMillis());
            jVar.b(gVar);
        }
    }

    private void a(String str, String str2, List<CampaignEx> list) {
        if (com.mbridge.msdk.videocommon.cache.a.a() != null) {
            com.mbridge.msdk.videocommon.cache.a.a().a(str, str2, list);
        }
    }

    public void a(a aVar) {
        this.j = aVar;
    }

    public void a(a.j jVar) {
        this.k = jVar;
    }

    /* access modifiers changed from: private */
    public d a(CampaignUnit campaignUnit) {
        boolean z2;
        this.y = campaignUnit;
        d b2 = b(campaignUnit);
        new com.mbridge.msdk.reward.candidate.a(this.f5800b, this.r).a((List<CampaignEx>) b2.b(), this.C, this, this.f5800b);
        CopyOnWriteArrayList<CampaignEx> b3 = b2.b();
        if (b2.e()) {
            if (b2.d() == 0) {
                b3.clear();
            } else if (b2.a()) {
                b(campaignUnit.getMetricsData());
            }
            if (b2.c() == 0) {
                z2 = false;
                a(b3, true, false, z2);
                return b2;
            }
        }
        z2 = true;
        a(b3, true, false, z2);
        return b2;
    }

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, boolean z2, boolean z3, boolean z4) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar;
        if (z3) {
            try {
                this.V = copyOnWriteArrayList;
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
                this.W = copyOnWriteArrayList2;
                cVar = a((List<CampaignEx>) copyOnWriteArrayList2);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("RewardMVVideoAdapter", e2.getMessage());
                }
                cVar = null;
            }
        } else {
            cVar = this.y.getMetricsData();
        }
        a(this.y, (List<CampaignEx>) copyOnWriteArrayList);
        int i2 = 880021;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            o0.c("RewardMVVideoAdapter", "onload load fail, callback campaign have not video");
            if (TextUtils.isEmpty(this.U)) {
                this.U = "APP ALREADY INSTALLED";
            }
            if (!this.U.contains("INSTALL")) {
                i2 = 880003;
            }
            a(i2, this.U, cVar);
            return;
        }
        o0.c("RewardMVVideoAdapter", "onload load success size:" + copyOnWriteArrayList.size());
        if (z2) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            if (z3) {
                eVar.a("cache", 1);
            } else {
                eVar.a("cache", 2);
            }
            if (cVar != null) {
                cVar.a("2000127", eVar);
                cVar.a("2000048", eVar);
            }
            a(cVar);
        }
        List<CampaignEx> b2 = com.mbridge.msdk.videocommon.cache.a.a().b(this.f5800b, 1, this.s);
        if (!(b2 == null || b2.size() <= 0 || cVar == null)) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
            CampaignEx campaignEx = copyOnWriteArrayList.get(0);
            eVar2.a(BidResponsedEx.KEY_CID, campaignEx.getId());
            eVar2.a("price", "");
            eVar2.a("bid_tk", this.C);
            eVar2.a("lrid", campaignEx.getLocalRequestId());
            CampaignEx campaignEx2 = b2.get(0);
            eVar2.a("cid_old", com.mbridge.msdk.foundation.same.c.a(b2));
            eVar2.a("price_old", "");
            eVar2.a("bid_tk_old", campaignEx2.getBidToken());
            eVar2.a("lrid_old", campaignEx2.getLocalRequestId());
            cVar.a("m_load_overwrite", eVar2);
            com.mbridge.msdk.reward.report.metrics.a.a().a("m_load_overwrite", cVar);
        }
        if (z4) {
            a(copyOnWriteArrayList);
            return;
        }
        this.U = "campaign filtered";
        a(880021, "campaign filtered", cVar);
    }

    public void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        CampaignUnit campaignUnit = this.y;
        if (campaignUnit != null) {
            a(campaignUnit.getSessionId());
        }
        b((List<CampaignEx>) copyOnWriteArrayList);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            o0.c("RewardMVVideoAdapter", "#######onload 把广告存在本地 size:" + copyOnWriteArrayList.size());
            a(this.c, this.f5800b, (List<CampaignEx>) copyOnWriteArrayList);
        }
        this.z = copyOnWriteArrayList;
        a(copyOnWriteArrayList.get(0));
    }

    private void a(CampaignEx campaignEx) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.z);
        boolean z2 = !TextUtils.isEmpty(campaignEx.getCMPTEntryUrl());
        int nscpt = campaignEx.getNscpt();
        this.O = false;
        this.P = false;
        synchronized (this.o) {
            try {
                if (this.Q) {
                    this.Q = false;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.S = false;
        this.R = false;
        if (this.s) {
            com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getBidToken(), campaignEx.getCampaignUnitId(), campaignEx.getEncryptPrice());
        }
        CampaignEx campaignEx2 = campaignEx;
        boolean z3 = z2;
        CopyOnWriteArrayList copyOnWriteArrayList2 = copyOnWriteArrayList;
        int i2 = nscpt;
        b.b().a(this.a, z2, nscpt, this.s, this.r ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94, this.c, this.f5800b, campaignEx.getRequestId(), (CopyOnWriteArrayList<CampaignEx>) copyOnWriteArrayList, (b.h) new C0209c(campaignEx2, z3, copyOnWriteArrayList2, i2), (b.n) new d(campaignEx2, z3, copyOnWriteArrayList2, i2));
        if (z2) {
            b.b().a(this.a, campaignEx, this.c, this.f5800b, campaignEx.getRequestId(), new e(campaignEx, copyOnWriteArrayList, z2, nscpt));
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, List<CampaignEx> list, List<CampaignEx> list2, boolean z2) {
        com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(str, list, list2, z2);
        if (list2 != null && list2.size() > 0) {
            for (CampaignEx next : list2) {
                if (next.getRewardTemplateMode() != null && !TextUtils.isEmpty(next.getRewardTemplateMode().e())) {
                    StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "_");
                    OooOO0o.append(next.getId());
                    OooOO0o.append("_");
                    OooOO0o.append(next.getRequestId());
                    OooOO0o.append("_");
                    OooOO0o.append(next.getRewardTemplateMode().e());
                    com.mbridge.msdk.videocommon.a.e(OooOO0o.toString());
                    com.mbridge.msdk.videocommon.a.b(next.getAdType(), next);
                }
            }
        }
        if (z2) {
            a(str, list, list2);
        }
        if (list != null && list.size() > 0) {
            try {
                CampaignEx campaignEx = list.get(0);
                com.mbridge.msdk.reward.candidate.a aVar = new com.mbridge.msdk.reward.candidate.a(str, this.r);
                if (campaignEx != null && TextUtils.isEmpty(campaignEx.getNLRid())) {
                    aVar.a(campaignEx.getLocalRequestId(), campaignEx.getRequestId(), 1, campaignEx.getEcppv());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055 A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0071 A[Catch:{ Exception -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ab A[Catch:{ Exception -> 0x002e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.lang.String r12, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r13, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r14) {
        /*
            r11 = this;
            java.lang.String r0 = ""
            if (r13 == 0) goto L_0x0031
            int r1 = r13.size()     // Catch:{ Exception -> 0x002e }
            if (r1 <= 0) goto L_0x0031
            r1 = 0
            java.lang.Object r1 = r13.get(r1)     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = (com.mbridge.msdk.foundation.entity.CampaignEx) r1     // Catch:{ Exception -> 0x002e }
            if (r1 == 0) goto L_0x0031
            java.lang.String r2 = r1.getRequestId()     // Catch:{ Exception -> 0x002e }
            int r3 = r1.getVcn()     // Catch:{ Exception -> 0x002e }
            java.lang.String r4 = r1.getBidToken()     // Catch:{ Exception -> 0x002e }
            java.lang.String r5 = r1.getNLRid()     // Catch:{ Exception -> 0x002e }
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x002e }
            if (r5 == 0) goto L_0x0034
            java.lang.String r0 = r1.getLocalRequestId()     // Catch:{ Exception -> 0x002e }
            goto L_0x0034
        L_0x002e:
            r12 = move-exception
            goto L_0x00d2
        L_0x0031:
            r3 = 1
            r2 = r0
            r4 = r2
        L_0x0034:
            com.mbridge.msdk.videocommon.cache.a r1 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x002e }
            if (r1 == 0) goto L_0x004f
            com.mbridge.msdk.videocommon.cache.a r1 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x002e }
            r1.c((java.lang.String) r12, (java.lang.String) r0)     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.videocommon.cache.a r1 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x002e }
            r1.b(r12)     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.videocommon.cache.a r1 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x002e }
            r1.a((java.lang.String) r12, (java.lang.String) r0)     // Catch:{ Exception -> 0x002e }
        L_0x004f:
            com.mbridge.msdk.videocommon.cache.a r0 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x002e }
            if (r0 == 0) goto L_0x005c
            com.mbridge.msdk.videocommon.cache.a r0 = com.mbridge.msdk.videocommon.cache.a.a()     // Catch:{ Exception -> 0x002e }
            r0.a((java.lang.String) r12, (int) r3)     // Catch:{ Exception -> 0x002e }
        L_0x005c:
            if (r13 == 0) goto L_0x0099
            int r0 = r13.size()     // Catch:{ Exception -> 0x002e }
            if (r0 <= 0) goto L_0x0099
            com.mbridge.msdk.reward.controller.a.a((java.lang.String) r2, (java.lang.String) r4)     // Catch:{ Exception -> 0x002e }
            java.util.Iterator r13 = r13.iterator()     // Catch:{ Exception -> 0x002e }
        L_0x006b:
            boolean r0 = r13.hasNext()     // Catch:{ Exception -> 0x002e }
            if (r0 == 0) goto L_0x0099
            java.lang.Object r0 = r13.next()     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = (com.mbridge.msdk.foundation.entity.CampaignEx) r0     // Catch:{ Exception -> 0x002e }
            if (r0 == 0) goto L_0x006b
            java.lang.String r1 = r0.getCampaignUnitId()     // Catch:{ Exception -> 0x002e }
            java.lang.String r2 = r0.getRequestId()     // Catch:{ Exception -> 0x002e }
            java.lang.String r3 = r0.getId()     // Catch:{ Exception -> 0x002e }
            long r4 = r0.getPlct()     // Catch:{ Exception -> 0x002e }
            long r6 = r0.getPlctb()     // Catch:{ Exception -> 0x002e }
            long r8 = r0.getTimestamp()     // Catch:{ Exception -> 0x002e }
            java.lang.String r10 = r0.getLocalRequestId()     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.same.buffer.b.a(r1, r2, r3, r4, r6, r8, r10)     // Catch:{ Exception -> 0x002e }
            goto L_0x006b
        L_0x0099:
            if (r14 == 0) goto L_0x00bf
            int r13 = r14.size()     // Catch:{ Exception -> 0x002e }
            if (r13 <= 0) goto L_0x00bf
            java.util.Iterator r13 = r14.iterator()     // Catch:{ Exception -> 0x002e }
        L_0x00a5:
            boolean r14 = r13.hasNext()     // Catch:{ Exception -> 0x002e }
            if (r14 == 0) goto L_0x00bf
            java.lang.Object r14 = r13.next()     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.entity.CampaignEx r14 = (com.mbridge.msdk.foundation.entity.CampaignEx) r14     // Catch:{ Exception -> 0x002e }
            if (r14 == 0) goto L_0x00a5
            java.lang.String r0 = r14.getCampaignUnitId()     // Catch:{ Exception -> 0x002e }
            java.lang.String r14 = r14.getRequestId()     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.same.buffer.b.c(r0, r14)     // Catch:{ Exception -> 0x002e }
            goto L_0x00a5
        L_0x00bf:
            com.mbridge.msdk.foundation.same.buffer.b.e(r12)     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.controller.c r12 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x002e }
            android.content.Context r12 = r12.d()     // Catch:{ Exception -> 0x002e }
            com.mbridge.msdk.foundation.db.b r12 = com.mbridge.msdk.foundation.db.b.a((android.content.Context) r12)     // Catch:{ Exception -> 0x002e }
            r12.a()     // Catch:{ Exception -> 0x002e }
            goto L_0x00d9
        L_0x00d2:
            boolean r13 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r13 == 0) goto L_0x00d9
            r12.printStackTrace()
        L_0x00d9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.reward.adapter.c.a(java.lang.String, java.util.List, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public void a(String str, List<CampaignEx> list, boolean z2, String str2) {
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0) {
            com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(str, (CampaignEx) null, z2, str2);
            return;
        }
        CampaignEx campaignEx = list.get(0);
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getEcppv()) || TextUtils.isEmpty(str2)) {
            com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(str, list, z2);
        } else {
            com.mbridge.msdk.foundation.db.e.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(str, (CampaignEx) null, z2, str2);
        }
    }

    private void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        try {
            com.mbridge.msdk.foundation.same.c.a(campaignEx, this.a, cVar, new f());
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    private void a(CampaignUnit campaignUnit, List<CampaignEx> list) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new g(campaignUnit));
    }

    private void a(String str) {
        if (y0.b(str)) {
            com.mbridge.msdk.reward.controller.a.c0 = str;
        }
    }

    public void a(int i2, int i3, int i4) {
        this.v = i2;
        this.w = i3;
        this.x = i4;
    }

    public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.l != null && TextUtils.isEmpty(str)) {
            int q2 = this.l.q() * 1000;
            List<CampaignEx> list = this.X;
            if (list != null && list.size() > 0) {
                if (System.currentTimeMillis() - this.X.get(0).getTimestamp() < ((long) q2)) {
                    b("hit ltorwc", cVar);
                    return;
                }
            }
        }
        b(str, this.A, cVar);
    }

    public void a(String str, boolean z2, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.foundation.same.threadpool.a.f().execute(new i(str, cVar));
        if (this.L != null) {
            h hVar = new h(str, cVar);
            this.D = hVar;
            this.L.postDelayed(hVar, 90000);
            return;
        }
        b(str, z2, cVar);
    }

    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c a(Message message) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        if (message == null) {
            return cVar;
        }
        try {
            Bundle data = message.getData();
            if (data != null) {
                return com.mbridge.msdk.foundation.same.report.metrics.d.b().a(data.getString("metrics_data_lrid"));
            }
            return cVar;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return cVar;
            }
            e2.printStackTrace();
            return cVar;
        }
    }

    private com.mbridge.msdk.foundation.same.report.metrics.c a(List<CampaignEx> list) {
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        String str = "";
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (list.get(0) != null) {
                        str = list.get(0).getLocalRequestId();
                    }
                    if (com.mbridge.msdk.foundation.same.report.metrics.d.b().c().containsKey(str)) {
                        com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().c().get(str);
                        if (cVar2 == null) {
                            try {
                                cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
                            } catch (Exception e2) {
                                e = e2;
                                cVar = cVar2;
                            }
                        } else {
                            cVar = cVar2;
                        }
                    }
                    cVar.h(str);
                    cVar.b(list);
                }
            } catch (Exception e3) {
                e = e3;
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
                return cVar;
            }
        }
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("cache", 1);
        eVar.a(CampaignEx.JSON_KEY_HB, 1);
        eVar.a("auto_load", 2);
        cVar.a("2000127", eVar);
        cVar.a("2000048", eVar);
        cVar.a(this.r ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94);
        cVar.g("1");
        cVar.e("2");
        if (!TextUtils.isEmpty(str)) {
            com.mbridge.msdk.foundation.same.report.metrics.d.b().c().put(str, cVar);
        }
        return cVar;
    }

    private void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.e eVar, List<CampaignEx> list) {
        if (cVar != null) {
            if (list != null) {
                try {
                    if (list.size() > 0) {
                        cVar.b(list);
                        CampaignEx campaignEx = list.get(0);
                        if (campaignEx != null) {
                            cVar.h(campaignEx.getLocalRequestId());
                        }
                        cVar.b(list);
                    }
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            a(false, cVar, eVar);
        }
    }

    private void a(boolean z2, com.mbridge.msdk.foundation.same.report.metrics.c cVar, List<CampaignEx> list) {
        if (cVar == null) {
            cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        if (list != null && list.size() > 0) {
            CampaignEx campaignEx = list.get(0);
            if (campaignEx != null) {
                cVar.h(campaignEx.getLocalRequestId());
            }
            cVar.b(list);
        }
        a(z2, cVar, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
    }

    private void a(boolean z2, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        if (eVar == null) {
            eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        }
        cVar.m(this.f5800b);
        cVar.a(this.r ? MBSupportMuteAdType.INTERSTITIAL_VIDEO : 94);
        eVar.a("result", Integer.valueOf(z2 ? 1 : 2));
        eVar.a("bid_tk", this.C);
        eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(this.s ? 1 : 0));
        cVar.a("m_offer_ready", eVar);
        com.mbridge.msdk.reward.report.metrics.a.a().a("m_offer_ready", cVar);
    }
}
