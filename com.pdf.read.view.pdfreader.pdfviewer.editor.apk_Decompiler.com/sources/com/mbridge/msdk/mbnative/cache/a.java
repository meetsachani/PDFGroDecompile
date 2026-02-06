package com.mbridge.msdk.mbnative.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.List;

public class a extends b<String, List<Campaign>> {
    /* access modifiers changed from: private */
    public e a = e.a((f) g.a(c.m().d()));

    /* renamed from: b  reason: collision with root package name */
    private int f5702b;

    /* renamed from: com.mbridge.msdk.mbnative.cache.a$a  reason: collision with other inner class name */
    public class C0194a implements Runnable {
        final /* synthetic */ List a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5703b;

        public C0194a(List list, String str) {
            this.a = list;
            this.f5703b = str;
        }

        public void run() {
            for (int i = 0; i < this.a.size(); i++) {
                CampaignEx campaignEx = (CampaignEx) this.a.get(i);
                campaignEx.setCacheLevel(1);
                a.this.a.a(campaignEx, this.f5703b, 1);
            }
        }
    }

    public a(int i) {
        this.f5702b = i;
    }

    public List<Campaign> b(String str, int i) {
        List<CampaignEx> a2 = this.a.a(str, i, 2, this.f5702b);
        if (a2 == null) {
            return null;
        }
        if (a(a2, 2)) {
            this.a.a(str, 2, this.f5702b);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a2);
        return arrayList;
    }

    public void a(List<CampaignEx> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            CampaignEx campaignEx = list.get(i);
            campaignEx.setCacheLevel(2);
            this.a.a(campaignEx, str, 1);
        }
    }

    public boolean a(List<CampaignEx> list, int i) {
        long j;
        if (list != null && list.size() > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long timestamp = list.get(0).getTimestamp();
            if (i == 1) {
                j = a();
            } else if (i != 2) {
                j = 0;
            } else {
                j = b();
            }
            if (currentTimeMillis - timestamp > j) {
                return true;
            }
        }
        return false;
    }

    public void a(String str, List<Campaign> list) {
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
            this.a.a(str, 1, this.f5702b, false);
            this.a.a(str, 2, this.f5702b, false);
            for (int i = 0; i < list.size(); i++) {
                CampaignEx campaignEx = (CampaignEx) list.get(i);
                campaignEx.setCacheLevel(1);
                this.a.a(campaignEx, str, 1);
            }
        }
    }

    public void a(String str, List<Campaign> list, String str2) {
        boolean z = !TextUtils.isEmpty(str2);
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
            this.a.a(str, 1, this.f5702b, z);
            this.a.a(str, 2, this.f5702b, z);
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new C0194a(list, str));
        }
    }

    public List<Campaign> a(String str, int i) {
        List<CampaignEx> a2 = this.a.a(str, i, 1, this.f5702b);
        if (a2 == null) {
            return null;
        }
        if (a(a2, 1)) {
            a(a2, str);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a2);
        return arrayList;
    }

    public void a(String str, Campaign campaign, String str2) {
        boolean z = !TextUtils.isEmpty(str2);
        if (campaign != null && !TextUtils.isEmpty(str)) {
            try {
                CampaignEx campaignEx = (CampaignEx) campaign;
                if (this.a.a(campaignEx.getId(), campaignEx.getTab(), str, campaignEx.getCacheLevel(), campaignEx.getType(), z)) {
                    this.a.a(campaignEx.getId(), str, campaignEx.getCacheLevel(), this.f5702b, z);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
