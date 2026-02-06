package com.bytedance.sdk.openadsdk.VH;

import android.content.Context;
import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.EM.Eq.eV;
import com.bytedance.sdk.component.eV.EM.Eq.vDE;
import com.bytedance.sdk.component.eV.Eq.eV;
import com.bytedance.sdk.component.eV.eV;
import com.bytedance.sdk.component.eV.feP;
import com.bytedance.sdk.component.eV.nO;
import com.bytedance.sdk.component.eV.sWS;
import com.bytedance.sdk.component.eV.vDE.Eq;
import com.bytedance.sdk.component.eV.vZ;
import com.bytedance.sdk.component.eV.ySz;
import com.bytedance.sdk.component.vDE.Is.Bm;
import com.bytedance.sdk.component.vDE.Is.rJU;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.JB;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class EM {

    public static final class Is {
        private static int EM = 15;
        private static int Eq = 10;
        public static boolean Is = true;
        private static int eV = 30;
        /* access modifiers changed from: private */
        public static final sWS vDE = Is(uQ.Is());

        /* renamed from: com.bytedance.sdk.openadsdk.VH.EM$Is$Is  reason: collision with other inner class name */
        public static class C0067Is implements com.bytedance.sdk.component.eV.EM {
            private C0067Is() {
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: java.io.Closeable} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.bytedance.sdk.component.eV.vDE.EM} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.bytedance.sdk.component.eV.vDE.EM} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: com.bytedance.sdk.component.eV.vDE.EM} */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: vDE */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public com.bytedance.sdk.component.eV.vDE.Eq Is(com.bytedance.sdk.component.eV.eV r7) {
                /*
                    r6 = this;
                    com.bytedance.sdk.openadsdk.ID.vDE r0 = com.bytedance.sdk.openadsdk.ID.vDE.Is()
                    com.bytedance.sdk.component.bTR.Is r0 = r0.vDE()
                    com.bytedance.sdk.component.vDE.Is.PLq r0 = r0.rJU()
                    com.bytedance.sdk.component.vDE.Is.eAq$Is r1 = new com.bytedance.sdk.component.vDE.Is.eAq$Is
                    r1.<init>()
                    java.lang.String r2 = r7.Is()
                    com.bytedance.sdk.component.vDE.Is.eAq$Is r1 = r1.vDE(r2)
                    com.bytedance.sdk.component.vDE.Is.eAq$Is r1 = r1.Is()
                    com.bytedance.sdk.component.vDE.Is.eAq r1 = r1.vDE()
                    boolean r2 = r7.Eq()
                    r3 = 0
                    if (r2 == 0) goto L_0x002e
                    com.bytedance.sdk.component.eV.vDE.EM r2 = new com.bytedance.sdk.component.eV.vDE.EM
                    r2.<init>()
                    goto L_0x002f
                L_0x002e:
                    r2 = r3
                L_0x002f:
                    if (r2 == 0) goto L_0x0038
                    long r4 = java.lang.System.currentTimeMillis()
                    r2.Is(r4)
                L_0x0038:
                    com.bytedance.sdk.component.vDE.Is.vDE r0 = r0.Is(r1)     // Catch:{ all -> 0x004a }
                    com.bytedance.sdk.component.vDE.Is.Bm r3 = r0.vDE()     // Catch:{ all -> 0x004a }
                    if (r2 == 0) goto L_0x004c
                    long r0 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x004a }
                    r2.vDE(r0)     // Catch:{ all -> 0x004a }
                    goto L_0x004c
                L_0x004a:
                    r7 = move-exception
                    goto L_0x0067
                L_0x004c:
                    java.util.Map r7 = r6.Is((com.bytedance.sdk.component.eV.eV) r7, (com.bytedance.sdk.component.vDE.Is.Bm) r3)     // Catch:{ all -> 0x004a }
                    com.bytedance.sdk.component.vDE.Is.sWS r0 = r3.rJU()     // Catch:{ all -> 0x004a }
                    byte[] r0 = r0.EM()     // Catch:{ all -> 0x004a }
                    com.bytedance.sdk.component.eV.vDE.Eq r1 = new com.bytedance.sdk.component.eV.vDE.Eq     // Catch:{ all -> 0x004a }
                    int r4 = r3.Eq()     // Catch:{ all -> 0x004a }
                    java.lang.String r5 = ""
                    r1.<init>(r4, r0, r5, r7)     // Catch:{ all -> 0x004a }
                    com.bytedance.sdk.component.utils.nO.Is(r3)
                    return r1
                L_0x0067:
                    com.bytedance.sdk.component.eV.vDE.Eq r7 = r6.Is((com.bytedance.sdk.component.eV.vDE.EM) r2, (java.lang.Throwable) r7)     // Catch:{ all -> 0x006f }
                    com.bytedance.sdk.component.utils.nO.Is(r3)
                    return r7
                L_0x006f:
                    r7 = move-exception
                    com.bytedance.sdk.component.utils.nO.Is(r3)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.VH.EM.Is.C0067Is.Is(com.bytedance.sdk.component.eV.eV):com.bytedance.sdk.component.eV.vDE.Eq");
            }

            private Map<String, String> Is(eV eVVar, Bm bm) {
                if (!eVVar.vDE()) {
                    return null;
                }
                rJU bTR = bm.bTR();
                HashMap hashMap = new HashMap();
                int Is = bTR.Is();
                for (int i = 0; i < Is; i++) {
                    String Is2 = bTR.Is(i);
                    String vDE = bTR.vDE(i);
                    if (Is2 != null) {
                        hashMap.put(Is2, vDE);
                    }
                }
                return hashMap;
            }

            private Eq Is(com.bytedance.sdk.component.eV.vDE.EM em, Throwable th) {
                th.getMessage();
                if (em != null) {
                    em.Eq(System.currentTimeMillis());
                }
                Eq eq = new Eq(98765, th, "net failed");
                eq.Is(em);
                return eq;
            }
        }

        /* access modifiers changed from: private */
        public static nO vDE(String str) {
            return Is(vDE.Is(str).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is())));
        }

        public static void Is() {
            boolean z = true;
            if (com.bytedance.sdk.openadsdk.feP.Is.Is("image_config", "use_new_img", 1) != 1) {
                z = false;
            }
            Is = z;
            Eq = com.bytedance.sdk.openadsdk.feP.Is.Is("image_config", "bitmap_cache_count", 10);
            EM = com.bytedance.sdk.openadsdk.feP.Is.Is("image_config", "data_cache_count", 15);
            eV = com.bytedance.sdk.openadsdk.feP.Is.Is("image_config", "disk_cache_count", 30);
        }

        /* access modifiers changed from: private */
        public static nO vDE(YWK ywk) {
            return Is(vDE.Is(ywk.Is()).Is(ywk.vDE()).vDE(ywk.Eq()).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is())).Is(ywk.bTR()));
        }

        private static sWS Is(Context context) {
            Is();
            if (Is) {
                return vDE.Is(context, (vZ) new eV.Is().Is((com.bytedance.sdk.component.eV.vDE) new com.bytedance.sdk.component.eV.EM.Eq.Is.vDE(0, Eq, EM, (long) eV, new File(CacheDirFactory.getImageCacheDir("image_p")))).Is(com.bytedance.sdk.openadsdk.multipro.vDE.Eq()).Is((ySz) new ySz() {
                    public ExecutorService Is() {
                        return jT.vDE();
                    }

                    public ExecutorService vDE() {
                        return jT.Eq();
                    }
                }).Is((feP) new feP() {
                    public void Is(int i, String str) {
                        com.bytedance.sdk.openadsdk.sWS.Eq.Is(str, true);
                    }
                }).Is((com.bytedance.sdk.component.eV.EM) new C0067Is()).Is());
            }
            return com.bytedance.sdk.component.eV.Eq.vDE.Is(context, (vZ) new eV.Is().Is((com.bytedance.sdk.component.eV.vDE) new com.bytedance.sdk.component.eV.Eq.Is.Is(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), 10485760), 41943040, new File(CacheDirFactory.getImageCacheDir("image")))).Is(com.bytedance.sdk.openadsdk.multipro.vDE.Eq()).Is((ySz) new ySz() {
                public ExecutorService Is() {
                    return jT.vDE();
                }

                public ExecutorService vDE() {
                    return null;
                }
            }).Is((feP) new feP() {
                public void Is(int i, String str) {
                    com.bytedance.sdk.openadsdk.sWS.Eq.Is(str, false);
                }
            }).Is((com.bytedance.sdk.component.eV.EM) new C0067Is()).Is());
        }

        /* access modifiers changed from: private */
        public static InputStream vDE(String str, String str2) {
            return vDE.Is(str, str2);
        }

        /* access modifiers changed from: private */
        public static boolean vDE(String str, String str2, String str3) {
            return vDE.Is(str, str2, str3);
        }

        private static nO Is(nO nOVar) {
            return JB.Is() ? nOVar.Is((Dv) new eV()) : nOVar;
        }
    }

    public static nO Is(String str) {
        return Is.vDE(str);
    }

    public static boolean vDE() {
        return Is.Is;
    }

    public static nO Is(YWK ywk) {
        return Is.vDE(ywk);
    }

    public static InputStream Is(String str, String str2) {
        return Is.vDE(str, str2);
    }

    public static boolean Is(String str, String str2, String str3) {
        return Is.vDE(str, str2, str3);
    }

    public static sWS Is() {
        return Is.vDE;
    }
}
