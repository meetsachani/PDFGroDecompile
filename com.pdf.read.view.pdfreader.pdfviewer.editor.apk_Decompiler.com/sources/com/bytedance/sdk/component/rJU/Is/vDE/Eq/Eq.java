package com.bytedance.sdk.component.rJU.Is.vDE.Eq;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.EM.Is;
import com.bytedance.sdk.component.rJU.Is.Is.EM;
import com.bytedance.sdk.component.rJU.Is.Is.vDE;
import com.bytedance.sdk.component.rJU.Is.eV;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

public class Eq extends HandlerThread implements Handler.Callback {
    private static int Dv = 200;
    private static int uQ = 10;
    private final List<Is> Bm = new ArrayList();
    private volatile long Da = 0;
    private com.bytedance.sdk.component.rJU.Is.vDE.Eq EM;
    private final Object Eq = new Object();
    private final int HO = 3;
    private long ID = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    protected EM Is;
    private final long PLq = 5000000000L;
    private final AtomicInteger VH = new AtomicInteger(0);
    private final AtomicInteger YWK = new AtomicInteger(0);
    private volatile long bTR = 0;
    /* access modifiers changed from: private */
    public final AtomicInteger eAq = new AtomicInteger(0);
    private final PriorityBlockingQueue<Is> eV;
    private final int feP = 2;
    private final long nO = 5000;
    /* access modifiers changed from: private */
    public volatile int rJU;
    private final AtomicInteger sWS = new AtomicInteger(0);
    private volatile boolean vDE = true;
    private volatile Handler vZ;
    private final int ySz = 1;

    public Eq(PriorityBlockingQueue<Is> priorityBlockingQueue) {
        super("csj_log");
        this.eV = priorityBlockingQueue;
        this.Is = new vDE();
        if (!com.bytedance.sdk.component.rJU.Is.vDE.vDE()) {
            long sWS2 = Da.bTR().YWK().sWS();
            if (sWS2 > 0) {
                this.ID = sWS2;
            }
        }
    }

    private boolean Da() {
        if (com.bytedance.sdk.component.rJU.Is.vDE.EM.Is.vDE) {
            return this.rJU == 4 || this.rJU == 7 || this.rJU == 6 || this.rJU == 5 || this.rJU == 2;
        }
        return false;
    }

    private void EM() {
        if (!isAlive()) {
            com.bytedance.sdk.component.rJU.Is.vDE.EM.Is.EM();
        } else if (!Is()) {
            Eq(6);
        }
    }

