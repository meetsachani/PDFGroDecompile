package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.ironsource.dc;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.BatchReportDao;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.w0;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.tracker.m;
import com.mbridge.msdk.tracker.p;
import com.mbridge.msdk.tracker.w;
import com.mbridge.msdk.tracker.x;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public final class e {
    /* access modifiers changed from: private */
    public static final String l = "e";
    private static String m = "roas";
    private static volatile e n;
    /* access modifiers changed from: private */
    public AtomicInteger a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BatchReportDao f5597b;
    private int c = 1;
    private long d = 0;
    private String e = d.h().O;
    /* access modifiers changed from: private */
    public volatile int f = 0;
    /* access modifiers changed from: private */
    public boolean g = false;
    private Executor h = Executors.newSingleThreadExecutor();
    /* access modifiers changed from: private */
    public Handler i;
    /* access modifiers changed from: private */
    public Stack<Long> j;
    private m k;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            int i = message.what;
            int i2 = 0;
            if (i == 1) {
                Bundle data = message.getData();
                if (e.this.i != null && e.this.f5597b != null && data != null) {
                    e.this.i.removeMessages(2);
                    long currentTimeMillis = System.currentTimeMillis();
                    ArrayList<BatchReportMessage> batchReportMessages = e.this.f5597b.getBatchReportMessages(currentTimeMillis, 2);
                    e.this.b(batchReportMessages, currentTimeMillis);
                    e.this.a.set(0);
                    String a2 = e.l;
                    StringBuilder sb = new StringBuilder("超时上报触发了，需要上报的数据： ");
                    if (batchReportMessages != null) {
                        i2 = batchReportMessages.size();
                    }
                    sb.append(i2);
                    o0.a(a2, sb.toString());
                }
            } else if (i == 2) {
                Bundle data2 = message.getData();
                if (e.this.i != null && e.this.f5597b != null && data2 != null) {
                    e.this.i.removeMessages(1);
                    long j = data2.getLong("last_report_time");
                    ArrayList<BatchReportMessage> batchReportMessages2 = e.this.f5597b.getBatchReportMessages(j, 2);
                    e.this.b(batchReportMessages2, j);
                    String a3 = e.l;
                    StringBuilder sb2 = new StringBuilder("队列上报触发了，需要上报的数据： ");
                    if (batchReportMessages2 != null) {
                        i2 = batchReportMessages2.size();
                    }
                    sb2.append(i2);
                    o0.a(a3, sb2.toString());
                }
            } else if (i == 3) {
                Bundle data3 = message.getData();
                if (data3 != null) {
                    e.this.a((ArrayList<BatchReportMessage>) data3.getParcelableArrayList("report_message"), data3.getLong("last_report_time"));
                }
            } else if (i == 4) {
                Bundle data4 = message.getData();
                if (e.this.i != null && e.this.f5597b != null && data4 != null && e.this.g) {
                    e.this.i.removeMessages(4);
                    ArrayList<BatchReportMessage> batchReportMessages3 = e.this.f5597b.getBatchReportMessages(System.currentTimeMillis(), 2);
                    if (batchReportMessages3 != null && batchReportMessages3.size() > 0) {
                        for (int i3 = 0; i3 < batchReportMessages3.size(); i3++) {
                            BatchReportMessage batchReportMessage = batchReportMessages3.get(i3);
                            e.this.a(batchReportMessage.getReportMessage(), batchReportMessage.getTimestamp());
                        }
                    }
                    String a4 = e.l;
                    StringBuilder sb3 = new StringBuilder("切换上报lib，需要上报的数据： ");
                    if (batchReportMessages3 != null) {
                        i2 = batchReportMessages3.size();
                    }
                    sb3.append(i2);
                    o0.a(a4, sb3.toString());
                }
            }
        }
    }

    public class b extends com.mbridge.msdk.foundation.same.report.net.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f5598b;
        final /* synthetic */ ArrayList c;

        public b(long j, ArrayList arrayList) {
            this.f5598b = j;
            this.c = arrayList;
        }

        public void a(String str) {
            Stack stack;
            C5436HISPj7KHQ7.OooO("批量上报失败： ", str, e.l);
            e.this.a(2, str);
            synchronized (e.this.j) {
                try {
                    e.this.j.add(Long.valueOf(this.f5598b));
                    if (e.this.f5597b != null) {
                        e.this.f5597b.updateMessagesReportState(this.c);
                    }
                    if (e.this.j.size() >= 5) {
                        o0.a(e.l, "批量上报失败，上报失败的数据超过阈值");
                        try {
                            e.this.j.pop();
                            long longValue = ((Long) e.this.j.pop()).longValue();
                            e.this.j.clear();
                            if (e.this.f5597b != null) {
                                e.this.f5597b.deleteBatchReportMessagesByTimestamp(longValue);
                            }
                            stack = e.this.j;
                        } catch (Exception e) {
                            o0.b(e.l, e.getMessage());
                            stack = e.this.j;
                        }
                        stack.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(String str) {
            o0.a(e.l, "批量上报成功");
            e.this.a(1, "");
            try {
                if (e.this.f5597b != null) {
                    e.this.f5597b.deleteBatchReportMessagesByTimestamp(this.f5598b);
                }
            } catch (Exception e) {
                o0.b(e.l, e.getMessage());
            }
            synchronized (e.this.j) {
                e.this.j.clear();
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        public void run() {
            if (e.this.f5597b != null) {
                String a2 = e.l;
                o0.a(a2, "接收到上报数据： " + this.a);
                if (e.this.g) {
                    e.this.a(this.a, 0);
                    if (((Integer) w0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "roas_use_event", 0)).intValue() == 0) {
                        w0.b(com.mbridge.msdk.foundation.controller.c.m().d(), "roas_use_event", 1);
                        e.this.i.sendEmptyMessage(4);
                    }
                } else if (e.this.f != 1) {
                    e.this.c(this.a);
                }
            }
        }
    }

    private e() {
        d();
    }

    public static synchronized e c() {
        e eVar;
        synchronized (e.class) {
            try {
                if (n == null) {
                    n = new e();
                }
                eVar = n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    private void d() {
        com.mbridge.msdk.setting.a j2;
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        if (!(DxDJysLV5r == null || (j2 = DxDJysLV5r.j()) == null)) {
            this.c = j2.a();
            this.d = ((long) j2.c()) * 1000;
            this.e = d.h().O;
            this.f = j2.b();
            boolean z = j2.d() == 1;
            this.g = z;
            if (z && this.f != 1) {
                int b2 = q0.a().b("bcp", "type", q0.a().b("t_r_t", 1));
                if (!(b2 == 0 || b2 == 1)) {
                    b2 = 0;
                }
                this.k = m.a(m, com.mbridge.msdk.foundation.controller.c.m().d(), new x.b().a((com.mbridge.msdk.tracker.d) new d()).a((w) new n()).a(b2, a(b2)).a(q0.a().b("t_m_e_t", 604800000)).b(q0.a().b("t_m_e_s", 50)).d(q0.a().b("t_m_r_c", 50)).c(q0.a().b("t_m_t", 15000)).e(q0.a().b("t_m_r_t_s", 1)).a());
                JSONObject b3 = c.b();
                try {
                    b3.put("device_type", k0.E(com.mbridge.msdk.foundation.controller.c.m().d()) ? "pad" : "phone");
                    if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                        b3.put(com.mbridge.msdk.foundation.same.net.wrapper.e.j, k0.u());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.k.a(b3);
                this.k.h();
            }
        }
        o0.a(l, "初始化批量上报： " + this.e + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.d + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f);
        this.a = new AtomicInteger(0);
        this.j = new Stack<>();
        this.f5597b = BatchReportDao.getInstance(com.mbridge.msdk.foundation.controller.c.m().d());
        HandlerThread handlerThread = new HandlerThread("mb_revenue_batch_report_thread");
        handlerThread.start();
        this.i = new a(handlerThread.getLooper());
    }

    /* access modifiers changed from: private */
    public void b(ArrayList<BatchReportMessage> arrayList, long j2) {
        if (arrayList != null && arrayList.size() > 0) {
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("report_message", arrayList);
            bundle.putLong("last_report_time", j2);
            obtain.setData(bundle);
            obtain.what = 3;
            this.i.sendMessage(obtain);
        }
    }

    /* access modifiers changed from: private */
    public void c(String str) {
        this.f5597b.addReportMessage(str, 2);
        Handler handler = this.i;
        if (handler != null && !handler.hasMessages(1)) {
            Message obtain = Message.obtain();
            obtain.what = 1;
            this.i.sendMessageDelayed(obtain, this.d);
        }
        if (this.a.incrementAndGet() >= this.c && this.i != null) {
            Message obtain2 = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putLong("last_report_time", System.currentTimeMillis());
            obtain2.setData(bundle);
            obtain2.what = 2;
            this.i.sendMessage(obtain2);
            this.a.set(0);
        }
    }

    private p a(int i2) {
        if (i2 == 1) {
            return new p(new m((byte) 2), d.h().l, d.h().p);
        }
        return new p(new com.mbridge.msdk.tracker.network.toolbox.h(), d.h().O, 0);
    }

    /* access modifiers changed from: private */
    public void a(ArrayList<BatchReportMessage> arrayList, long j2) {
        if (arrayList == null || arrayList.size() <= 0) {
            o0.a(l, "需要上报的数据条数： 0");
            return;
        }
        o0.a(l, "需要上报的数据条数： " + arrayList.size());
        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
        if (d2 != null) {
            com.mbridge.msdk.foundation.same.net.wrapper.e a2 = j.a(d2);
            a2.a("app_id", com.mbridge.msdk.foundation.controller.c.m().b());
            a2.a("m_sdk", "msdk");
            a2.a("lqswt", String.valueOf(1));
            a2.a("device_type", k0.E(d2) ? "pad" : "phone");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                a2.a(com.mbridge.msdk.foundation.same.net.wrapper.e.j, k0.u());
            }
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                try {
                    BatchReportMessage batchReportMessage = arrayList.get(i2);
                    if (batchReportMessage != null) {
                        sb.append(batchReportMessage.getReportMessage() + "&ts=" + batchReportMessage.getTimestamp());
                        if (i2 >= 0 && i2 < size - 1) {
                            sb.append("\n");
                        }
                    }
                    i2++;
                } catch (Throwable th) {
                    o0.b(l, th.getMessage());
                }
            }
            try {
                String encode = URLEncoder.encode(sb.toString(), dc.N);
                a2.a("data", encode);
                o0.a(l, "需要批量上报的数据： " + encode);
                com.mbridge.msdk.foundation.same.report.net.a aVar = new com.mbridge.msdk.foundation.same.report.net.a(com.mbridge.msdk.foundation.controller.c.m().d());
                a(0, "");
                aVar.post(0, this.e, a2, new b(j2, arrayList), "roas", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            } catch (Exception e2) {
                o0.b(l, e2.getMessage());
            }
        }
    }

    public void b() {
        Handler handler = this.i;
        if (handler != null && !handler.hasMessages(1) && this.f != 1 && !this.g) {
            Message obtain = Message.obtain();
            obtain.what = 1;
            this.i.sendMessageDelayed(obtain, 5000);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0029, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void b(java.lang.String r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.f     // Catch:{ all -> 0x001f }
            r1 = 1
            if (r0 != r1) goto L_0x0008
            monitor-exit(r2)
            return
        L_0x0008:
            com.mbridge.msdk.foundation.same.report.e$c r0 = new com.mbridge.msdk.foundation.same.report.e$c     // Catch:{ all -> 0x001f }
            r0.<init>(r3)     // Catch:{ all -> 0x001f }
            com.mbridge.msdk.foundation.controller.d r3 = com.mbridge.msdk.foundation.controller.d.a()     // Catch:{ all -> 0x001f }
            boolean r3 = r3.e()     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x0025
            java.util.concurrent.Executor r3 = r2.h     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x0021
            r3.execute(r0)     // Catch:{ all -> 0x001f }
            goto L_0x0028
        L_0x001f:
            r3 = move-exception
            goto L_0x002a
        L_0x0021:
            r0.run()     // Catch:{ all -> 0x001f }
            goto L_0x0028
        L_0x0025:
            r0.run()     // Catch:{ all -> 0x001f }
        L_0x0028:
            monitor-exit(r2)
            return
        L_0x002a:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.e.b(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public void a(String str, long j2) {
        if (this.k != null) {
            com.mbridge.msdk.tracker.e eVar = new com.mbridge.msdk.tracker.e("roas");
            eVar.a(true);
            if (j2 != 0) {
                eVar.c(j2);
            }
            eVar.a(1);
            try {
                eVar.a(a(str));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.k.d(eVar);
        }
    }

    /* access modifiers changed from: private */
    public void a(int i2, String str) {
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("state", Integer.valueOf(i2));
        if (i2 == 2) {
            eVar.a("reason", str);
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a("m_ad_rev_s_s", eVar);
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_ad_rev_s_s", cVar);
    }

    private JSONObject a(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String split : str.split(d9.i.c)) {
                String[] split2 = split.split(d9.i.f4696b);
                if (split2.length == 2) {
                    jSONObject.put(split2[0], split2[1]);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
