package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

public class Is {
    protected static C0046Is Is = null;
    private static ArrayMap<String, File> eAq = null;
    /* access modifiers changed from: private */
    public static boolean vDE = false;
    private static ArrayMap<File, Is> vZ;
    /* access modifiers changed from: private */
    public long Da;
    /* access modifiers changed from: private */
    public final Object EM = new Object();
    /* access modifiers changed from: private */
    public final Object Eq;
    private final File PLq;
    private long VH;
    /* access modifiers changed from: private */
    public int bTR = 0;
    /* access modifiers changed from: private */
    public Properties eV = new Properties();
    /* access modifiers changed from: private */
    public final File nO;
    private volatile boolean rJU = false;

    /* renamed from: com.bytedance.sdk.component.Is$Is  reason: collision with other inner class name */
    public interface C0046Is {
        ExecutorService getExecutorService();

        HandlerThread getSafeHandlerThread(String str, int i);
    }

    public static class vDE {
        volatile boolean EM;
        final CountDownLatch Eq;
        final long Is;
        boolean eV;
        final Properties vDE;

        public void Is(boolean z, boolean z2) {
            this.eV = z;
            this.EM = z2;
            this.Eq.countDown();
        }

        private vDE(long j, Properties properties) {
            this.Eq = new CountDownLatch(1);
            this.EM = false;
            this.eV = false;
            this.Is = j;
            this.vDE = properties;
        }
    }

    private Is(File file) {
        Object obj = new Object();
        this.Eq = obj;
        this.nO = file;
        this.PLq = Is(file);
        synchronized (obj) {
            this.rJU = false;
        }
        C0046Is is = Is;
        if (is == null || is.getExecutorService() == null) {
            new Thread("TTPropHelper") {
                public void run() {
                    Is.this.Is();
                }
            }.start();
        } else {
            Is.getExecutorService().execute(new Runnable() {
                public void run() {
                    Is.this.Is();
                }
            });
        }
    }

    public static /* synthetic */ int VH(Is is) {
        int i = is.bTR;
        is.bTR = i - 1;
        return i;
    }

    public static /* synthetic */ int eV(Is is) {
        int i = is.bTR;
        is.bTR = i + 1;
        return i;
    }

    public static /* synthetic */ long rJU(Is is) {
        long j = is.Da;
        is.Da = 1 + j;
        return j;
    }

