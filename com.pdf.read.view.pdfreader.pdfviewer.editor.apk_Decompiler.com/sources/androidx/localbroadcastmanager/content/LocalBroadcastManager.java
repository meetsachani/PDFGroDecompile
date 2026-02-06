package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.OooOO0.SJowARcXwM;
import oOOO0O0O.o00oOoo.C3172HISPj7KHQ7;

public final class LocalBroadcastManager {
    private static final boolean DEBUG = false;
    static final int MSG_EXEC_PENDING_BROADCASTS = 1;
    private static final String TAG = "LocalBroadcastManager";
    private static LocalBroadcastManager mInstance;
    private static final Object mLock = new Object();
    private final HashMap<String, ArrayList<C3172HISPj7KHQ7>> mActions = new HashMap<>();
    private final Context mAppContext;
    private final Handler mHandler;
    private final ArrayList<Wja3o2vx62> mPendingBroadcasts = new ArrayList<>();
    private final HashMap<BroadcastReceiver, ArrayList<C3172HISPj7KHQ7>> mReceivers = new HashMap<>();

    private LocalBroadcastManager(Context context) {
        this.mAppContext = context;
        this.mHandler = new SJowARcXwM(this, context.getMainLooper(), 2);
    }

    public static LocalBroadcastManager getInstance(Context context) {
        LocalBroadcastManager localBroadcastManager;
        synchronized (mLock) {
            try {
                if (mInstance == null) {
                    mInstance = new LocalBroadcastManager(context.getApplicationContext());
                }
                localBroadcastManager = mInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return localBroadcastManager;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        if (r3 >= r1) goto L_0x0000;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        r4 = r2[r3];
        r5 = ((java.util.ArrayList) r4.o0000OOO).size();
        r6 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002b, code lost:
        if (r6 >= r5) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002d, code lost:
        r7 = (oOOO0O0O.o00oOoo.C3172HISPj7KHQ7) ((java.util.ArrayList) r4.o0000OOO).get(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0039, code lost:
        if (r7.DxDJysLV5r != false) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003b, code lost:
        r7.Wja3o2vx62.onReceive(r10.mAppContext, (android.content.Intent) r4.o0000OO);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0046, code lost:
        r6 = r6 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0049, code lost:
        r3 = r3 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void executePendingBroadcasts() {
        /*
            r10 = this;
        L_0x0000:
            java.util.HashMap<android.content.BroadcastReceiver, java.util.ArrayList<oOOO0O0O.o00oOoo.HISPj7KHQ7>> r0 = r10.mReceivers
            monitor-enter(r0)
            java.util.ArrayList<com.moloco.sdk.acm.eventprocessing.Wja3o2vx62> r1 = r10.mPendingBroadcasts     // Catch:{ all -> 0x000d }
            int r1 = r1.size()     // Catch:{ all -> 0x000d }
            if (r1 > 0) goto L_0x000f
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            return
        L_0x000d:
            r1 = move-exception
            goto L_0x004c
        L_0x000f:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62[] r2 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62[r1]     // Catch:{ all -> 0x000d }
            java.util.ArrayList<com.moloco.sdk.acm.eventprocessing.Wja3o2vx62> r3 = r10.mPendingBroadcasts     // Catch:{ all -> 0x000d }
            r3.toArray(r2)     // Catch:{ all -> 0x000d }
            java.util.ArrayList<com.moloco.sdk.acm.eventprocessing.Wja3o2vx62> r3 = r10.mPendingBroadcasts     // Catch:{ all -> 0x000d }
            r3.clear()     // Catch:{ all -> 0x000d }
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            r0 = 0
            r3 = r0
        L_0x001e:
            if (r3 >= r1) goto L_0x0000
            r4 = r2[r3]
            java.lang.Object r5 = r4.o0000OOO
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r5 = r5.size()
            r6 = r0
        L_0x002b:
            if (r6 >= r5) goto L_0x0049
            java.lang.Object r7 = r4.o0000OOO
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.lang.Object r7 = r7.get(r6)
            oOOO0O0O.o00oOoo.HISPj7KHQ7 r7 = (oOOO0O0O.o00oOoo.C3172HISPj7KHQ7) r7
            boolean r8 = r7.DxDJysLV5r
            if (r8 != 0) goto L_0x0046
            android.content.BroadcastReceiver r7 = r7.Wja3o2vx62
            android.content.Context r8 = r10.mAppContext
            java.lang.Object r9 = r4.o0000OO
            android.content.Intent r9 = (android.content.Intent) r9
            r7.onReceive(r8, r9)
        L_0x0046:
            int r6 = r6 + 1
            goto L_0x002b
        L_0x0049:
            int r3 = r3 + 1
            goto L_0x001e
        L_0x004c:
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.localbroadcastmanager.content.LocalBroadcastManager.executePendingBroadcasts():void");
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.mReceivers) {
            try {
                C3172HISPj7KHQ7 hISPj7KHQ7 = new C3172HISPj7KHQ7(broadcastReceiver, intentFilter);
                ArrayList arrayList = this.mReceivers.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.mReceivers.put(broadcastReceiver, arrayList);
                }
                arrayList.add(hISPj7KHQ7);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList arrayList2 = this.mActions.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.mActions.put(action, arrayList2);
                    }
                    arrayList2.add(hISPj7KHQ7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x016a, code lost:
        return r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x016f, code lost:
        return r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean sendBroadcast(android.content.Intent r23) {
        /*
            r22 = this;
            r1 = r22
            r0 = r23
            java.lang.String r2 = "Action list: "
            java.lang.String r3 = "Resolving type "
            java.util.HashMap<android.content.BroadcastReceiver, java.util.ArrayList<oOOO0O0O.o00oOoo.HISPj7KHQ7>> r4 = r1.mReceivers
            monitor-enter(r4)
            java.lang.String r12 = r23.getAction()     // Catch:{ all -> 0x0058 }
            android.content.Context r5 = r1.mAppContext     // Catch:{ all -> 0x0058 }
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch:{ all -> 0x0058 }
            java.lang.String r13 = r0.resolveTypeIfNeeded(r5)     // Catch:{ all -> 0x0058 }
            android.net.Uri r14 = r23.getData()     // Catch:{ all -> 0x0058 }
            java.lang.String r15 = r23.getScheme()     // Catch:{ all -> 0x0058 }
            java.util.Set r16 = r23.getCategories()     // Catch:{ all -> 0x0058 }
            int r5 = r23.getFlags()     // Catch:{ all -> 0x0058 }
            r5 = r5 & 8
            r11 = 0
            r10 = 1
            if (r5 == 0) goto L_0x0032
            r17 = r10
            goto L_0x0034
        L_0x0032:
            r17 = r11
        L_0x0034:
            if (r17 == 0) goto L_0x005b
            java.lang.String r5 = "LocalBroadcastManager"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0058 }
            r6.<init>(r3)     // Catch:{ all -> 0x0058 }
            r6.append(r13)     // Catch:{ all -> 0x0058 }
            java.lang.String r3 = " scheme "
            r6.append(r3)     // Catch:{ all -> 0x0058 }
            r6.append(r15)     // Catch:{ all -> 0x0058 }
            java.lang.String r3 = " of intent "
            r6.append(r3)     // Catch:{ all -> 0x0058 }
            r6.append(r0)     // Catch:{ all -> 0x0058 }
            java.lang.String r3 = r6.toString()     // Catch:{ all -> 0x0058 }
            android.util.Log.v(r5, r3)     // Catch:{ all -> 0x0058 }
            goto L_0x005b
        L_0x0058:
            r0 = move-exception
            goto L_0x0170
        L_0x005b:
            java.util.HashMap<java.lang.String, java.util.ArrayList<oOOO0O0O.o00oOoo.HISPj7KHQ7>> r3 = r1.mActions     // Catch:{ all -> 0x0058 }
            java.lang.String r5 = r23.getAction()     // Catch:{ all -> 0x0058 }
            java.lang.Object r3 = r3.get(r5)     // Catch:{ all -> 0x0058 }
            java.util.ArrayList r3 = (java.util.ArrayList) r3     // Catch:{ all -> 0x0058 }
            if (r3 == 0) goto L_0x016d
            if (r17 == 0) goto L_0x007c
            java.lang.String r5 = "LocalBroadcastManager"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0058 }
            r6.<init>(r2)     // Catch:{ all -> 0x0058 }
            r6.append(r3)     // Catch:{ all -> 0x0058 }
            java.lang.String r2 = r6.toString()     // Catch:{ all -> 0x0058 }
            android.util.Log.v(r5, r2)     // Catch:{ all -> 0x0058 }
        L_0x007c:
            r2 = 0
            r9 = r11
        L_0x007e:
            int r5 = r3.size()     // Catch:{ all -> 0x0058 }
            if (r9 >= r5) goto L_0x013a
            java.lang.Object r5 = r3.get(r9)     // Catch:{ all -> 0x0058 }
            r8 = r5
            oOOO0O0O.o00oOoo.HISPj7KHQ7 r8 = (oOOO0O0O.o00oOoo.C3172HISPj7KHQ7) r8     // Catch:{ all -> 0x0058 }
            if (r17 == 0) goto L_0x00a5
            java.lang.String r5 = "LocalBroadcastManager"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0058 }
            r6.<init>()     // Catch:{ all -> 0x0058 }
            java.lang.String r7 = "Matching against filter "
            r6.append(r7)     // Catch:{ all -> 0x0058 }
            android.content.IntentFilter r7 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0058 }
            r6.append(r7)     // Catch:{ all -> 0x0058 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0058 }
            android.util.Log.v(r5, r6)     // Catch:{ all -> 0x0058 }
        L_0x00a5:
            boolean r5 = r8.eyd3OXAZgV     // Catch:{ all -> 0x0058 }
            if (r5 == 0) goto L_0x00bb
            if (r17 == 0) goto L_0x00b2
            java.lang.String r5 = "LocalBroadcastManager"
            java.lang.String r6 = "  Filter's target already added"
            android.util.Log.v(r5, r6)     // Catch:{ all -> 0x0058 }
        L_0x00b2:
            r19 = r3
            r20 = r9
            r21 = r12
            r12 = r10
            goto L_0x0130
        L_0x00bb:
            android.content.IntentFilter r5 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0058 }
            java.lang.String r18 = "LocalBroadcastManager"
            r6 = r12
            r7 = r13
            r19 = r3
            r3 = r8
            r8 = r15
            r20 = r9
            r9 = r14
            r21 = r12
            r12 = r10
            r10 = r16
            r11 = r18
            int r5 = r5.match(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0058 }
            if (r5 < 0) goto L_0x00fe
            if (r17 == 0) goto L_0x00f1
            java.lang.String r6 = "LocalBroadcastManager"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0058 }
            r7.<init>()     // Catch:{ all -> 0x0058 }
            java.lang.String r8 = "  Filter matched!  match=0x"
            r7.append(r8)     // Catch:{ all -> 0x0058 }
            java.lang.String r5 = java.lang.Integer.toHexString(r5)     // Catch:{ all -> 0x0058 }
            r7.append(r5)     // Catch:{ all -> 0x0058 }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x0058 }
            android.util.Log.v(r6, r5)     // Catch:{ all -> 0x0058 }
        L_0x00f1:
            if (r2 != 0) goto L_0x00f8
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0058 }
            r2.<init>()     // Catch:{ all -> 0x0058 }
        L_0x00f8:
            r2.add(r3)     // Catch:{ all -> 0x0058 }
            r3.eyd3OXAZgV = r12     // Catch:{ all -> 0x0058 }
            goto L_0x0130
        L_0x00fe:
            if (r17 == 0) goto L_0x0130
            r3 = -4
            if (r5 == r3) goto L_0x0118
            r3 = -3
            if (r5 == r3) goto L_0x0115
            r3 = -2
            if (r5 == r3) goto L_0x0112
            r3 = -1
            if (r5 == r3) goto L_0x010f
            java.lang.String r3 = "unknown reason"
            goto L_0x011a
        L_0x010f:
            java.lang.String r3 = "type"
            goto L_0x011a
        L_0x0112:
            java.lang.String r3 = "data"
            goto L_0x011a
        L_0x0115:
            java.lang.String r3 = "action"
            goto L_0x011a
        L_0x0118:
            java.lang.String r3 = "category"
        L_0x011a:
            java.lang.String r5 = "LocalBroadcastManager"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0058 }
            r6.<init>()     // Catch:{ all -> 0x0058 }
            java.lang.String r7 = "  Filter did not match: "
            r6.append(r7)     // Catch:{ all -> 0x0058 }
            r6.append(r3)     // Catch:{ all -> 0x0058 }
            java.lang.String r3 = r6.toString()     // Catch:{ all -> 0x0058 }
            android.util.Log.v(r5, r3)     // Catch:{ all -> 0x0058 }
        L_0x0130:
            int r9 = r20 + 1
            r10 = r12
            r3 = r19
            r12 = r21
            r11 = 0
            goto L_0x007e
        L_0x013a:
            r12 = r10
            if (r2 == 0) goto L_0x016b
            r11 = 0
        L_0x013e:
            int r3 = r2.size()     // Catch:{ all -> 0x0058 }
            if (r11 >= r3) goto L_0x0150
            java.lang.Object r3 = r2.get(r11)     // Catch:{ all -> 0x0058 }
            oOOO0O0O.o00oOoo.HISPj7KHQ7 r3 = (oOOO0O0O.o00oOoo.C3172HISPj7KHQ7) r3     // Catch:{ all -> 0x0058 }
            r5 = 0
            r3.eyd3OXAZgV = r5     // Catch:{ all -> 0x0058 }
            int r11 = r11 + 1
            goto L_0x013e
        L_0x0150:
            java.util.ArrayList<com.moloco.sdk.acm.eventprocessing.Wja3o2vx62> r3 = r1.mPendingBroadcasts     // Catch:{ all -> 0x0058 }
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r5 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62     // Catch:{ all -> 0x0058 }
            r6 = 17
            r5.<init>((int) r6, (java.lang.Object) r0, (java.lang.Object) r2)     // Catch:{ all -> 0x0058 }
            r3.add(r5)     // Catch:{ all -> 0x0058 }
            android.os.Handler r0 = r1.mHandler     // Catch:{ all -> 0x0058 }
            boolean r0 = r0.hasMessages(r12)     // Catch:{ all -> 0x0058 }
            if (r0 != 0) goto L_0x0169
            android.os.Handler r0 = r1.mHandler     // Catch:{ all -> 0x0058 }
            r0.sendEmptyMessage(r12)     // Catch:{ all -> 0x0058 }
        L_0x0169:
            monitor-exit(r4)     // Catch:{ all -> 0x0058 }
            return r12
        L_0x016b:
            r5 = 0
            goto L_0x016e
        L_0x016d:
            r5 = r11
        L_0x016e:
            monitor-exit(r4)     // Catch:{ all -> 0x0058 }
            return r5
        L_0x0170:
            monitor-exit(r4)     // Catch:{ all -> 0x0058 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.localbroadcastmanager.content.LocalBroadcastManager.sendBroadcast(android.content.Intent):boolean");
    }

    public void sendBroadcastSync(Intent intent) {
        if (sendBroadcast(intent)) {
            executePendingBroadcasts();
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.mReceivers) {
            try {
                ArrayList remove = this.mReceivers.remove(broadcastReceiver);
                if (remove != null) {
                    for (int size = remove.size() - 1; size >= 0; size--) {
                        C3172HISPj7KHQ7 hISPj7KHQ7 = (C3172HISPj7KHQ7) remove.get(size);
                        hISPj7KHQ7.DxDJysLV5r = true;
                        for (int i = 0; i < hISPj7KHQ7.HISPj7KHQ7.countActions(); i++) {
                            String action = hISPj7KHQ7.HISPj7KHQ7.getAction(i);
                            ArrayList arrayList = this.mActions.get(action);
                            if (arrayList != null) {
                                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                    C3172HISPj7KHQ7 hISPj7KHQ72 = (C3172HISPj7KHQ7) arrayList.get(size2);
                                    if (hISPj7KHQ72.Wja3o2vx62 == broadcastReceiver) {
                                        hISPj7KHQ72.DxDJysLV5r = true;
                                        arrayList.remove(size2);
                                    }
                                }
                                if (arrayList.size() <= 0) {
                                    this.mActions.remove(action);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
