package com.mbridge.msdk.videocommon.cache;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.videocommon.setting.b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6239b = "com.mbridge.msdk.videocommon.cache.a";
    private static a c;
    private e a;

    /* renamed from: com.mbridge.msdk.videocommon.cache.a$a  reason: collision with other inner class name */
    public class C0259a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CampaignEx f6240b;

        public C0259a(String str, CampaignEx campaignEx) {
            this.a = str;
            this.f6240b = campaignEx;
        }

        public void run() {
            a.this.a(this.a, this.f6240b);
        }
    }

    private a() {
        try {
            Context d = c.m().d();
            if (d != null) {
                this.a = e.a((f) g.a(d));
            } else {
                o0.b(f6239b, "RewardCampaignCache get Context is null");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public void b(String str, String str2) {
        if (this.a != null && !TextUtils.isEmpty(str)) {
            this.a.a(str, str2);
        }
    }

    public CopyOnWriteArrayList<CampaignEx> c(String str, int i) {
        List<CampaignEx> a2;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (a2 = this.a.a(str, 0, 0, i)) == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx next : a2) {
                    if (next != null) {
                        copyOnWriteArrayList2.add(next);
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e) {
                e = e;
                copyOnWriteArrayList = copyOnWriteArrayList2;
                e.printStackTrace();
                return copyOnWriteArrayList;
            }
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            return copyOnWriteArrayList;
        }
    }

    public synchronized void d(String str, String str2) {
        try {
            this.a.f(str2, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return;
    }

    public List<CampaignEx> b(String str, int i, boolean z) {
        return b(str, i, z, "");
    }

    public CopyOnWriteArrayList<CampaignEx> b(String str, int i, boolean z, String str2) {
        List<CampaignEx> list;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            com.mbridge.msdk.videocommon.setting.a c2 = b.b().c();
            long e = c2 != null ? c2.e() : 0;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (z) {
                list = this.a.a(str, 0, 0, i, str2);
            } else {
                list = this.a.a(str, 0, 0, i, false);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (list == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx next : list) {
                    if (next != null) {
                        if (next.getReadyState() != 0) {
                            if (next.getLoadTimeoutState() == 1) {
                            }
                        }
                        long plct = next.getPlct() * 1000;
                        long timestamp = currentTimeMillis - next.getTimestamp();
                        int i2 = (plct > 0 ? 1 : (plct == 0 ? 0 : -1));
                        if ((i2 > 0 && plct >= timestamp) || (i2 <= 0 && e >= timestamp)) {
                            copyOnWriteArrayList2.add(next);
                        }
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e2) {
                e = e2;
                copyOnWriteArrayList = copyOnWriteArrayList2;
                e.printStackTrace();
                return copyOnWriteArrayList;
            }
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return copyOnWriteArrayList;
        }
    }

    public void a(String str, List<CampaignEx> list, String str2, int i) {
        e eVar;
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0 && !TextUtils.isEmpty(str2) && (eVar = this.a) != null) {
            eVar.a(str, list, str2, i);
        }
    }

    public List<CampaignEx> c(String str, int i, boolean z) {
        return c(str, i, z, "");
    }

    public List<CampaignEx> c(String str, int i, boolean z, String str2) {
        long j;
        List<CampaignEx> list;
        ArrayList arrayList = null;
        try {
            com.mbridge.msdk.setting.g d = h.b().d(c.m().b());
            if (d != null) {
                j = d.a0();
            } else {
                j = h.b().a().a0();
            }
            long j2 = j * 1000;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (z) {
                list = this.a.a(str, 0, 0, i, str2);
            } else {
                list = this.a.a(str, 0, 0, i, false);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (list == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx next : list) {
                    if (next != null && next.getReadyState() == 0) {
                        long plctb = next.getPlctb() * 1000;
                        long timestamp = currentTimeMillis - next.getTimestamp();
                        int i2 = (plctb > 0 ? 1 : (plctb == 0 ? 0 : -1));
                        if ((i2 <= 0 && j2 >= timestamp) || (i2 > 0 && plctb >= timestamp)) {
                            arrayList2.add(next);
                        }
                    }
                }
                return arrayList2;
            } catch (Exception e) {
                e = e;
                arrayList = arrayList2;
                e.printStackTrace();
                return arrayList;
            }
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            return arrayList;
        }
    }

    public void a(String str, List<CampaignEx> list) {
        e eVar;
        if (!TextUtils.isEmpty(str) && list != null && list.size() > 0 && (eVar = this.a) != null) {
            eVar.b(str, list);
        }
    }

    public void a(String str, List<CampaignEx> list, String str2) {
        e eVar;
        try {
            if (!TextUtils.isEmpty(str) && list != null && list.size() > 0 && (eVar = this.a) != null) {
                eVar.a(str, list, str2);
            }
        } catch (Exception e) {
            o0.b(f6239b, e.getMessage());
        }
    }

    public List<CampaignEx> a(List<CampaignEx> list) {
        ArrayList arrayList = null;
        if (list == null) {
            return null;
        }
        try {
            com.mbridge.msdk.videocommon.setting.a c2 = b.b().c();
            long e = c2 != null ? c2.e() : 0;
            long currentTimeMillis = System.currentTimeMillis();
            if (list.size() <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx next : list) {
                    if (next != null) {
                        long plct = next.getPlct() * 1000;
                        long timestamp = currentTimeMillis - next.getTimestamp();
                        int i = (plct > 0 ? 1 : (plct == 0 ? 0 : -1));
                        if ((i > 0 && plct >= timestamp) || (i <= 0 && e >= timestamp)) {
                            arrayList2.add(next);
                        }
                    }
                }
                return arrayList2;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList2;
                e.printStackTrace();
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            return arrayList;
        }
    }

    public void b(String str, CampaignEx campaignEx) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new C0259a(str, campaignEx));
    }

    public void b(String str) {
        ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.c> f;
        try {
            if (!TextUtils.isEmpty(str) && (f = this.a.f(str)) != null && f.size() > 0) {
                com.mbridge.msdk.setting.g d = h.b().d(c.m().b());
                if (d == null) {
                    d = h.b().a();
                }
                long a0 = d != null ? d.a0() : 0;
                long currentTimeMillis = System.currentTimeMillis();
                for (com.mbridge.msdk.foundation.entity.c next : f.values()) {
                    if (next != null) {
                        long e = next.e();
                        if (e <= 0) {
                            e = a0;
                        }
                        if ((e * 1000) + next.f() < currentTimeMillis) {
                            if (!TextUtils.isEmpty(next.a())) {
                                o0.b("HBOPTIMIZE", "不在有效期范围内 删除" + next.a());
                                d(str, next.a());
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public List<com.mbridge.msdk.foundation.entity.c> a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return this.a.d(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void c(String str, String str2) {
        e eVar = this.a;
        if (eVar != null) {
            eVar.c(str, str2);
        }
    }

    public int a(String str, int i, boolean z, String str2) {
        List<CampaignEx> list;
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            ArrayList arrayList = new ArrayList();
            if (z) {
                list = this.a.a(str, 0, 0, i, str2);
            } else {
                list = this.a.a(str, 0, 0, i, false);
            }
            if (list == null) {
                return 0;
            }
            for (CampaignEx next : list) {
                if (next != null && next.getReadyState() == 0) {
                    arrayList.add(next);
                }
            }
            return arrayList.size();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public synchronized void b(String str, int i) {
        try {
            com.mbridge.msdk.setting.g d = h.b().d(c.m().b());
            if (d == null) {
                d = h.b().a();
            }
            int f = d.f();
            if (f != 0) {
                boolean z = false;
                List<CampaignEx> b2 = this.a.b(str, i, f == 2);
                if (b2 != null && b2.size() > 0) {
                    for (CampaignEx next : b2) {
                        String requestIdNotice = next.getRequestIdNotice();
                        String id = next.getId();
                        com.mbridge.msdk.videocommon.a.e(next.getCampaignUnitId() + "_" + id + "_" + requestIdNotice + "_" + next.getCMPTEntryUrl());
                    }
                }
                e eVar = this.a;
                if (f == 2) {
                    z = true;
                }
                eVar.a(str, i, z);
            }
        } catch (Exception e) {
            o0.b(f6239b, e.getMessage());
        } catch (Throwable th) {
            throw th;
        }
    }

    public List<CampaignEx> a(String str, int i, boolean z) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return this.a.a(str, 0, 0, i, z);
            }
            return null;
        } catch (Exception e) {
            o0.b(f6239b, e.getLocalizedMessage());
            return null;
        }
    }

    public void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (campaignEx.isBidCampaign()) {
                        com.mbridge.msdk.foundation.same.buffer.b.c(str, campaignEx.getRequestId());
                    }
                    String localRequestId = campaignEx.getLocalRequestId();
                    if (!TextUtils.isEmpty(localRequestId)) {
                        boolean z = true;
                        if (campaignEx.getSecondRequestIndex() != 1) {
                            if (!localRequestId.contains("label_second")) {
                                z = false;
                            }
                        }
                        if (localRequestId.contains("label_second")) {
                            localRequestId = localRequestId.replace("label_second", "");
                        }
                        if (z) {
                            e eVar = this.a;
                            eVar.a(str, localRequestId, localRequestId + "label_second");
                            return;
                        }
                        this.a.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
                        return;
                    }
                    this.a.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(String str, CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    String localRequestId = campaignEx.getLocalRequestId();
                    if (!TextUtils.isEmpty(localRequestId)) {
                        boolean z = true;
                        if (campaignEx.getSecondRequestIndex() != 1) {
                            if (!localRequestId.contains("label_second")) {
                                z = false;
                            }
                        }
                        if (localRequestId.contains("label_second")) {
                            localRequestId = localRequestId.replace("label_second", "");
                        }
                        if (z) {
                            e eVar = this.a;
                            eVar.a(str, localRequestId, localRequestId + "label_second");
                            return;
                        }
                        this.a.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
                        return;
                    }
                    this.a.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(campaignEx.getId())) {
                    this.a.d(campaignEx.getId(), campaignEx.getRequestId());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2)) {
                List<com.mbridge.msdk.foundation.entity.c> d = this.a.d(str);
                if (str2.contains("label_second")) {
                    String replace = str2.replace("label_second", "");
                    if (d != null && !d.isEmpty() && !TextUtils.isEmpty(replace)) {
                        for (com.mbridge.msdk.foundation.entity.c next : d) {
                            if (replace.equals(next.d())) {
                                d(str, next.a());
                                com.mbridge.msdk.foundation.same.buffer.b.c(str, next.a());
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                String concat = str2.concat("label_second");
                if (d != null && !d.isEmpty() && !TextUtils.isEmpty(concat)) {
                    for (com.mbridge.msdk.foundation.entity.c d2 : d) {
                        if (concat.equals(d2.d())) {
                            for (com.mbridge.msdk.foundation.entity.c next2 : d) {
                                if (str2.equals(next2.d())) {
                                    d(str, next2.a());
                                    com.mbridge.msdk.foundation.same.buffer.b.c(str, next2.a());
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
            }
        } catch (Exception e) {
            o0.b("videoCache", e.getMessage());
        }
    }

    public void a(String str, int i) {
        int size;
        try {
            List<com.mbridge.msdk.foundation.entity.c> d = this.a.d(str);
            if (d != null && d.size() > 0 && (size = d.size() - i) > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    d(str, d.get(i2).a());
                    com.mbridge.msdk.foundation.same.buffer.b.c(str, d.get(i2).a());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(String str, String str2, List<CampaignEx> list) {
        try {
            if (!TextUtils.isEmpty(str2) && list != null && list.size() > 0) {
                this.a.a(list, str, str2, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void a(long j, String str) {
        try {
            this.a.b(j, str);
        } catch (Exception e) {
            e.printStackTrace();
            o0.b(f6239b, e.getMessage());
        }
        return;
    }
}
