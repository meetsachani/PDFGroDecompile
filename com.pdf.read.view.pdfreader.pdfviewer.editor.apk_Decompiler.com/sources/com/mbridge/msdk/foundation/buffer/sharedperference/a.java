package com.mbridge.msdk.foundation.buffer.sharedperference;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.o0;

public class a {

    /* renamed from: b  reason: collision with root package name */
    public static final String f5520b = "a";
    private static a c;
    FastKV a;

    private a() {
    }

    public static synchronized a b() {
        a aVar;
        synchronized (a.class) {
            try {
                if (c == null) {
                    c = new a();
                }
                aVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public String a(String str) {
        try {
            if (c.m().d() == null) {
                return null;
            }
            a();
            FastKV fastKV = this.a;
            if (fastKV != null) {
                try {
                    return fastKV.getString(str, "");
                } catch (Exception unused) {
                    return "";
                }
            }
            return null;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                String str2 = f5520b;
                o0.a(str2, "get error: " + e.getMessage());
            }
        }
    }

    public void c(String str) {
        if (c.m().d() != null) {
            a();
            FastKV fastKV = this.a;
            if (fastKV != null) {
                try {
                    fastKV.remove(str);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:13|14|15) */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        return 0L;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x002a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Long b(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0018 }
            android.content.Context r2 = r2.d()     // Catch:{ Exception -> 0x0018 }
            if (r2 != 0) goto L_0x001a
            java.lang.String r6 = f5520b     // Catch:{ Exception -> 0x0018 }
            java.lang.String r2 = "context is null in get"
            com.mbridge.msdk.foundation.tools.o0.b(r6, r2)     // Catch:{ Exception -> 0x0018 }
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch:{ Exception -> 0x0018 }
            return r6
        L_0x0018:
            r6 = move-exception
            goto L_0x002f
        L_0x001a:
            r5.a()     // Catch:{ Exception -> 0x0018 }
            com.mbridge.msdk.foundation.tools.FastKV r2 = r5.a     // Catch:{ Exception -> 0x0018 }
            if (r2 == 0) goto L_0x004a
            long r2 = r2.getLong(r6, r0)     // Catch:{ Exception -> 0x002a }
            java.lang.Long r6 = java.lang.Long.valueOf(r2)     // Catch:{ Exception -> 0x002a }
            return r6
        L_0x002a:
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch:{ Exception -> 0x0018 }
            return r6
        L_0x002f:
            boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r2 == 0) goto L_0x004a
            java.lang.String r2 = f5520b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "getLong error: "
            r3.<init>(r4)
            java.lang.String r6 = r6.getMessage()
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r2, (java.lang.String) r6)
        L_0x004a:
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.buffer.sharedperference.a.b(java.lang.String):java.lang.Long");
    }

    public int a(String str, int i) {
        try {
            if (c.m().d() == null) {
                return i;
            }
            a();
            FastKV fastKV = this.a;
            if (fastKV != null) {
                try {
                    return fastKV.getInt(str, i);
                } catch (Exception unused) {
                    return i;
                }
            }
            return i;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                String str2 = f5520b;
                o0.a(str2, "getInt error: " + e.getMessage());
            }
        }
    }

    public void a(String str, String str2) {
        try {
            if (c.m().d() != null) {
                a();
                FastKV fastKV = this.a;
                if (fastKV != null) {
                    try {
                        fastKV.putString(str, str2);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                String str3 = f5520b;
                o0.a(str3, "put error: " + e.getMessage());
            }
        }
    }

    public void b(String str, int i) {
        try {
            if (c.m().d() != null) {
                a();
                FastKV fastKV = this.a;
                if (fastKV != null) {
                    try {
                        fastKV.putInt(str, i);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(String str, long j) {
        try {
            if (c.m().d() == null) {
                o0.b(f5520b, "context is null in put");
                return;
            }
            a();
            FastKV fastKV = this.a;
            if (fastKV != null) {
                try {
                    fastKV.putLong(str, j);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                String str2 = f5520b;
                o0.a(str2, "putLong error: " + e.getMessage());
            }
        }
    }

    private void a() {
        if (this.a == null) {
            try {
                this.a = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG), "mbridge").build();
            } catch (Exception unused) {
                this.a = null;
            }
        }
    }
}