    private void EM() {
        while (!this.rJU) {
            try {
                this.Eq.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public Eq vDE() {
        return new Eq();
    }

    public class Eq implements SharedPreferences.Editor {
        private boolean EM = false;
        private final Map<String, Object> Eq = new HashMap();
        private final Object vDE = new Object();

        public Eq() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:0x0045, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b6, code lost:
            throw r1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private com.bytedance.sdk.component.Is.vDE vDE() {
            /*
                r10 = this;
                com.bytedance.sdk.component.Is r0 = com.bytedance.sdk.component.Is.this
                java.lang.Object r0 = r0.Eq
                monitor-enter(r0)
                com.bytedance.sdk.component.Is r1 = com.bytedance.sdk.component.Is.this     // Catch:{ all -> 0x0023 }
                int r1 = r1.bTR     // Catch:{ all -> 0x0023 }
                if (r1 <= 0) goto L_0x0026
                java.util.Properties r1 = new java.util.Properties     // Catch:{ all -> 0x0023 }
                r1.<init>()     // Catch:{ all -> 0x0023 }
                com.bytedance.sdk.component.Is r2 = com.bytedance.sdk.component.Is.this     // Catch:{ all -> 0x0023 }
                java.util.Properties r2 = r2.eV     // Catch:{ all -> 0x0023 }
                r1.putAll(r2)     // Catch:{ all -> 0x0023 }
                com.bytedance.sdk.component.Is r2 = com.bytedance.sdk.component.Is.this     // Catch:{ all -> 0x0023 }
                java.util.Properties unused = r2.eV = r1     // Catch:{ all -> 0x0023 }
                goto L_0x0026
            L_0x0023:
                r1 = move-exception
                goto L_0x00b7
            L_0x0026:
                com.bytedance.sdk.component.Is r1 = com.bytedance.sdk.component.Is.this     // Catch:{ all -> 0x0023 }
                java.util.Properties r1 = r1.eV     // Catch:{ all -> 0x0023 }
                com.bytedance.sdk.component.Is r2 = com.bytedance.sdk.component.Is.this     // Catch:{ all -> 0x0023 }
                com.bytedance.sdk.component.Is.eV(r2)     // Catch:{ all -> 0x0023 }
                java.lang.Object r2 = r10.vDE     // Catch:{ all -> 0x0023 }
                monitor-enter(r2)     // Catch:{ all -> 0x0023 }
                boolean r3 = r10.EM     // Catch:{ all -> 0x0045 }
                r4 = 1
                r5 = 0
                if (r3 == 0) goto L_0x004c
                boolean r3 = r1.isEmpty()     // Catch:{ all -> 0x0045 }
                if (r3 != 0) goto L_0x0048
                r1.clear()     // Catch:{ all -> 0x0045 }
                r3 = r4
                goto L_0x0049
            L_0x0045:
                r1 = move-exception
                goto L_0x00b5
            L_0x0048:
                r3 = r5
            L_0x0049:
                r10.EM = r5     // Catch:{ all -> 0x0045 }
                r5 = r3
            L_0x004c:
                java.util.Map<java.lang.String, java.lang.Object> r3 = r10.Eq     // Catch:{ all -> 0x0045 }
                java.util.Set r3 = r3.entrySet()     // Catch:{ all -> 0x0045 }
                java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0045 }
            L_0x0056:
                boolean r6 = r3.hasNext()     // Catch:{ all -> 0x0045 }
                if (r6 == 0) goto L_0x009a
                java.lang.Object r6 = r3.next()     // Catch:{ all -> 0x0045 }
                java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch:{ all -> 0x0045 }
                java.lang.Object r7 = r6.getKey()     // Catch:{ all -> 0x0045 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0045 }
                java.lang.Object r6 = r6.getValue()     // Catch:{ all -> 0x0045 }
                if (r6 == r10) goto L_0x008f
                if (r6 != 0) goto L_0x0071
                goto L_0x008f
            L_0x0071:
                boolean r8 = r1.containsKey(r7)     // Catch:{ all -> 0x0045 }
                if (r8 == 0) goto L_0x0087
                java.lang.Object r8 = r1.get(r7)     // Catch:{ all -> 0x0045 }
                if (r8 == 0) goto L_0x0087
                java.lang.String r9 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x0045 }
                boolean r8 = r8.equals(r9)     // Catch:{ all -> 0x0045 }
                if (r8 != 0) goto L_0x0056
            L_0x0087:
                java.lang.String r5 = java.lang.String.valueOf(r6)     // Catch:{ all -> 0x0045 }
                r1.put(r7, r5)     // Catch:{ all -> 0x0045 }
                goto L_0x0098
            L_0x008f:
                boolean r6 = r1.containsKey(r7)     // Catch:{ all -> 0x0045 }
                if (r6 == 0) goto L_0x0056
                r1.remove(r7)     // Catch:{ all -> 0x0045 }
            L_0x0098:
                r5 = r4
                goto L_0x0056
            L_0x009a:
                java.util.Map<java.lang.String, java.lang.Object> r3 = r10.Eq     // Catch:{ all -> 0x0045 }
                r3.clear()     // Catch:{ all -> 0x0045 }
                if (r5 == 0) goto L_0x00a6
                com.bytedance.sdk.component.Is r3 = com.bytedance.sdk.component.Is.this     // Catch:{ all -> 0x0045 }
                com.bytedance.sdk.component.Is.rJU(r3)     // Catch:{ all -> 0x0045 }
            L_0x00a6:
                com.bytedance.sdk.component.Is r3 = com.bytedance.sdk.component.Is.this     // Catch:{ all -> 0x0045 }
                long r3 = r3.Da     // Catch:{ all -> 0x0045 }
                monitor-exit(r2)     // Catch:{ all -> 0x0045 }
                monitor-exit(r0)     // Catch:{ all -> 0x0023 }
                com.bytedance.sdk.component.Is$vDE r0 = new com.bytedance.sdk.component.Is$vDE
                r2 = 0
                r0.<init>(r3, r1)
                return r0
            L_0x00b5:
                monitor-exit(r2)     // Catch:{ all -> 0x0023 }
                throw r1     // Catch:{ all -> 0x0023 }
            L_0x00b7:
                monitor-exit(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Is.Eq.vDE():com.bytedance.sdk.component.Is$vDE");
        }

        /* renamed from: Is */
        public Eq putStringSet(String str, Set<String> set) {
            synchronized (this.vDE) {
                this.Eq.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        public void apply() {
            Is.this.Is(vDE(), false);
        }

        public boolean commit() {
            long currentTimeMillis = Is.vDE ? System.currentTimeMillis() : 0;
            vDE vDE2 = vDE();
            Is.this.Is(vDE2, true);
            try {
                vDE2.Eq.await();
                if (Is.vDE) {
                    Log.d("TTPropHelper", Is.this.nO.getName() + ":" + vDE2.Is + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                }
                return vDE2.EM;
            } catch (InterruptedException unused) {
                if (!Is.vDE) {
                    return false;
                }
                Log.d("TTPropHelper", Is.this.nO.getName() + ":" + vDE2.Is + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                return false;
            } catch (Throwable th) {
                if (Is.vDE) {
                    Log.d("TTPropHelper", Is.this.nO.getName() + ":" + vDE2.Is + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                }
                throw th;
            }
        }

        /* renamed from: Is */
        public Eq putInt(String str, int i) {
            synchronized (this.vDE) {
                this.Eq.put(str, Integer.valueOf(i));
            }
            return this;
        }

        /* renamed from: Is */
        public Eq putLong(String str, long j) {
            synchronized (this.vDE) {
                this.Eq.put(str, Long.valueOf(j));
            }
            return this;
        }

        /* renamed from: Is */
        public Eq putFloat(String str, float f) {
            synchronized (this.vDE) {
                this.Eq.put(str, Float.valueOf(f));
            }
            return this;
        }

        /* renamed from: Is */
        public Eq putString(String str, String str2) {
            synchronized (this.vDE) {
                this.Eq.put(str, str2);
            }
            return this;
        }

        /* renamed from: Is */
        public Eq putBoolean(String str, boolean z) {
            synchronized (this.vDE) {
                this.Eq.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        /* renamed from: Is */
        public Eq remove(String str) {
            synchronized (this.vDE) {
                this.Eq.put(str, this);
            }
            return this;
        }

        /* renamed from: Is */
        public Eq clear() {
            synchronized (this.vDE) {
                this.EM = true;
            }
            return this;
        }
    }

    public static void Is(@NotNull C0046Is is) {
        Is = is;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:101:?, code lost:
        android.util.Log.w("TTPropHelper", r0.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00a4, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00a5, code lost:
        r4 = r0;
        r11 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00ed, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00ee, code lost:
        r11 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:?, code lost:
        r11.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x011a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x011b, code lost:
        r4 = r0;
        r0 = "TTPropHelper";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        r4 = r4.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
        r11.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x018e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a4 A[ExcHandler: all (r0v26 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:43:0x009b] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0116 A[SYNTHETIC, Splitter:B:74:0x0116] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0128 A[Catch:{ all -> 0x012d }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x012f A[Catch:{ all -> 0x012d }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x013a A[Catch:{ all -> 0x012d }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0140 A[Catch:{ all -> 0x012d }] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x014e A[Catch:{ all -> 0x012d }] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x018a A[SYNTHETIC, Splitter:B:96:0x018a] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void vDE(com.bytedance.sdk.component.Is.vDE r18, boolean r19) {
        /*
            r17 = this;
            r1 = r17
            r2 = r18
            boolean r0 = vDE
            if (r0 == 0) goto L_0x000d
            long r5 = java.lang.System.currentTimeMillis()
            goto L_0x000f
        L_0x000d:
            r5 = 0
        L_0x000f:
            java.io.File r0 = r1.nO
            boolean r0 = r0.exists()
            boolean r7 = vDE
            if (r7 == 0) goto L_0x001f
            long r7 = java.lang.System.currentTimeMillis()
            r9 = r7
            goto L_0x0023
        L_0x001f:
            r7 = 0
            r9 = 0
        L_0x0023:
            if (r0 == 0) goto L_0x0090
            long r13 = r1.VH
            long r3 = r2.Is
            int r0 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0044
            if (r19 == 0) goto L_0x0031
            r0 = 1
            goto L_0x0045
        L_0x0031:
            java.lang.Object r3 = r1.Eq
            monitor-enter(r3)
            long r13 = r1.Da     // Catch:{ all -> 0x0041 }
            long r11 = r2.Is     // Catch:{ all -> 0x0041 }
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x003e
            r0 = 1
            goto L_0x003f
        L_0x003e:
            r0 = 0
        L_0x003f:
            monitor-exit(r3)     // Catch:{ all -> 0x0041 }
            goto L_0x0045
        L_0x0041:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L_0x0044:
            r0 = 0
        L_0x0045:
            if (r0 != 0) goto L_0x004d
            r3 = 1
            r4 = 0
            r2.Is(r4, r3)
            return
        L_0x004d:
            java.io.File r0 = r1.PLq
            boolean r0 = r0.exists()
            boolean r3 = vDE
            if (r3 == 0) goto L_0x005b
            long r9 = java.lang.System.currentTimeMillis()
        L_0x005b:
            if (r0 != 0) goto L_0x008b
            java.io.File r0 = r1.nO
            java.io.File r3 = r1.PLq
            boolean r0 = r0.renameTo(r3)
            if (r0 != 0) goto L_0x0090
            java.lang.String r0 = "TTPropHelper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Couldn't rename file "
            r3.<init>(r4)
            java.io.File r4 = r1.nO
            r3.append(r4)
            java.lang.String r4 = " to backup file "
            r3.append(r4)
            java.io.File r4 = r1.PLq
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r0, r3)
            r3 = 0
            r2.Is(r3, r3)
            return
        L_0x008b:
            java.io.File r0 = r1.nO
            r0.delete()
        L_0x0090:
            java.lang.Object r3 = r1.EM     // Catch:{ all -> 0x012d }
            monitor-enter(r3)     // Catch:{ all -> 0x012d }
            r11 = 0
            java.io.FileOutputStream r12 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0107 }
            java.io.File r0 = r1.nO     // Catch:{ Exception -> 0x0107 }
            r12.<init>(r0)     // Catch:{ Exception -> 0x0107 }
            boolean r0 = vDE     // Catch:{ Exception -> 0x00a9, all -> 0x00a4 }
            if (r0 == 0) goto L_0x00ae
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x00a9, all -> 0x00a4 }
            goto L_0x00b0
        L_0x00a4:
            r0 = move-exception
            r4 = r0
            r11 = r12
            goto L_0x0188
        L_0x00a9:
            r0 = move-exception
            r11 = r12
        L_0x00ab:
            r13 = 0
            goto L_0x0109
        L_0x00ae:
            r13 = 0
        L_0x00b0:
            java.util.Properties r0 = r2.vDE     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            r0.store(r12, r11)     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            boolean r0 = vDE     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            if (r0 == 0) goto L_0x00f0
            java.lang.String r0 = "TTPropHelper"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.lang.String r4 = "save: "
            r11.<init>(r4)     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.util.Properties r4 = r2.vDE     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            r11.append(r4)     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.lang.String r4 = r11.toString()     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            android.util.Log.d(r0, r4)     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.lang.String r0 = "TTPropHelper"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.lang.String r11 = "saveToLocal: save to"
            r4.<init>(r11)     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.io.File r11 = r1.nO     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.lang.String r11 = r11.getAbsolutePath()     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            r4.append(r11)     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.lang.String r11 = "success"
            r4.append(r11)     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            android.util.Log.d(r0, r4)     // Catch:{ Exception -> 0x00ed, all -> 0x00a4 }
            goto L_0x00f0
        L_0x00ed:
            r0 = move-exception
            r11 = r12
            goto L_0x0109
        L_0x00f0:
            r12.close()     // Catch:{ all -> 0x00f4 }
            goto L_0x0123
        L_0x00f4:
            r0 = move-exception
            r4 = r0
            java.lang.String r0 = "TTPropHelper"
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x0100 }
        L_0x00fc:
            android.util.Log.w(r0, r4)     // Catch:{ all -> 0x0100 }
            goto L_0x0123
        L_0x0100:
            r0 = move-exception
            goto L_0x019a
        L_0x0103:
            r0 = move-exception
            r4 = r0
            goto L_0x0188
        L_0x0107:
            r0 = move-exception
            goto L_0x00ab
        L_0x0109:
            java.lang.String r4 = "TTPropHelper"
            java.lang.String r12 = "saveToLocal: "
            android.util.Log.e(r4, r12, r0)     // Catch:{ all -> 0x0103 }
            r4 = 0
            r2.Is(r4, r4)     // Catch:{ all -> 0x0103 }
            if (r11 == 0) goto L_0x0123
            r11.close()     // Catch:{ all -> 0x011a }
            goto L_0x0123
        L_0x011a:
            r0 = move-exception
            r4 = r0
            java.lang.String r0 = "TTPropHelper"
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x0100 }
            goto L_0x00fc
        L_0x0123:
            monitor-exit(r3)     // Catch:{ all -> 0x0100 }
            boolean r0 = vDE     // Catch:{ all -> 0x012d }
            if (r0 == 0) goto L_0x012f
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x012d }
            goto L_0x0131
        L_0x012d:
            r0 = move-exception
            goto L_0x019c
        L_0x012f:
            r3 = 0
        L_0x0131:
            java.io.File r0 = r1.PLq     // Catch:{ all -> 0x012d }
            r0.delete()     // Catch:{ all -> 0x012d }
            boolean r0 = vDE     // Catch:{ all -> 0x012d }
            if (r0 == 0) goto L_0x0140
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x012d }
            r15 = r11
            goto L_0x0142
        L_0x0140:
            r15 = 0
        L_0x0142:
            long r11 = r2.Is     // Catch:{ all -> 0x012d }
            r1.VH = r11     // Catch:{ all -> 0x012d }
            r11 = 1
            r2.Is(r11, r11)     // Catch:{ all -> 0x012d }
            boolean r0 = vDE     // Catch:{ all -> 0x012d }
            if (r0 == 0) goto L_0x0187
            java.lang.String r0 = "TTPropHelper"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x012d }
            java.lang.String r12 = "write: "
            r11.<init>(r12)     // Catch:{ all -> 0x012d }
            long r7 = r7 - r5
            r11.append(r7)     // Catch:{ all -> 0x012d }
            java.lang.String r7 = "/"
            r11.append(r7)     // Catch:{ all -> 0x012d }
            long r9 = r9 - r5
            r11.append(r9)     // Catch:{ all -> 0x012d }
            java.lang.String r7 = "/"
            r11.append(r7)     // Catch:{ all -> 0x012d }
            long r13 = r13 - r5
            r11.append(r13)     // Catch:{ all -> 0x012d }
            java.lang.String r7 = "/"
            r11.append(r7)     // Catch:{ all -> 0x012d }
            long r3 = r3 - r5
            r11.append(r3)     // Catch:{ all -> 0x012d }
            java.lang.String r3 = "/"
            r11.append(r3)     // Catch:{ all -> 0x012d }
            long r3 = r15 - r5
            r11.append(r3)     // Catch:{ all -> 0x012d }
            java.lang.String r3 = r11.toString()     // Catch:{ all -> 0x012d }
            android.util.Log.d(r0, r3)     // Catch:{ all -> 0x012d }
        L_0x0187:
            return
        L_0x0188:
            if (r11 == 0) goto L_0x0199
            r11.close()     // Catch:{ all -> 0x018e }
            goto L_0x0199
        L_0x018e:
            r0 = move-exception
            r5 = r0
            java.lang.String r0 = "TTPropHelper"
            java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x0100 }
            android.util.Log.w(r0, r5)     // Catch:{ all -> 0x0100 }
        L_0x0199:
            throw r4     // Catch:{ all -> 0x0100 }
        L_0x019a:
            monitor-exit(r3)     // Catch:{ all -> 0x012d }
            throw r0     // Catch:{ all -> 0x012d }
        L_0x019c:
            java.lang.String r3 = "TTPropHelper"
            java.lang.String r4 = "writeToFile: Got exception:"
            android.util.Log.w(r3, r4, r0)
            java.io.File r0 = r1.nO
            boolean r0 = r0.exists()
            if (r0 == 0) goto L_0x01c8
            java.io.File r0 = r1.nO
            boolean r0 = r0.delete()
            if (r0 != 0) goto L_0x01c8
            java.lang.String r0 = "TTPropHelper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Couldn't clean up partially-written file "
            r3.<init>(r4)
            java.io.File r4 = r1.nO
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r0, r3)
        L_0x01c8:
            r3 = 0
            r2.Is(r3, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Is.vDE(com.bytedance.sdk.component.Is$vDE, boolean):void");
    }

    public static Is Is(@NotNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (Is.class) {
            try {
                if (eAq == null) {
                    eAq = new ArrayMap<>();
                }
                File file = eAq.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    eAq.put(str, file);
                }
                if (vZ == null) {
                    vZ = new ArrayMap<>();
                }
                Is is = vZ.get(file);
                if (is != null) {
                    return is;
                }
                Is is2 = new Is(file);
                vZ.put(file, is2);
                return is2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static File Is(File file) {
        return new File(file.getPath() + ".bak");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processExcHandler(RegionMaker.java:1043)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:975)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b8 A[SYNTHETIC, Splitter:B:39:0x00b8] */
    public void Is() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.Eq
            monitor-enter(r0)
            boolean r1 = r6.rJU     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0018
            boolean r1 = vDE     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0016
            java.lang.String r1 = "TTPropHelper"
            java.lang.String r2 = "reload: already loaded, ignore"
            android.util.Log.d(r1, r2)     // Catch:{ all -> 0x0013 }
            goto L_0x0016
        L_0x0013:
            r1 = move-exception
            goto L_0x00eb
        L_0x0016:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            return
        L_0x0018:
            java.io.File r1 = r6.PLq     // Catch:{ all -> 0x0013 }
            boolean r1 = r1.exists()     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x002c
            java.io.File r1 = r6.nO     // Catch:{ all -> 0x0013 }
            r1.delete()     // Catch:{ all -> 0x0013 }
            java.io.File r1 = r6.PLq     // Catch:{ all -> 0x0013 }
            java.io.File r2 = r6.nO     // Catch:{ all -> 0x0013 }
            r1.renameTo(r2)     // Catch:{ all -> 0x0013 }
        L_0x002c:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            boolean r0 = vDE
            if (r0 == 0) goto L_0x0058
            java.lang.String r0 = "TTPropHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "reload: "
            r1.<init>(r2)
            java.io.File r2 = r6.nO
            java.lang.String r2 = r2.getAbsolutePath()
            r1.append(r2)
            java.lang.String r2 = ", exist? "
            r1.append(r2)
            java.io.File r2 = r6.nO
            boolean r2 = r2.exists()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r0, r1)
        L_0x0058:
            java.io.File r0 = r6.nO
            boolean r0 = r0.exists()
            r1 = 0
            if (r0 == 0) goto L_0x00cf
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x00ab }
            java.io.File r3 = r6.nO     // Catch:{ all -> 0x00ab }
            r2.<init>(r3)     // Catch:{ all -> 0x00ab }
            r0.load(r2)     // Catch:{ all -> 0x009a }
            boolean r1 = vDE     // Catch:{ all -> 0x009a }
            if (r1 == 0) goto L_0x009c
            java.lang.String r1 = "TTPropHelper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x009a }
            java.lang.String r4 = "reload: find "
            r3.<init>(r4)     // Catch:{ all -> 0x009a }
            int r4 = r0.size()     // Catch:{ all -> 0x009a }
            r3.append(r4)     // Catch:{ all -> 0x009a }
            java.lang.String r4 = " ,items from "
            r3.append(r4)     // Catch:{ all -> 0x009a }
            java.io.File r4 = r6.nO     // Catch:{ all -> 0x009a }
            java.lang.String r4 = r4.getAbsolutePath()     // Catch:{ all -> 0x009a }
            r3.append(r4)     // Catch:{ all -> 0x009a }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x009a }
            android.util.Log.d(r1, r3)     // Catch:{ all -> 0x009a }
            goto L_0x009c
        L_0x009a:
            r1 = move-exception
            goto L_0x00af
        L_0x009c:
            r2.close()     // Catch:{ all -> 0x00a0 }
            goto L_0x00bb
        L_0x00a0:
            r1 = move-exception
            java.lang.String r2 = "TTPropHelper"
            java.lang.String r1 = r1.getMessage()
            android.util.Log.w(r2, r1)
            goto L_0x00bb
        L_0x00ab:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L_0x00af:
            java.lang.String r3 = "TTPropHelper"
            java.lang.String r4 = "reload: "
            android.util.Log.e(r3, r4, r1)     // Catch:{ all -> 0x00bd }
            if (r2 == 0) goto L_0x00bb
            r2.close()     // Catch:{ all -> 0x00a0 }
        L_0x00bb:
            r1 = r0
            goto L_0x00cf
        L_0x00bd:
            r0 = move-exception
            if (r2 == 0) goto L_0x00ce
            r2.close()     // Catch:{ all -> 0x00c4 }
            goto L_0x00ce
        L_0x00c4:
            r1 = move-exception
            java.lang.String r2 = "TTPropHelper"
            java.lang.String r1 = r1.getMessage()
            android.util.Log.w(r2, r1)
        L_0x00ce:
            throw r0
        L_0x00cf:
            java.lang.Object r0 = r6.Eq
            monitor-enter(r0)
            if (r1 == 0) goto L_0x00df
            boolean r2 = r1.isEmpty()     // Catch:{ all -> 0x00dd }
            if (r2 != 0) goto L_0x00df
            r6.eV = r1     // Catch:{ all -> 0x00dd }
            goto L_0x00df
        L_0x00dd:
            r1 = move-exception
            goto L_0x00e9
        L_0x00df:
            r1 = 1
            r6.rJU = r1     // Catch:{ all -> 0x00dd }
            java.lang.Object r1 = r6.Eq     // Catch:{ all -> 0x00dd }
            r1.notifyAll()     // Catch:{ all -> 0x00dd }
            monitor-exit(r0)     // Catch:{ all -> 0x00dd }
            return
        L_0x00e9:
            monitor-exit(r0)
            throw r1
        L_0x00eb:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Is.Is():void");
    }

    public String Is(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.Eq) {
            EM();
            property = this.eV.getProperty(str, str2);
        }
        return property;
    }

    public int Is(String str, int i) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        synchronized (this.Eq) {
            try {
                EM();
                parseInt = Integer.parseInt(this.eV.getProperty(str, String.valueOf(i)));
            } catch (NumberFormatException e) {
                Log.e("TTPropHelper", e.getMessage());
                return i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseInt;
    }

    public long Is(String str, long j) {
        long parseLong;
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        synchronized (this.Eq) {
            try {
                EM();
                parseLong = Long.parseLong(this.eV.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e) {
                Log.e("TTPropHelper", e.getMessage());
                return j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseLong;
    }

    public float Is(String str, float f) {
        float parseFloat;
        if (TextUtils.isEmpty(str)) {
            return f;
        }
        synchronized (this.Eq) {
            try {
                EM();
                parseFloat = Float.parseFloat(this.eV.getProperty(str, String.valueOf(f)));
            } catch (NumberFormatException e) {
                Log.e("TTPropHelper", e.getMessage());
                return f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseFloat;
    }

    public boolean Is(String str, boolean z) {
        boolean parseBoolean;
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        synchronized (this.Eq) {
            try {
                EM();
                parseBoolean = Boolean.parseBoolean(this.eV.getProperty(str, String.valueOf(z)));
            } catch (NumberFormatException e) {
                Log.e("TTPropHelper", e.getMessage());
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseBoolean;
    }

    public boolean Is(String str) {
        boolean containsKey;
        synchronized (this.Eq) {
            try {
                EM();
                containsKey = this.eV.containsKey(str);
            } catch (NumberFormatException e) {
                Log.e("TTPropHelper", e.getMessage());
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return containsKey;
    }

    /* access modifiers changed from: private */
    public void Is(final vDE vde, final boolean z) {
        boolean z2;
        AnonymousClass3 r0 = new Runnable() {
            /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
                java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
                	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
                	at java.util.ArrayList.get(ArrayList.java:435)
                	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
                	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
                	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
                	at jadx.core.dex.visitors.regions.RegionMaker.processExcHandler(RegionMaker.java:1043)
                	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:975)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
                */
            public void run() {
                /*
                    r4 = this;
                    com.bytedance.sdk.component.Is r0 = com.bytedance.sdk.component.Is.this
                    java.lang.Object r0 = r0.EM
                    monitor-enter(r0)
                    com.bytedance.sdk.component.Is r1 = com.bytedance.sdk.component.Is.this     // Catch:{ OutOfMemoryError -> 0x0013 }
                    com.bytedance.sdk.component.Is$vDE r2 = r4     // Catch:{ OutOfMemoryError -> 0x0013 }
                    boolean r3 = r5     // Catch:{ OutOfMemoryError -> 0x0013 }
                    r1.vDE(r2, r3)     // Catch:{ OutOfMemoryError -> 0x0013 }
                    goto L_0x0013
                L_0x0011:
                    r1 = move-exception
                    goto L_0x0025
                L_0x0013:
                    monitor-exit(r0)     // Catch:{ all -> 0x0011 }
                    com.bytedance.sdk.component.Is r0 = com.bytedance.sdk.component.Is.this
                    java.lang.Object r0 = r0.Eq
                    monitor-enter(r0)
                    com.bytedance.sdk.component.Is r1 = com.bytedance.sdk.component.Is.this     // Catch:{ all -> 0x0022 }
                    com.bytedance.sdk.component.Is.VH(r1)     // Catch:{ all -> 0x0022 }
                    monitor-exit(r0)     // Catch:{ all -> 0x0022 }
                    return
                L_0x0022:
                    r1 = move-exception
                    monitor-exit(r0)
                    throw r1
                L_0x0025:
                    monitor-exit(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Is.AnonymousClass3.run():void");
            }
        };
        if (z) {
            synchronized (this.Eq) {
                z2 = this.bTR == 1;
            }
            if (z2) {
                r0.run();
                return;
            }
        }
        vDE.Is(r0, true ^ z);
    }
}
