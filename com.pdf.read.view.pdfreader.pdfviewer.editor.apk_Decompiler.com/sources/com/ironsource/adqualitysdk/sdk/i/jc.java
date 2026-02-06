package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.HashMap;

public final class jc {

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static jc f2639;
    /* access modifiers changed from: private */

    /* renamed from: ﱡ  reason: contains not printable characters */
    public jf f2640;
    /* access modifiers changed from: private */

    /* renamed from: ﻐ  reason: contains not printable characters */
    public boolean f2641;
    /* access modifiers changed from: private */

    /* renamed from: ﻛ  reason: contains not printable characters */
    public Handler f2642 = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: ｋ  reason: contains not printable characters */
    public HashMap<il, it> f2643 = new HashMap<>();
    /* access modifiers changed from: private */

    /* renamed from: ﾇ  reason: contains not printable characters */
    public Choreographer.FrameCallback f2644;

    private jc() {
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ HashMap m3585(jc jcVar) {
        return new HashMap(jcVar.f2643);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m3593(jc jcVar) {
        if (!jcVar.f2641 && !new HashMap(jcVar.f2643).isEmpty()) {
            jcVar.f2641 = true;
            s.m4065(new it() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m3597() {
                    if (jc.this.f2641) {
                        HashMap r0 = jc.m3585(jc.this);
                        for (il ilVar : r0.keySet()) {
                            jc.this.f2642.post((Runnable) r0.get(ilVar));
                        }
                        if (jc.this.f2644 == null) {
                            Choreographer.FrameCallback unused = jc.this.f2644 = new Choreographer.FrameCallback() {

                                /* renamed from: ｋ  reason: contains not printable characters */
                                private static int f2646 = 1;

                                /* renamed from: ﾇ  reason: contains not printable characters */
                                private static int f2647;

                                /* renamed from: ﾒ  reason: contains not printable characters */
                                private static char[] f2648 = {' ', 'R', 'Z', 'c', 'k', 'f', 'j', 'n', 'v', 'f', 'K', 'G', '3', 'c', 'e', 'j', 'h', 'd', 'B', 'B', 'i', 'Z', '\\', 'i', 'g', 'i'};

                                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
                                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
                                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
                                /* JADX WARNING: Failed to insert additional move for type inference */
                                /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
                                /* JADX WARNING: Multi-variable type inference failed */
                                /* renamed from: ｋ  reason: contains not printable characters */
                                /* Code decompiled incorrectly, please refer to instructions dump. */
                                private static java.lang.String m3598(boolean r12, int[] r13, java.lang.String r14) {
                                    /*
                                        if (r14 == 0) goto L_0x0008
                                        java.lang.String r0 = "ISO-8859-1"
                                        byte[] r14 = r14.getBytes(r0)
                                    L_0x0008:
                                        byte[] r14 = (byte[]) r14
                                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
                                        monitor-enter(r0)
                                        r1 = 0
                                        r2 = r13[r1]     // Catch:{ all -> 0x0038 }
                                        r3 = 1
                                        r4 = r13[r3]     // Catch:{ all -> 0x0038 }
                                        r5 = 2
                                        r6 = r13[r5]     // Catch:{ all -> 0x0038 }
                                        r7 = 3
                                        r7 = r13[r7]     // Catch:{ all -> 0x0038 }
                                        char[] r8 = f2648     // Catch:{ all -> 0x0038 }
                                        char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
                                        java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
                                        if (r14 == 0) goto L_0x0049
                                        char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
                                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                                        r8 = r1
                                    L_0x0027:
                                        int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                                        if (r10 >= r4) goto L_0x0048
                                        byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
                                        if (r11 != r3) goto L_0x003a
                                        char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                                        int r11 = r11 << r3
                                        int r11 = r11 + r3
                                        int r11 = r11 - r8
                                        char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                                        r2[r10] = r8     // Catch:{ all -> 0x0038 }
                                        goto L_0x0041
                                    L_0x0038:
                                        r12 = move-exception
                                        goto L_0x008b
                                    L_0x003a:
                                        char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                                        int r11 = r11 << r3
                                        int r11 = r11 - r8
                                        char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                                        r2[r10] = r8     // Catch:{ all -> 0x0038 }
                                    L_0x0041:
                                        char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
                                        int r10 = r10 + 1
                                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
                                        goto L_0x0027
                                    L_0x0048:
                                        r9 = r2
                                    L_0x0049:
                                        if (r7 <= 0) goto L_0x0058
                                        char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
                                        java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
                                        int r2 = r4 - r7
                                        java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
                                        java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
                                    L_0x0058:
                                        if (r12 == 0) goto L_0x006f
                                        char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
                                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                                    L_0x005e:
                                        int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                                        if (r14 >= r4) goto L_0x006e
                                        int r2 = r4 - r14
                                        int r2 = r2 - r3
                                        char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
                                        r12[r14] = r2     // Catch:{ all -> 0x0038 }
                                        int r14 = r14 + 1
                                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
                                        goto L_0x005e
                                    L_0x006e:
                                        r9 = r12
                                    L_0x006f:
                                        if (r6 <= 0) goto L_0x0084
                                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                                    L_0x0073:
                                        int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                                        if (r12 >= r4) goto L_0x0084
                                        char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
                                        r1 = r13[r5]     // Catch:{ all -> 0x0038 }
                                        int r14 = r14 - r1
                                        char r14 = (char) r14     // Catch:{ all -> 0x0038 }
                                        r9[r12] = r14     // Catch:{ all -> 0x0038 }
                                        int r12 = r12 + 1
                                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
                                        goto L_0x0073
                                    L_0x0084:
                                        java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
                                        r12.<init>(r9)     // Catch:{ all -> 0x0038 }
                                        monitor-exit(r0)     // Catch:{ all -> 0x0038 }
                                        return r12
                                    L_0x008b:
                                        monitor-exit(r0)
                                        throw r12
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jc.AnonymousClass1.AnonymousClass2.m3598(boolean, int[], java.lang.String):java.lang.String");
                                }

                                public final void doFrame(long j) {
                                    int i = f2647 + 97;
                                    f2646 = i % 128;
                                    if (i % 2 != 0) {
                                        try {
                                            s.m4074(it.this);
                                            f2646 = (f2647 + 93) % 128;
                                        } catch (Throwable th) {
                                            n.m3959(m3598(false, new int[]{0, 12, 0, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001").intern(), m3598(false, new int[]{12, 14, 0, 0}, "\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001").intern(), th, false);
                                        }
                                    } else {
                                        s.m4074(it.this);
                                        throw null;
                                    }
                                }
                            };
                        }
                        Choreographer.getInstance().postFrameCallback(jc.this.f2644);
                        return;
                    }
                    Choreographer.FrameCallback unused2 = jc.this.f2644 = null;
                }
            });
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static synchronized jc m3586() {
        jc jcVar;
        synchronized (jc.class) {
            try {
                if (f2639 == null) {
                    f2639 = new jc();
                }
                jcVar = f2639;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jcVar;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m3594(final il ilVar) {
        s.m4065(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3600() {
                jc.this.f2643.remove(ilVar);
            }
        });
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final synchronized void m3595() {
        s.m4065(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3603() {
                if (jc.this.f2640 == null) {
                    jf unused = jc.this.f2640 = new jf() {
                        /* renamed from: ﻛ  reason: contains not printable characters */
                        public final void m3604(Activity activity) {
                            s.m4065(new it() {
                                /* renamed from: ﾒ  reason: contains not printable characters */
                                public final void m3607() {
                                    jc.m3593(jc.this);
                                }
                            });
                        }

                        /* renamed from: ｋ  reason: contains not printable characters */
                        public final void m3605(Activity activity) {
                            s.m4065(new it() {
                                /* renamed from: ﾒ  reason: contains not printable characters */
                                public final void m3606() {
                                    s.m4065(new it() {
                                        /* renamed from: ﾒ  reason: contains not printable characters */
                                        public final void m3599() {
                                            boolean unused = jc.this.f2641 = false;
                                        }
                                    });
                                }
                            });
                        }
                    };
                    jc.this.f2642.post(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m3608() {
                            ji.m3669().m3672(jc.this.f2640);
                            s.m4065(new it() {
                                /* renamed from: ﾒ  reason: contains not printable characters */
                                public final void m3609() {
                                    jc.m3593(jc.this);
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3596(final il ilVar) {
        s.m4065(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3601() {
                jc.this.f2643.put(ilVar, new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m3602() {
                        ilVar.m3456();
                    }
                });
                jc.m3593(jc.this);
            }
        });
    }
}
