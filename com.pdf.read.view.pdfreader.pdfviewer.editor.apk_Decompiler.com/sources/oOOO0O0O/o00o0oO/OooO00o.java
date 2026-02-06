package oOOO0O0O.o00o0Oo;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.impl.model.WorkSpec;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2845SJowARcXwM;
import oOOO0O0O.o00o0Oo0.C2846Wja3o2vx62;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oO0.C2912HISPj7KHQ7;
import oOOO0O0O.o00o0oO0.C2914eyd3OXAZgV;
import oOOO0O0O.o00o0oOO.C2927OooOO0;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

public final class OooO00o implements C2806DxDJysLV5r, C2912HISPj7KHQ7 {
    private static final String FOREGROUND_WAKELOCK_TAG = "ProcessorForegroundLck";
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("Processor");
    private Context mAppContext;
    private Set<String> mCancelledIds;
    private C2846Wja3o2vx62 mConfiguration;
    private Map<String, C2813OooOOOo> mEnqueuedWorkMap = new HashMap();
    private PowerManager.WakeLock mForegroundLock;
    private Map<String, C2813OooOOOo> mForegroundWorkMap = new HashMap();
    private final Object mLock;
    private final List<C2806DxDJysLV5r> mOuterListeners;
    private List<OooO0OO> mSchedulers;
    private WorkDatabase mWorkDatabase;
    private Map<String, Set<C2809OooO0o0>> mWorkRuns;
    private C2950HISPj7KHQ7 mWorkTaskExecutor;

    public OooO00o(Context context, C2846Wja3o2vx62 wja3o2vx62, C2951Wja3o2vx62 wja3o2vx622, WorkDatabase workDatabase, List list) {
        this.mAppContext = context;
        this.mConfiguration = wja3o2vx62;
        this.mWorkTaskExecutor = wja3o2vx622;
        this.mWorkDatabase = workDatabase;
        this.mSchedulers = list;
        this.mCancelledIds = new HashSet();
        this.mOuterListeners = new ArrayList();
        this.mForegroundLock = null;
        this.mLock = new Object();
        this.mWorkRuns = new HashMap();
    }

    public static boolean BsUTWEAMAI(String str, C2813OooOOOo oooOOOo) {
        if (oooOOOo != null) {
            oooOOOo.Wja3o2vx62();
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str2 = TAG;
            BsUTWEAMAI.HISPj7KHQ7(str2, "WorkerWrapper interrupted for " + str);
            return true;
        }
        C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
        String str3 = TAG;
        BsUTWEAMAI2.HISPj7KHQ7(str3, "WorkerWrapper could not be found for " + str);
        return false;
    }

