package com.bytedance.sdk.component.bTR.vDE;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.bTR.Is.Is;
import com.bytedance.sdk.component.vDE.Is.Bm;
import com.bytedance.sdk.component.vDE.Is.Eq;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.VH;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.component.vDE.Is.rJU;
import com.bytedance.sdk.component.vDE.Is.sWS;
import com.bytedance.sdk.component.vDE.Is.vDE;
import com.bytedance.sdk.component.vDE.Is.vZ;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class EM extends Eq {
    vZ Is = null;

    public EM(PLq pLq) {
        super(pLq);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0048, code lost:
        if (r2 == null) goto L_0x004b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0036 A[SYNTHETIC, Splitter:B:26:0x0036] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0045 A[SYNTHETIC, Splitter:B:39:0x0045] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private byte[] eV(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L_0x004c
            int r1 = r5.length()
            if (r1 != 0) goto L_0x000a
            goto L_0x004c
        L_0x000a:
            r1 = 0
            byte[] r1 = new byte[r1]
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x0042, all -> 0x0032 }
            r2.<init>()     // Catch:{ IOException -> 0x0042, all -> 0x0032 }
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch:{ IOException -> 0x0043, all -> 0x0030 }
            r3.<init>(r2)     // Catch:{ IOException -> 0x0043, all -> 0x0030 }
            java.lang.String r0 = "utf-8"
            byte[] r5 = r5.getBytes(r0)     // Catch:{ IOException -> 0x002e, all -> 0x002b }
            r3.write(r5)     // Catch:{ IOException -> 0x002e, all -> 0x002b }
            r3.close()     // Catch:{ IOException -> 0x0023 }
        L_0x0023:
            byte[] r1 = r2.toByteArray()
            r2.close()     // Catch:{ IOException -> 0x004b }
            goto L_0x004b
        L_0x002b:
            r5 = move-exception
            r0 = r3
            goto L_0x0034
        L_0x002e:
            r0 = r3
            goto L_0x0043
        L_0x0030:
            r5 = move-exception
            goto L_0x0034
        L_0x0032:
            r5 = move-exception
            r2 = r0
        L_0x0034:
            if (r0 == 0) goto L_0x0039
            r0.close()     // Catch:{ IOException -> 0x0039 }
        L_0x0039:
            if (r2 == 0) goto L_0x0041
            r2.toByteArray()
            r2.close()     // Catch:{ IOException -> 0x0041 }
        L_0x0041:
            throw r5
        L_0x0042:
            r2 = r0
        L_0x0043:
            if (r0 == 0) goto L_0x0048
            r0.close()     // Catch:{ IOException -> 0x0048 }
        L_0x0048:
            if (r2 == 0) goto L_0x004b
            goto L_0x0023
        L_0x004b:
            return r1
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTR.vDE.EM.eV(java.lang.String):byte[]");
    }

    public void EM(String str) {
        if (TextUtils.isEmpty(str)) {
            str = JsonUtils.EMPTY_JSON;
        }
        this.Is = vZ.Is(VH.Is("application/json; charset=utf-8"), str);
    }

    public void Is(JSONObject jSONObject) {
        String str;
        if (jSONObject != null) {
            str = jSONObject.toString();
        } else {
            str = JsonUtils.EMPTY_JSON;
        }
        this.Is = vZ.Is(VH.Is("application/json; charset=utf-8"), str);
    }

    public void Is(String str, byte[] bArr) {
        this.Is = vZ.Is(VH.Is(str), bArr);
    }

    public void Is(final Is is) {
        try {
            eAq.Is is2 = new eAq.Is();
            if (TextUtils.isEmpty(this.Da)) {
                is.Is((Eq) this, new IOException("Url is Empty"));
                return;
            }
            if (!TextUtils.isEmpty(this.eV)) {
                is2.Is(this.eV);
            }
            int i = this.rJU;
            if (i > 0) {
                is2.Is(i);
            }
            is2.vDE(this.Da);
            if (this.Is != null) {
                Is(is2);
                is2.Is((Object) Eq());
                this.Eq.Is(is2.Is(this.Is).vDE()).Is(new Eq() {
                    public void Is(vDE vde, IOException iOException) {
                        Is is = is;
                        if (is != null) {
                            is.Is((Eq) EM.this, iOException);
                        }
                    }

                    /* JADX WARNING: Removed duplicated region for block: B:49:0x00f5  */
                    /* JADX WARNING: Removed duplicated region for block: B:51:0x00fd  */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public void Is(com.bytedance.sdk.component.vDE.Is.vDE r17, com.bytedance.sdk.component.vDE.Is.Bm r18) throws java.io.IOException {
                        /*
                            r16 = this;
                            r1 = r16
                            r2 = r18
                            java.lang.String r0 = "content-type"
                            com.bytedance.sdk.component.bTR.Is.Is r3 = r3
                            if (r3 == 0) goto L_0x013c
                            if (r2 != 0) goto L_0x0019
                            com.bytedance.sdk.component.bTR.vDE.EM r0 = com.bytedance.sdk.component.bTR.vDE.EM.this
                            java.io.IOException r2 = new java.io.IOException
                            java.lang.String r4 = "No response"
                            r2.<init>(r4)
                            r3.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r0, (java.io.IOException) r2)
                            return
                        L_0x0019:
                            r3 = 0
                            java.util.HashMap r8 = new java.util.HashMap     // Catch:{ all -> 0x0044 }
                            r8.<init>()     // Catch:{ all -> 0x0044 }
                            com.bytedance.sdk.component.vDE.Is.rJU r4 = r18.bTR()     // Catch:{ all -> 0x0044 }
                            if (r4 == 0) goto L_0x0051
                            r5 = 0
                        L_0x0026:
                            int r6 = r4.Is()     // Catch:{ all -> 0x0044 }
                            if (r5 >= r6) goto L_0x0051
                            java.lang.String r6 = r4.Is(r5)     // Catch:{ all -> 0x0044 }
                            java.lang.String r7 = r4.vDE(r5)     // Catch:{ all -> 0x0044 }
                            r8.put(r6, r7)     // Catch:{ all -> 0x0044 }
                            if (r6 == 0) goto L_0x004e
                            boolean r6 = r6.equalsIgnoreCase(r0)     // Catch:{ all -> 0x0044 }
                            if (r6 == 0) goto L_0x004e
                            if (r7 != 0) goto L_0x0047
                            java.lang.String r6 = ""
                            goto L_0x004b
                        L_0x0044:
                            r0 = move-exception
                            goto L_0x00ec
                        L_0x0047:
                            java.lang.String r6 = r7.toLowerCase()     // Catch:{ all -> 0x0044 }
                        L_0x004b:
                            r8.put(r0, r6)     // Catch:{ all -> 0x0044 }
                        L_0x004e:
                            int r5 = r5 + 1
                            goto L_0x0026
                        L_0x0051:
                            com.bytedance.sdk.component.vDE.Is.sWS r0 = r18.rJU()     // Catch:{ all -> 0x0044 }
                            boolean r4 = com.bytedance.sdk.component.bTR.Eq.Is.Is(r8)     // Catch:{ all -> 0x0044 }
                            if (r4 == 0) goto L_0x0081
                            byte[] r0 = r0.EM()     // Catch:{ all -> 0x0044 }
                            com.bytedance.sdk.component.bTR.vDE r14 = new com.bytedance.sdk.component.bTR.vDE     // Catch:{ all -> 0x0044 }
                            boolean r5 = r18.EM()     // Catch:{ all -> 0x0044 }
                            int r6 = r18.Eq()     // Catch:{ all -> 0x0044 }
                            java.lang.String r7 = r18.eV()     // Catch:{ all -> 0x0044 }
                            long r10 = r18.vDE()     // Catch:{ all -> 0x0044 }
                            long r12 = r18.Is()     // Catch:{ all -> 0x0044 }
                            r9 = 0
                            r4 = r14
                            r4.<init>(r5, r6, r7, r8, r9, r10, r12)     // Catch:{ all -> 0x0044 }
                            r14.Is((byte[]) r0)     // Catch:{ all -> 0x007e }
                            goto L_0x00dc
                        L_0x007e:
                            r0 = move-exception
                            r3 = r14
                            goto L_0x00ec
                        L_0x0081:
                            com.bytedance.sdk.component.bTR.vDE.EM r4 = com.bytedance.sdk.component.bTR.vDE.EM.this     // Catch:{ all -> 0x0044 }
                            boolean r4 = r4.VH     // Catch:{ all -> 0x0044 }
                            if (r4 == 0) goto L_0x00bc
                            byte[] r14 = r0.EM()     // Catch:{ all -> 0x0044 }
                            java.lang.String r9 = new java.lang.String     // Catch:{ all -> 0x0044 }
                            com.bytedance.sdk.component.bTR.vDE.EM r4 = com.bytedance.sdk.component.bTR.vDE.EM.this     // Catch:{ all -> 0x0044 }
                            com.bytedance.sdk.component.vDE.Is.VH r0 = r4.Is((com.bytedance.sdk.component.vDE.Is.sWS) r0)     // Catch:{ all -> 0x0044 }
                            java.nio.charset.Charset r0 = r4.Is((com.bytedance.sdk.component.vDE.Is.VH) r0)     // Catch:{ all -> 0x0044 }
                            r9.<init>(r14, r0)     // Catch:{ all -> 0x0044 }
                            com.bytedance.sdk.component.bTR.vDE r15 = new com.bytedance.sdk.component.bTR.vDE     // Catch:{ all -> 0x0044 }
                            boolean r5 = r18.EM()     // Catch:{ all -> 0x0044 }
                            int r6 = r18.Eq()     // Catch:{ all -> 0x0044 }
                            java.lang.String r7 = r18.eV()     // Catch:{ all -> 0x0044 }
                            long r10 = r18.vDE()     // Catch:{ all -> 0x0044 }
                            long r12 = r18.Is()     // Catch:{ all -> 0x0044 }
                            r4 = r15
                            r4.<init>(r5, r6, r7, r8, r9, r10, r12)     // Catch:{ all -> 0x0044 }
                            r15.Is((byte[]) r14)     // Catch:{ all -> 0x00b9 }
                            r14 = r15
                            goto L_0x00dc
                        L_0x00b9:
                            r0 = move-exception
                            r3 = r15
                            goto L_0x00ec
                        L_0x00bc:
                            if (r0 == 0) goto L_0x00e2
                            com.bytedance.sdk.component.bTR.vDE r14 = new com.bytedance.sdk.component.bTR.vDE     // Catch:{ all -> 0x0044 }
                            boolean r5 = r18.EM()     // Catch:{ all -> 0x0044 }
                            int r6 = r18.Eq()     // Catch:{ all -> 0x0044 }
                            java.lang.String r7 = r18.eV()     // Catch:{ all -> 0x0044 }
                            java.lang.String r9 = r0.vDE()     // Catch:{ all -> 0x0044 }
                            long r10 = r18.vDE()     // Catch:{ all -> 0x0044 }
                            long r12 = r18.Is()     // Catch:{ all -> 0x0044 }
                            r4 = r14
                            r4.<init>(r5, r6, r7, r8, r9, r10, r12)     // Catch:{ all -> 0x0044 }
                        L_0x00dc:
                            com.bytedance.sdk.component.bTR.vDE.EM r0 = com.bytedance.sdk.component.bTR.vDE.EM.this     // Catch:{ all -> 0x007e }
                            r0.Is((com.bytedance.sdk.component.bTR.vDE) r14, (com.bytedance.sdk.component.vDE.Is.Bm) r2)     // Catch:{ all -> 0x007e }
                            goto L_0x00f3
                        L_0x00e2:
                            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0044 }
                            java.lang.String r4 = r18.eV()     // Catch:{ all -> 0x0044 }
                            r0.<init>(r4)     // Catch:{ all -> 0x0044 }
                            throw r0     // Catch:{ all -> 0x0044 }
                        L_0x00ec:
                            java.io.IOException r4 = new java.io.IOException
                            r4.<init>(r0)
                            r14 = r3
                            r3 = r4
                        L_0x00f3:
                            if (r14 == 0) goto L_0x00fd
                            com.bytedance.sdk.component.bTR.Is.Is r0 = r3
                            com.bytedance.sdk.component.bTR.vDE.EM r2 = com.bytedance.sdk.component.bTR.vDE.EM.this
                            r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r2, (com.bytedance.sdk.component.bTR.vDE) r14)
                            return
                        L_0x00fd:
                            com.bytedance.sdk.component.bTR.Is.Is r0 = r3
                            boolean r4 = r0 instanceof com.bytedance.sdk.component.bTR.Is.vDE
                            java.lang.String r5 = "Unexpected exception"
                            if (r4 == 0) goto L_0x0130
                            com.bytedance.sdk.component.bTR.Is.vDE r0 = (com.bytedance.sdk.component.bTR.Is.vDE) r0
                            com.bytedance.sdk.component.bTR.vDE.EM r4 = com.bytedance.sdk.component.bTR.vDE.EM.this
                            if (r3 != 0) goto L_0x0110
                            java.io.IOException r3 = new java.io.IOException
                            r3.<init>(r5)
                        L_0x0110:
                            com.bytedance.sdk.component.bTR.vDE r15 = new com.bytedance.sdk.component.bTR.vDE
                            boolean r6 = r18.EM()
                            int r7 = r18.Eq()
                            java.lang.String r8 = r18.eV()
                            long r11 = r18.vDE()
                            long r13 = r18.Is()
                            r9 = 0
                            r10 = 0
                            r5 = r15
                            r5.<init>(r6, r7, r8, r9, r10, r11, r13)
                            r0.Is(r4, r3, r15)
                            return
                        L_0x0130:
                            com.bytedance.sdk.component.bTR.vDE.EM r2 = com.bytedance.sdk.component.bTR.vDE.EM.this
                            if (r3 != 0) goto L_0x0139
                            java.io.IOException r3 = new java.io.IOException
                            r3.<init>(r5)
                        L_0x0139:
                            r0.Is((com.bytedance.sdk.component.bTR.vDE.Eq) r2, (java.io.IOException) r3)
                        L_0x013c:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTR.vDE.EM.AnonymousClass1.Is(com.bytedance.sdk.component.vDE.Is.vDE, com.bytedance.sdk.component.vDE.Is.Bm):void");
                    }
                });
            } else if (is != null) {
                is.Is((Eq) this, new IOException("RequestBody is null, content type is not support!!"));
            }
        } catch (Throwable th) {
            is.Is((Eq) this, new IOException(th.getMessage()));
        }
    }

    public com.bytedance.sdk.component.bTR.vDE Is() {
        com.bytedance.sdk.component.bTR.vDE vde;
        try {
            eAq.Is is = new eAq.Is();
            if (TextUtils.isEmpty(this.Da)) {
                return new com.bytedance.sdk.component.bTR.vDE(false, 5000, "URL_NULL_MSG", (Map<String, String>) null, "URL_NULL_BODY", 1, 1);
            }
            is.vDE(this.Da);
            if (this.Is == null) {
                return new com.bytedance.sdk.component.bTR.vDE(false, 5000, "BODY_NULL_MSG", (Map<String, String>) null, "BODY_NULL_BODY", 1, 1);
            }
            Is(is);
            is.Is((Object) Eq());
            Bm vDE = this.Eq.Is(is.Is(this.Is).vDE()).vDE();
            if (vDE == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            rJU bTR = vDE.bTR();
            if (bTR != null) {
                for (int i = 0; i < bTR.Is(); i++) {
                    String Is2 = bTR.Is(i);
                    String vDE2 = bTR.vDE(i);
                    hashMap.put(Is2, vDE2);
                    if (Is2 != null && Is2.equalsIgnoreCase("content-type")) {
                        hashMap.put("content-type", vDE2 == null ? "" : vDE2.toLowerCase());
                    }
                }
            }
            sWS rJU = vDE.rJU();
            if (com.bytedance.sdk.component.bTR.Eq.Is.Is(hashMap)) {
                byte[] EM = rJU.EM();
                vde = new com.bytedance.sdk.component.bTR.vDE(vDE.EM(), vDE.Eq(), vDE.eV(), hashMap, (String) null, vDE.vDE(), vDE.Is());
                vde.Is(EM);
            } else if (this.VH) {
                byte[] EM2 = rJU.EM();
                com.bytedance.sdk.component.bTR.vDE vde2 = new com.bytedance.sdk.component.bTR.vDE(vDE.EM(), vDE.Eq(), vDE.eV(), hashMap, new String(EM2, Is(Is(rJU))), vDE.vDE(), vDE.Is());
                vde2.Is(EM2);
                vde = vde2;
            } else if (rJU != null) {
                vde = new com.bytedance.sdk.component.bTR.vDE(vDE.EM(), vDE.Eq(), vDE.eV(), hashMap, rJU.vDE(), vDE.vDE(), vDE.Is());
            } else {
                throw new IOException(vDE.eV());
            }
            Is(vde, vDE);
            return vde;
        } catch (Throwable th) {
            return new com.bytedance.sdk.component.bTR.vDE(false, 5001, th.getMessage(), (Map<String, String>) null, "BODY_NULL_BODY", 1, 1);
        }
    }

    public void Is(String str, boolean z) {
        if (z) {
            Is("application/json; charset=utf-8", eV(str));
            vDE("Content-Encoding", "gzip");
            return;
        }
        EM(str);
    }

    /* access modifiers changed from: private */
    public Charset Is(VH vh) {
        if (vh == null) {
            return com.bytedance.sdk.component.vDE.Is.vDE.VH.Is;
        }
        try {
            return vh.Is(com.bytedance.sdk.component.vDE.Is.vDE.VH.Is);
        } catch (Exception unused) {
            return com.bytedance.sdk.component.vDE.Is.vDE.VH.Is;
        }
    }

    /* access modifiers changed from: private */
    public VH Is(sWS sws) {
        try {
            return sws.eV();
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void Is(com.bytedance.sdk.component.bTR.vDE vde, Bm bm) {
        if (vde != null && bm != null) {
            vde.Is(bm.Da());
        }
    }
}