    private void Eq() {
        EM();
        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.Zgl(), 1);
        Eq(1);
    }

    private void VH() {
        try {
            if (this.eV.size() == 0 && this.vZ.hasMessages(11) && Is()) {
                Is(false);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void bTR() {
        if (this.eV.size() >= 100) {
            for (int i = 0; i < 100; i++) {
                Is poll = this.eV.poll();
                if (!(poll instanceof com.bytedance.sdk.component.rJU.Is.EM.vDE) && poll != null) {
                    Is(poll);
                }
            }
        }
    }

    private void eV() {
        while (Is()) {
            try {
                com.bytedance.sdk.component.rJU.Is.vDE.Is.Is is = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM;
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.Da(), 1);
                Is poll = this.eV.poll(this.ID, TimeUnit.MILLISECONDS);
                int size = this.eV.size();
                if (poll instanceof com.bytedance.sdk.component.rJU.Is.EM.vDE) {
                    Is(poll, size);
                } else if (poll == null) {
                    int incrementAndGet = this.VH.incrementAndGet();
                    com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.qE(), 1);
                    if (EM(incrementAndGet)) {
                        rJU();
                        return;
                    } else if (incrementAndGet < 4) {
                        this.rJU = 1;
                        vDE((Is) null);
                    }
                } else {
                    Is(poll);
                    vDE(poll);
                }
            } catch (Throwable th) {
                th.getMessage();
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.Ayh(), 1);
            }
        }
    }

    private void nO() {
        if (this.vZ.hasMessages(11)) {
            VH();
        } else {
            eV(1);
        }
        com.bytedance.sdk.component.rJU.Is.vDE.Is.Is is = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM;
        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.vDE(), 1);
        if (this.rJU == 2) {
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.bTR(), 1);
            synchronized (this.Eq) {
                try {
                    long nanoTime = System.nanoTime();
                    this.Eq.wait(5000);
                    long nanoTime2 = System.nanoTime() - nanoTime;
                    com.bytedance.sdk.component.rJU.Is.vDE.EM em = com.bytedance.sdk.component.rJU.Is.vDE.EM.Is;
                    if (!em.vDE) {
                        boolean z = em.Eq;
                    }
                    if (nanoTime2 < 5000000000L) {
                        if (5000000000L - nanoTime2 >= 50000000) {
                            if (!em.vDE) {
                                if (!em.Eq) {
                                    com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.sp(), 1);
                                    Eq(2);
                                }
                            }
                            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.PLq(), 1);
                            return;
                        }
                    }
                    com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.nO(), 1);
                } catch (InterruptedException e) {
                    e.getMessage();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void rJU() {
        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.HO(), 1);
        Is(false);
        com.bytedance.sdk.component.rJU.Is.vDE.EM.Is.Eq();
    }

    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.VH(), 1);
            vDE();
            Is(true);
            eV();
        } else if (i == 2 || i == 3) {
            Eq();
        } else if (i == 11) {
            try {
                ArrayList arrayList = new ArrayList(this.Bm);
                this.Bm.clear();
                Is((List<Is>) arrayList, false, "timeout_dispatch");
                nO();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return true;
    }

    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.vZ = new Handler(getLooper(), this);
        com.bytedance.sdk.component.rJU.Is.vDE.EM.Is.Is(this.vZ);
        this.vZ.sendEmptyMessage(1);
    }

    public static void vDE(int i) {
        Dv = i;
    }

    private void vDE() {
        long uQ2 = Da.bTR().uQ();
        if (uQ2 > 0) {
            this.Is.Is(Integer.MAX_VALUE, uQ2);
        }
    }

    public static void Is(int i) {
        uQ = i;
    }

    public void Eq(int i) {
        try {
            boolean Is2 = Is(i, com.bytedance.sdk.component.rJU.Is.vDE.EM.Is.vDE);
            if (i == 6 || Is2) {
                com.bytedance.sdk.component.rJU.Is.EM.vDE vde = new com.bytedance.sdk.component.rJU.Is.EM.vDE();
                vde.vDE(i);
                this.eV.add(vde);
                eV(3);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private boolean EM(int i) {
        if (i < 4 || this.eAq.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.rJU.Is.vDE.EM em = com.bytedance.sdk.component.rJU.Is.vDE.EM.Is;
        return !em.vDE && !em.Eq;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void vDE(com.bytedance.sdk.component.rJU.Is.EM.Is r8) {
        /*
            r7 = this;
            boolean r0 = com.bytedance.sdk.component.rJU.Is.Eq.Is.vDE()
            if (r0 == 0) goto L_0x0011
            com.bytedance.sdk.component.rJU.Is.Da r0 = com.bytedance.sdk.component.rJU.Is.Da.bTR()
            boolean r0 = r0.Is()
            if (r0 == 0) goto L_0x0011
            return
        L_0x0011:
            boolean r0 = r7.Da()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0051
            int r0 = r7.rJU
            com.bytedance.sdk.component.rJU.Is.Eq.Is.Is((int) r0)
            com.bytedance.sdk.component.rJU.Is.vDE.Is.Is r0 = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM
            java.util.concurrent.atomic.AtomicLong r0 = r0.eAq()
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(r0, r1)
            java.util.concurrent.PriorityBlockingQueue<com.bytedance.sdk.component.rJU.Is.EM.Is> r0 = r7.eV
            int r0 = r0.size()
            if (r0 != 0) goto L_0x0050
            android.os.Handler r0 = r7.vZ
            r3 = 2
            boolean r0 = r0.hasMessages(r3)
            if (r0 != 0) goto L_0x004d
            com.bytedance.sdk.component.rJU.Is.vDE.EM r0 = com.bytedance.sdk.component.rJU.Is.vDE.EM.Is
            r0.vDE = r2
            r3 = 0
            r7.Da = r3
            r7.bTR = r3
            java.util.concurrent.atomic.AtomicInteger r0 = r7.sWS
            r0.set(r2)
            java.util.concurrent.atomic.AtomicInteger r0 = r7.YWK
            r0.set(r2)
            goto L_0x0051
        L_0x004d:
            r7.Is((boolean) r2)
        L_0x0050:
            return
        L_0x0051:
            int r0 = r7.rJU
            com.bytedance.sdk.component.rJU.Is.vDE.EM r3 = com.bytedance.sdk.component.rJU.Is.vDE.EM.Is
            boolean r3 = r3.vDE
            boolean r0 = r7.Is((int) r0, (boolean) r3)
            int r3 = r7.rJU
            com.bytedance.sdk.component.rJU.Is.Eq.Is.Is((boolean) r0, (int) r3, (com.bytedance.sdk.component.rJU.Is.EM.Is) r8)
            com.bytedance.sdk.component.rJU.Is.vDE.Is.Is r3 = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM
            java.util.concurrent.atomic.AtomicLong r3 = r3.vZ()
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(r3, r1)
            if (r0 == 0) goto L_0x0082
            com.bytedance.sdk.component.rJU.Is.Is.EM r3 = r7.Is
            int r4 = r7.rJU
            r5 = -1
            r6 = 0
            java.util.List r3 = r3.Is(r4, r5, r6)
            if (r3 == 0) goto L_0x007e
            r3.size()
            r7.Is((java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is>) r3)
            goto L_0x0085
        L_0x007e:
            r7.VH()
            goto L_0x0085
        L_0x0082:
            r7.VH()
        L_0x0085:
            int r2 = r2 + r1
            if (r0 == 0) goto L_0x008b
            r0 = 6
            if (r2 <= r0) goto L_0x0051
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.vDE.Eq.Eq.vDE(com.bytedance.sdk.component.rJU.Is.EM.Is):void");
    }

    public void Is(boolean z) {
        this.vDE = z;
    }

    public boolean Is() {
        return this.vDE;
    }

    public boolean Is(int i, boolean z) {
        eV YWK2 = Da.bTR().YWK();
        if (YWK2 == null || !YWK2.Is(Da.bTR().rJU())) {
            return false;
        }
        return this.Is.Is(i, z);
    }

    public void Is(Is is, boolean z) {
        if (is != null) {
            is.EM();
            if (!z) {
                this.eV.add(is);
                eV(2);
            } else if (this.vZ != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(is);
                Is((List<Is>) arrayList, true, "ignore_result_dispatch");
            }
        }
    }

    private void Is(Is is, int i) {
        this.VH.set(0);
        if (i == 0) {
            this.rJU = ((com.bytedance.sdk.component.rJU.Is.EM.vDE) is).PLq();
            if (this.rJU != 6) {
                com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.oGK(), 1);
                vDE(is);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.rJU.Is.EM.vDE vde = (com.bytedance.sdk.component.rJU.Is.EM.vDE) is;
        if (vde.PLq() == 1) {
            this.rJU = 1;
            vDE(is);
        } else if (vde.PLq() == 2) {
            bTR();
            this.rJU = 2;
            vDE(is);
        }
    }

    private void eV(int i) {
        if (Is()) {
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.Is(), 1);
        } else if (this.vZ != null) {
            com.bytedance.sdk.component.rJU.Is.vDE.Is.Is is = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM;
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.Eq(), 1);
            if (!this.vZ.hasMessages(1)) {
                if (i == 1) {
                    com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.rJU(), 1);
                } else if (i == 2) {
                    com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.EM(), 1);
                } else if (i == 3) {
                    com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(is.eV(), 1);
                }
                this.vZ.sendEmptyMessage(1);
            }
        }
    }

    private void vDE(List<Is> list) {
        this.Bm.addAll(list);
        this.Bm.size();
        eV YWK2 = Da.bTR().YWK();
        if (!(YWK2 == null || YWK2.eAq() == null)) {
            uQ = YWK2.eAq().vDE();
        }
        if (this.Bm.size() >= uQ) {
            if (this.vZ.hasMessages(11)) {
                this.vZ.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.Bm);
            this.Bm.clear();
            Is((List<Is>) arrayList, false, "max_size_dispatch");
            nO();
        } else if (this.eV.size() == 0) {
            Is(false);
            if (this.vZ.hasMessages(11)) {
                this.vZ.removeMessages(11);
            }
            if (this.vZ.hasMessages(1)) {
                this.vZ.removeMessages(1);
            }
            long j = (long) Dv;
            if (!(YWK2 == null || YWK2.eAq() == null)) {
                j = YWK2.eAq().Is();
            }
            this.vZ.sendEmptyMessageDelayed(11, j);
        } else {
            this.Bm.size();
        }
    }

    private void Is(Is is) {
        this.VH.set(0);
        com.bytedance.sdk.component.rJU.Is.vDE.EM em = com.bytedance.sdk.component.rJU.Is.vDE.EM.Is;
        if (em.vDE) {
            this.rJU = 5;
        } else if (em.Eq) {
            this.rJU = 7;
        } else {
            this.rJU = 4;
        }
        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.Dr(), 1);
        this.Is.Is(is, this.rJU);
        com.bytedance.sdk.component.rJU.Is.Eq.Is.bTR(is);
    }

    private void Is(List<Is> list, String str) {
        Is(str);
        Is(list, false, str);
        nO();
    }

    private void Is(List<Is> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.rJU.Is.Eq.Is.Is(list, this.eV.size());
            if (list.size() > 1 || com.bytedance.sdk.component.rJU.Is.Eq.Is.Eq()) {
                Is(list, "batchRead");
                return;
            }
            Is is = list.get(0);
            if (is == null) {
                return;
            }
            if (is.eV() == 1) {
                Is(list, "highPriority");
            } else if (is.EM() == 0 && is.eV() == 2) {
                if (is.vDE() == 3) {
                    Is(list, "version_v3");
                } else {
                    vDE(list);
                }
            } else if (is.EM() == 1) {
                Is(list, "stats");
            } else if (is.EM() == 3) {
                Is(list, "adType_v3");
            } else if (is.EM() == 2) {
                Is(list, "other");
            }
        } else {
            VH();
        }
    }

    private void vDE(List<Is> list, final boolean z, final long j) {
        int i;
        this.eAq.incrementAndGet();
        com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.vH(), 1);
        try {
            HashMap hashMap = new HashMap();
            for (Is next : list) {
                if (next == null) {
                    i = 0;
                } else {
                    i = next.nO();
                }
                if (hashMap.get(Integer.valueOf(i)) == null) {
                    hashMap.put(Integer.valueOf(i), new ArrayList());
                }
                ((List) hashMap.get(Integer.valueOf(i))).add(next);
            }
            for (Integer num : hashMap.keySet()) {
                if (!(num.intValue() == 0 || Da.bTR().Eq() == null)) {
                    if (Da.bTR().Eq().get(num) != null) {
                        Da.bTR().Eq().get(num).Is(list, new com.bytedance.sdk.component.rJU.Is.vDE.vDE() {
                            public void Is(List<Is> list) {
                                try {
                                    Eq.this.eAq.decrementAndGet();
                                    if (list != null && list.size() != 0) {
                                        int size = list.size();
                                        for (int i = 0; i < size; i++) {
                                            Is is = list.get(i);
                                            if (is != null) {
                                                Eq.this.Is(z, is.Is(), is.vDE(), j);
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                            }
                        });
                    }
                }
                this.EM.Is(list, new com.bytedance.sdk.component.rJU.Is.vDE.vDE() {
                    public void Is(List<Is> list) {
                        try {
                            Eq.this.eAq.decrementAndGet();
                            if (list != null && list.size() != 0) {
                                int size = list.size();
                                for (int i = 0; i < size; i++) {
                                    Is is = list.get(i);
                                    if (is != null) {
                                        Eq.this.Is(z, is.Is(), is.vDE(), j);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        } catch (Exception e) {
            e.getMessage();
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.Ayh(), 1);
            this.eAq.decrementAndGet();
        }
    }

    private void Is(String str) {
        if (this.vZ.hasMessages(11)) {
            this.vZ.removeMessages(11);
        }
        if (this.Bm.size() != 0) {
            ArrayList arrayList = new ArrayList(this.Bm);
            this.Bm.clear();
            Is((List<Is>) arrayList, false, "before_".concat(String.valueOf(str)));
            nO();
            arrayList.size();
        }
    }

    private void Is(List<Is> list, boolean z, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.rJU.Is.Eq.Is.Is(list, this.rJU, str);
        com.bytedance.sdk.component.rJU.Is.vDE.Eq Da2 = Da.bTR().Da();
        this.EM = Da2;
        if (Da2 != null) {
            vDE(list, z, currentTimeMillis);
        } else {
            Is(list, z, currentTimeMillis);
        }
    }

    private void Is(List<Is> list, boolean z, long j) {
        eV YWK2 = Da.bTR().YWK();
        if (YWK2 != null) {
            Executor eV2 = YWK2.eV();
            if (list.get(0).eV() == 1) {
                eV2 = YWK2.EM();
            }
            if (eV2 != null) {
                this.eAq.incrementAndGet();
                final List<Is> list2 = list;
                final boolean z2 = z;
                final long j2 = j;
                eV2.execute(new com.bytedance.sdk.component.rJU.Is.eV.eV("csj_log_upload") {
                    public void run() {
                        Eq eq = Eq.this;
                        eq.Is((List<Is>) list2, z2, j2, eq.rJU);
                    }
                });
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(List<Is> list, boolean z, long j, int i) {
        vDE Is2;
        try {
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.vH(), 1);
            if (list.get(0).EM() == 0) {
                Is2 = Da.eV().Is(list);
                Is(Is2, list);
                if (Is2 != null) {
                    com.bytedance.sdk.component.rJU.Is.Eq.Is.Is(list, Is2.EM);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (Is bTR2 : list) {
                    jSONArray.put(bTR2.bTR());
                }
                jSONObject.put("stats_list", jSONArray);
                Is2 = Da.eV().Is(jSONObject);
            }
        } catch (Exception e) {
            e.getMessage();
        } catch (Throwable th) {
            th.getMessage();
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(com.bytedance.sdk.component.rJU.Is.vDE.EM.EM.Ayh(), 1);
            this.eAq.decrementAndGet();
            return;
        }
        vDE vde = Is2;
        this.eAq.decrementAndGet();
        Is(z, vde, list, j);
    }

    private void Is(vDE vde, List<Is> list) {
        if (vde != null && vde.Is) {
            List<Object> Is2 = com.bytedance.sdk.component.rJU.Is.vDE.Is();
            if (list != null && Is2 != null && Is2.size() != 0) {
                for (Is next : list) {
                    if (next.eV() == 1) {
                        com.bytedance.sdk.component.rJU.Is.Eq.Is.Is(next);
                        com.bytedance.sdk.component.rJU.Is.Eq.Is.eV(next);
                        Iterator<Object> it2 = Is2.iterator();
                        while (it2.hasNext()) {
                            it2.next();
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(boolean z, vDE vde, List<Is> list, long j) {
        if (!z && vde != null) {
            int i = vde.vDE;
            int i2 = -2;
            if (vde.eV) {
                i = -1;
            } else if (i < 0) {
                i = -2;
            }
            if (i == 510 || i == 511) {
                i = -2;
            }
            if (vde.Is || ((i < 500 || i >= 509) && i <= 513)) {
                i2 = i;
            }
            if (list != null) {
                list.size();
                this.eAq.get();
            }
            Is(i2, list, j);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00ee, code lost:
        r5.eV.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00f3, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e8 A[Catch:{ all -> 0x0040 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(int r6, java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is> r7, long r8) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.Eq
            monitor-enter(r0)
            if (r7 == 0) goto L_0x00f4
            android.os.Handler r1 = r5.vZ     // Catch:{ all -> 0x0040 }
            if (r1 != 0) goto L_0x000b
            goto L_0x00f4
        L_0x000b:
            com.bytedance.sdk.component.rJU.Is.Eq.Is.Is((int) r6, (java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is>) r7, (long) r8)     // Catch:{ all -> 0x0040 }
            com.bytedance.sdk.component.rJU.Is.Is.EM r8 = r5.Is     // Catch:{ all -> 0x0040 }
            r8.Is((int) r6, (java.util.List<com.bytedance.sdk.component.rJU.Is.EM.Is>) r7)     // Catch:{ all -> 0x0040 }
            com.bytedance.sdk.component.rJU.Is.Da r7 = com.bytedance.sdk.component.rJU.Is.Da.bTR()     // Catch:{ all -> 0x0040 }
            r7.YWK()     // Catch:{ all -> 0x0040 }
            r7 = -2
            r8 = 1
            r9 = 3
            r1 = 0
            r2 = 2
            if (r6 == r7) goto L_0x00af
            r7 = -1
            if (r6 == r7) goto L_0x006a
            if (r6 == 0) goto L_0x00af
            r7 = 200(0xc8, float:2.8E-43)
            if (r6 == r7) goto L_0x006a
            r7 = 509(0x1fd, float:7.13E-43)
            if (r6 == r7) goto L_0x0030
            goto L_0x00e4
        L_0x0030:
            com.bytedance.sdk.component.rJU.Is.vDE.EM r6 = com.bytedance.sdk.component.rJU.Is.vDE.EM.Is     // Catch:{ all -> 0x0040 }
            r6.vDE = r8     // Catch:{ all -> 0x0040 }
            r6.Eq = r1     // Catch:{ all -> 0x0040 }
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            boolean r6 = r6.hasMessages(r2)     // Catch:{ all -> 0x0040 }
            if (r6 == 0) goto L_0x0043
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            return
        L_0x0040:
            r6 = move-exception
            goto L_0x00f6
        L_0x0043:
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0040 }
            long r3 = r5.bTR     // Catch:{ all -> 0x0040 }
            long r6 = r6 - r3
            r3 = 30000(0x7530, double:1.4822E-319)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L_0x0052
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            return
        L_0x0052:
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0040 }
            r5.bTR = r6     // Catch:{ all -> 0x0040 }
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            boolean r6 = r6.hasMessages(r9)     // Catch:{ all -> 0x0040 }
            if (r6 == 0) goto L_0x0065
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            r6.removeMessages(r9)     // Catch:{ all -> 0x0040 }
        L_0x0065:
            r5.Is((int) r2, (long) r3)     // Catch:{ all -> 0x0040 }
            goto L_0x00e4
        L_0x006a:
            com.bytedance.sdk.component.rJU.Is.vDE.EM r6 = com.bytedance.sdk.component.rJU.Is.vDE.EM.Is     // Catch:{ all -> 0x0040 }
            boolean r7 = r6.vDE     // Catch:{ all -> 0x0040 }
            if (r7 != 0) goto L_0x0074
            boolean r7 = r6.Eq     // Catch:{ all -> 0x0040 }
            if (r7 == 0) goto L_0x00e4
        L_0x0074:
            r6.vDE = r1     // Catch:{ all -> 0x0040 }
            r6.Eq = r1     // Catch:{ all -> 0x0040 }
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            boolean r6 = r6.hasMessages(r2)     // Catch:{ all -> 0x0040 }
            if (r6 == 0) goto L_0x0085
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            r6.removeMessages(r2)     // Catch:{ all -> 0x0040 }
        L_0x0085:
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            boolean r6 = r6.hasMessages(r9)     // Catch:{ all -> 0x0040 }
            if (r6 == 0) goto L_0x0092
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            r6.removeMessages(r9)     // Catch:{ all -> 0x0040 }
        L_0x0092:
            r6 = 0
            r5.Da = r6     // Catch:{ all -> 0x0040 }
            r5.bTR = r6     // Catch:{ all -> 0x0040 }
            java.util.concurrent.atomic.AtomicInteger r6 = r5.sWS     // Catch:{ all -> 0x0040 }
            r6.set(r1)     // Catch:{ all -> 0x0040 }
            java.util.concurrent.atomic.AtomicInteger r6 = r5.YWK     // Catch:{ all -> 0x0040 }
            r6.set(r1)     // Catch:{ all -> 0x0040 }
            com.bytedance.sdk.component.rJU.Is.vDE.Is.Is r6 = com.bytedance.sdk.component.rJU.Is.vDE.EM.EM     // Catch:{ all -> 0x0040 }
            java.util.concurrent.atomic.AtomicLong r6 = r6.Vf()     // Catch:{ all -> 0x0040 }
            com.bytedance.sdk.component.rJU.Is.Eq.vDE.Is(r6, r8)     // Catch:{ all -> 0x0040 }
            r5.Eq(r2)     // Catch:{ all -> 0x0040 }
            goto L_0x00e4
        L_0x00af:
            com.bytedance.sdk.component.rJU.Is.vDE.EM r6 = com.bytedance.sdk.component.rJU.Is.vDE.EM.Is     // Catch:{ all -> 0x0040 }
            r6.vDE = r1     // Catch:{ all -> 0x0040 }
            r6.Eq = r8     // Catch:{ all -> 0x0040 }
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            boolean r6 = r6.hasMessages(r9)     // Catch:{ all -> 0x0040 }
            if (r6 == 0) goto L_0x00bf
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            return
        L_0x00bf:
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0040 }
            long r3 = r5.Da     // Catch:{ all -> 0x0040 }
            long r6 = r6 - r3
            r3 = 15000(0x3a98, double:7.411E-320)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L_0x00ce
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            return
        L_0x00ce:
            long r6 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0040 }
            r5.Da = r6     // Catch:{ all -> 0x0040 }
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            boolean r6 = r6.hasMessages(r2)     // Catch:{ all -> 0x0040 }
            if (r6 == 0) goto L_0x00e1
            android.os.Handler r6 = r5.vZ     // Catch:{ all -> 0x0040 }
            r6.removeMessages(r2)     // Catch:{ all -> 0x0040 }
        L_0x00e1:
            r5.Is((int) r9, (long) r3)     // Catch:{ all -> 0x0040 }
        L_0x00e4:
            int r6 = r5.rJU     // Catch:{ all -> 0x0040 }
            if (r6 != r2) goto L_0x00ed
            java.lang.Object r6 = r5.Eq     // Catch:{ all -> 0x0040 }
            r6.notify()     // Catch:{ all -> 0x0040 }
        L_0x00ed:
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            java.util.concurrent.PriorityBlockingQueue<com.bytedance.sdk.component.rJU.Is.EM.Is> r6 = r5.eV
            r6.size()
            return
        L_0x00f4:
            monitor-exit(r0)     // Catch:{ all -> 0x0040 }
            return
        L_0x00f6:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.rJU.Is.vDE.Eq.Eq.Is(int, java.util.List, long):void");
    }

    public void Is(int i, long j) {
        if (this.vZ != null) {
            Message obtain = Message.obtain();
            obtain.what = i;
            if (i == 2) {
                this.vZ.sendMessageDelayed(obtain, ((long) (((this.sWS.incrementAndGet() - 1) % 4) + 1)) * j);
            } else if (i == 3) {
                this.vZ.sendMessageDelayed(obtain, ((long) (((this.YWK.incrementAndGet() - 1) % 4) + 1)) * j);
            }
        }
    }
}