    public final WorkSpec DxDJysLV5r(String str) {
        synchronized (this.mLock) {
            try {
                C2813OooOOOo oooOOOo = this.mForegroundWorkMap.get(str);
                if (oooOOOo == null) {
                    oooOOOo = this.mEnqueuedWorkMap.get(str);
                }
                if (oooOOOo == null) {
                    return null;
                }
                WorkSpec workSpec = oooOOOo.o0000OO;
                return workSpec;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO00o(String str, C2845SJowARcXwM sJowARcXwM) {
        synchronized (this.mLock) {
            try {
                C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                String str2 = TAG;
                BsUTWEAMAI.R7N8DF4OVS(str2, "Moving WorkSpec (" + str + ") to the foreground");
                C2813OooOOOo remove = this.mEnqueuedWorkMap.remove(str);
                if (remove != null) {
                    if (this.mForegroundLock == null) {
                        PowerManager.WakeLock Wja3o2vx62 = C2927OooOO0.Wja3o2vx62(this.mAppContext, FOREGROUND_WAKELOCK_TAG);
                        this.mForegroundLock = Wja3o2vx62;
                        Wja3o2vx62.acquire();
                    }
                    this.mForegroundWorkMap.put(str, remove);
                    Wja3o2vx62.startForegroundService(this.mAppContext, C2914eyd3OXAZgV.BsUTWEAMAI(this.mAppContext, C8258OooOO0.OooOo0O(remove.o0000OO), sJowARcXwM));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00a4, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO0O0(oOOO0O0O.o00o0Oo.C2809OooO0o0 r13, oOOO0O0O.o00o0Oo0.C2841OooOo0 r14) {
        /*
            r12 = this;
            java.lang.String r0 = "Work "
            oOOO0O0O.o00o0oO.OyIbF7L6XB r1 = r13.HISPj7KHQ7()
            java.lang.String r2 = r1.Wja3o2vx62()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            androidx.work.impl.WorkDatabase r3 = r12.mWorkDatabase
            oOOO0O0O.o00o0Oo.cWbN6pumKk r4 = new oOOO0O0O.o00o0Oo.cWbN6pumKk
            r5 = 0
            r4.<init>(r12, r5, r10, r2)
            java.lang.Object r3 = r3.OooOo00(r4)
            r9 = r3
            androidx.work.impl.model.WorkSpec r9 = (androidx.work.impl.model.WorkSpec) r9
            r3 = 0
            if (r9 != 0) goto L_0x0049
            oOOO0O0O.o00o0Oo0.OooO0oo r13 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()
            java.lang.String r14 = TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Didn't find WorkSpec for id "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r13.OooO0O0(r14, r0)
            oOOO0O0O.o00o0oo0.HISPj7KHQ7 r13 = r12.mWorkTaskExecutor
            oOOO0O0O.o00o0oo0.Wja3o2vx62 r13 = (oOOO0O0O.o00o0oo0.C2951Wja3o2vx62) r13
            java.util.concurrent.Executor r13 = r13.Wja3o2vx62()
            oOOO0O0O.o00o0Oo.SJowARcXwM r14 = new oOOO0O0O.o00o0Oo.SJowARcXwM
            r14.<init>(r12, r1)
            r13.execute(r14)
            return r3
        L_0x0049:
            java.lang.Object r11 = r12.mLock
            monitor-enter(r11)
            boolean r4 = r12.cWbN6pumKk(r2)     // Catch:{ all -> 0x0090 }
            if (r4 == 0) goto L_0x00a5
            java.util.Map<java.lang.String, java.util.Set<oOOO0O0O.o00o0Oo.OooO0o0>> r14 = r12.mWorkRuns     // Catch:{ all -> 0x0090 }
            java.lang.Object r14 = r14.get(r2)     // Catch:{ all -> 0x0090 }
            java.util.Set r14 = (java.util.Set) r14     // Catch:{ all -> 0x0090 }
            java.util.Iterator r2 = r14.iterator()     // Catch:{ all -> 0x0090 }
            java.lang.Object r2 = r2.next()     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0Oo.OooO0o0 r2 = (oOOO0O0O.o00o0Oo.C2809OooO0o0) r2     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0oO.OyIbF7L6XB r2 = r2.HISPj7KHQ7()     // Catch:{ all -> 0x0090 }
            int r2 = r2.HISPj7KHQ7()     // Catch:{ all -> 0x0090 }
            int r4 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x0090 }
            if (r2 != r4) goto L_0x0093
            r14.add(r13)     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0Oo0.OooO0oo r13 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()     // Catch:{ all -> 0x0090 }
            java.lang.String r14 = TAG     // Catch:{ all -> 0x0090 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0090 }
            r2.<init>(r0)     // Catch:{ all -> 0x0090 }
            r2.append(r1)     // Catch:{ all -> 0x0090 }
            java.lang.String r0 = " is already enqueued for processing"
            r2.append(r0)     // Catch:{ all -> 0x0090 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0090 }
            r13.HISPj7KHQ7(r14, r0)     // Catch:{ all -> 0x0090 }
            goto L_0x00a3
        L_0x0090:
            r13 = move-exception
            goto L_0x0136
        L_0x0093:
            oOOO0O0O.o00o0oo0.HISPj7KHQ7 r13 = r12.mWorkTaskExecutor     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0oo0.Wja3o2vx62 r13 = (oOOO0O0O.o00o0oo0.C2951Wja3o2vx62) r13     // Catch:{ all -> 0x0090 }
            java.util.concurrent.Executor r13 = r13.Wja3o2vx62()     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0Oo.SJowARcXwM r14 = new oOOO0O0O.o00o0Oo.SJowARcXwM     // Catch:{ all -> 0x0090 }
            r14.<init>(r12, r1)     // Catch:{ all -> 0x0090 }
            r13.execute(r14)     // Catch:{ all -> 0x0090 }
        L_0x00a3:
            monitor-exit(r11)     // Catch:{ all -> 0x0090 }
            return r3
        L_0x00a5:
            int r0 = r9.Wja3o2vx62()     // Catch:{ all -> 0x0090 }
            int r4 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x0090 }
            if (r0 == r4) goto L_0x00c1
            oOOO0O0O.o00o0oo0.HISPj7KHQ7 r13 = r12.mWorkTaskExecutor     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0oo0.Wja3o2vx62 r13 = (oOOO0O0O.o00o0oo0.C2951Wja3o2vx62) r13     // Catch:{ all -> 0x0090 }
            java.util.concurrent.Executor r13 = r13.Wja3o2vx62()     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0Oo.SJowARcXwM r14 = new oOOO0O0O.o00o0Oo.SJowARcXwM     // Catch:{ all -> 0x0090 }
            r14.<init>(r12, r1)     // Catch:{ all -> 0x0090 }
            r13.execute(r14)     // Catch:{ all -> 0x0090 }
            monitor-exit(r11)     // Catch:{ all -> 0x0090 }
            return r3
        L_0x00c1:
            oOOO0O0O.o00o0Oo.OooOOOO r0 = new oOOO0O0O.o00o0Oo.OooOOOO     // Catch:{ all -> 0x0090 }
            android.content.Context r4 = r12.mAppContext     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0Oo0.Wja3o2vx62 r5 = r12.mConfiguration     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0oo0.HISPj7KHQ7 r6 = r12.mWorkTaskExecutor     // Catch:{ all -> 0x0090 }
            androidx.work.impl.WorkDatabase r8 = r12.mWorkDatabase     // Catch:{ all -> 0x0090 }
            r3 = r0
            r7 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0090 }
            java.util.List<oOOO0O0O.o00o0Oo.OooO0OO> r3 = r12.mSchedulers     // Catch:{ all -> 0x0090 }
            r0.cWbN6pumKk = r3     // Catch:{ all -> 0x0090 }
            if (r14 == 0) goto L_0x00d8
            r0.SJowARcXwM = r14     // Catch:{ all -> 0x0090 }
        L_0x00d8:
            oOOO0O0O.o00o0Oo.OooOOOo r14 = new oOOO0O0O.o00o0Oo.OooOOOo     // Catch:{ all -> 0x0090 }
            r14.<init>(r0)     // Catch:{ all -> 0x0090 }
            androidx.work.impl.utils.futures.Wja3o2vx62 r0 = r14.o0000Oo     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0Oo.OyIbF7L6XB r3 = new oOOO0O0O.o00o0Oo.OyIbF7L6XB     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0oO.OyIbF7L6XB r4 = r13.HISPj7KHQ7()     // Catch:{ all -> 0x0090 }
            r3.<init>(r12, r4, r0)     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0oo0.HISPj7KHQ7 r4 = r12.mWorkTaskExecutor     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0oo0.Wja3o2vx62 r4 = (oOOO0O0O.o00o0oo0.C2951Wja3o2vx62) r4     // Catch:{ all -> 0x0090 }
            java.util.concurrent.Executor r4 = r4.Wja3o2vx62()     // Catch:{ all -> 0x0090 }
            r0.addListener(r3, r4)     // Catch:{ all -> 0x0090 }
            java.util.Map<java.lang.String, oOOO0O0O.o00o0Oo.OooOOOo> r0 = r12.mEnqueuedWorkMap     // Catch:{ all -> 0x0090 }
            r0.put(r2, r14)     // Catch:{ all -> 0x0090 }
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ all -> 0x0090 }
            r0.<init>()     // Catch:{ all -> 0x0090 }
            r0.add(r13)     // Catch:{ all -> 0x0090 }
            java.util.Map<java.lang.String, java.util.Set<oOOO0O0O.o00o0Oo.OooO0o0>> r13 = r12.mWorkRuns     // Catch:{ all -> 0x0090 }
            r13.put(r2, r0)     // Catch:{ all -> 0x0090 }
            monitor-exit(r11)     // Catch:{ all -> 0x0090 }
            oOOO0O0O.o00o0oo0.HISPj7KHQ7 r13 = r12.mWorkTaskExecutor
            oOOO0O0O.o00o0oo0.Wja3o2vx62 r13 = (oOOO0O0O.o00o0oo0.C2951Wja3o2vx62) r13
            oOOO0O0O.o00o0oOO.OooO0oO r13 = r13.eyd3OXAZgV()
            r13.execute(r14)
            oOOO0O0O.o00o0Oo0.OooO0oo r13 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()
            java.lang.String r14 = TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<oOOO0O0O.o00o0Oo.OooO00o> r2 = oOOO0O0O.o00o0Oo.OooO00o.class
            java.lang.String r2 = r2.getSimpleName()
            r0.append(r2)
            java.lang.String r2 = ": processing "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r13.HISPj7KHQ7(r14, r0)
            r13 = 1
            return r13
        L_0x0136:
            monitor-exit(r11)     // Catch:{ all -> 0x0090 }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0Oo.OooO00o.OooO0O0(oOOO0O0O.o00o0Oo.OooO0o0, oOOO0O0O.o00o0Oo0.OooOo0):boolean");
    }

    public final void OooO0OO(String str) {
        C2813OooOOOo remove;
        boolean z;
        synchronized (this.mLock) {
            try {
                C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                String str2 = TAG;
                BsUTWEAMAI.HISPj7KHQ7(str2, "Processor cancelling " + str);
                this.mCancelledIds.add(str);
                remove = this.mForegroundWorkMap.remove(str);
                z = remove != null;
                if (remove == null) {
                    remove = this.mEnqueuedWorkMap.remove(str);
                }
                if (remove != null) {
                    this.mWorkRuns.remove(str);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        BsUTWEAMAI(str, remove);
        if (z) {
            OooO0o0();
        }
    }

    public final void OooO0Oo(String str) {
        synchronized (this.mLock) {
            this.mForegroundWorkMap.remove(str);
            OooO0o0();
        }
    }

    public final boolean OooO0o(C2809OooO0o0 oooO0o0) {
        C2813OooOOOo remove;
        String Wja3o2vx62 = oooO0o0.HISPj7KHQ7().Wja3o2vx62();
        synchronized (this.mLock) {
            try {
                C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                String str = TAG;
                BsUTWEAMAI.HISPj7KHQ7(str, "Processor stopping foreground work " + Wja3o2vx62);
                remove = this.mForegroundWorkMap.remove(Wja3o2vx62);
                if (remove != null) {
                    this.mWorkRuns.remove(Wja3o2vx62);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return BsUTWEAMAI(Wja3o2vx62, remove);
    }

    public final void OooO0o0() {
        synchronized (this.mLock) {
            try {
                if (!(!this.mForegroundWorkMap.isEmpty())) {
                    Context context = this.mAppContext;
                    String str = C2914eyd3OXAZgV.o0000OoO;
                    Intent intent = new Intent(context, SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    this.mAppContext.startService(intent);
                    PowerManager.WakeLock wakeLock = this.mForegroundLock;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.mForegroundLock = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean OooO0oO(C2809OooO0o0 oooO0o0) {
        String Wja3o2vx62 = oooO0o0.HISPj7KHQ7().Wja3o2vx62();
        synchronized (this.mLock) {
            try {
                C2813OooOOOo remove = this.mEnqueuedWorkMap.remove(Wja3o2vx62);
                if (remove == null) {
                    C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                    String str = TAG;
                    BsUTWEAMAI.HISPj7KHQ7(str, "WorkerWrapper could not be found for " + Wja3o2vx62);
                    return false;
                }
                Set set = this.mWorkRuns.get(Wja3o2vx62);
                if (set != null) {
                    if (set.contains(oooO0o0)) {
                        C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
                        String str2 = TAG;
                        BsUTWEAMAI2.HISPj7KHQ7(str2, "Processor stopping background work " + Wja3o2vx62);
                        this.mWorkRuns.remove(Wja3o2vx62);
                        return BsUTWEAMAI(Wja3o2vx62, remove);
                    }
                }
                return false;
            } finally {
            }
        }
    }

    public final void OyIbF7L6XB(C2806DxDJysLV5r dxDJysLV5r) {
        synchronized (this.mLock) {
            this.mOuterListeners.remove(dxDJysLV5r);
        }
    }

    public final boolean R7N8DF4OVS(String str) {
        boolean contains;
        synchronized (this.mLock) {
            contains = this.mCancelledIds.contains(str);
        }
        return contains;
    }

    public final boolean SJowARcXwM(String str) {
        boolean containsKey;
        synchronized (this.mLock) {
            containsKey = this.mForegroundWorkMap.containsKey(str);
        }
        return containsKey;
    }

    public final void Wja3o2vx62(C2904OyIbF7L6XB oyIbF7L6XB, boolean z) {
        synchronized (this.mLock) {
            try {
                C2813OooOOOo oooOOOo = this.mEnqueuedWorkMap.get(oyIbF7L6XB.Wja3o2vx62());
                if (oooOOOo != null && oyIbF7L6XB.equals(C8258OooOO0.OooOo0O(oooOOOo.o0000OO))) {
                    this.mEnqueuedWorkMap.remove(oyIbF7L6XB.Wja3o2vx62());
                }
                C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                String str = TAG;
                BsUTWEAMAI.HISPj7KHQ7(str, OooO00o.class.getSimpleName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + oyIbF7L6XB.Wja3o2vx62() + " executed; reschedule = " + z);
                for (C2806DxDJysLV5r Wja3o2vx62 : this.mOuterListeners) {
                    Wja3o2vx62.Wja3o2vx62(oyIbF7L6XB, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean cWbN6pumKk(String str) {
        boolean z;
        synchronized (this.mLock) {
            try {
                if (!this.mEnqueuedWorkMap.containsKey(str)) {
                    if (!this.mForegroundWorkMap.containsKey(str)) {
                        z = false;
                    }
                }
                z = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void eyd3OXAZgV(C2806DxDJysLV5r dxDJysLV5r) {
        synchronized (this.mLock) {
            this.mOuterListeners.add(dxDJysLV5r);
        }
    }
}
