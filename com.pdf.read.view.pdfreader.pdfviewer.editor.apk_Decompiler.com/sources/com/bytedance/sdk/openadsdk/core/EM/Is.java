package com.bytedance.sdk.openadsdk.core.EM;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.component.utils.eV;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.eAq.Eq.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    /* access modifiers changed from: private */
    public final ConcurrentHashMap<String, Long> Eq = new ConcurrentHashMap<>();
    private final List<String> Is = new CopyOnWriteArrayList();
    private final Eq vDE = new Eq(5, 5, true);

    /* renamed from: com.bytedance.sdk.openadsdk.core.EM.Is$Is  reason: collision with other inner class name */
    public static class C0073Is {
        /* access modifiers changed from: private */
        public static final Is Is = new Is();
    }

    private boolean Eq(String str) {
        return !this.Is.contains(str);
    }

    public File vDE(String str) {
        String str2;
        String Is2 = eV.Is(str);
        if (Is2 == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (vDE.Eq()) {
            str2 = C2371HISPj7KHQ7.OyIbF7L6XB(name, "/music/");
        } else {
            str2 = C2371HISPj7KHQ7.OyIbF7L6XB(name, "//music/");
        }
        return bTR.Is(uQ.Is(), vDE.Eq(), str2, Is2);
    }

    public void Eq() {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("music_preload_start", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                EM Is2 = EM.vDE().Is("music_preload_start");
                Is2.Is();
                return Is2;
            }
        });
    }

    public static Is Is() {
        return C0073Is.Is;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.model.Is is) {
        List<feP> eV = is.eV();
        if (eV != null && eV.size() != 0) {
            for (int i = 0; i < eV.size(); i++) {
                feP fep = eV.get(i);
                if (fep != null) {
                    Is(fep);
                }
            }
        }
    }

    public InputStream Is(String str) {
        File vDE2 = vDE(str);
        if (vDE2 != null && Is(vDE2)) {
            try {
                return new FileInputStream(vDE2);
            } catch (Exception e) {
                ySz.Eq("MusicCacheManager", e.getMessage());
            }
        }
        return null;
    }

    private void Is(feP fep) {
        feP.Is RP;
        String PLq;
        if (fep != null && (RP = fep.RP()) != null && (PLq = RP.PLq()) != null && PLq.contains("music_url")) {
            Eq();
            String EM = RP.EM();
            if (TextUtils.isEmpty(EM)) {
                try {
                    new JSONObject().put("result", 0);
                } catch (JSONException e) {
                    ySz.Eq("MusicCacheManager", e.getMessage());
                }
                Is(0, -1, Sdk$SDKError.Reason.AD_NO_FILL_VALUE, "music url string is null");
                return;
            }
            File vDE2 = vDE(EM);
            if (vDE2 != null) {
                vDE2.getPath();
                if (Is(vDE2)) {
                    Is(2, -1, -1, (String) null);
                } else {
                    Is(fep, EM, vDE2);
                }
            }
        }
    }

    public void vDE() {
        File Is2 = Is(uQ.Is(), vDE.Eq());
        Is2.getAbsolutePath();
        try {
            this.vDE.Is(Is2);
        } catch (IOException e) {
            ySz.Is("MusicCacheManager", "trimFileCache fail", e);
        }
    }

    private boolean Is(File file) {
        return file.exists() && file.length() != 0;
    }

    private void Is(feP fep, String str, File file) {
        if (Eq(str)) {
            this.Eq.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.bTR.vDE.Is EM = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().EM();
            EM.vDE(str);
            EM.Is(file.getParent(), file.getName());
            EM.Eq(str);
            this.Is.add(str);
            EM.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                    vde.Eq();
                    vde.Is();
                    String Eq = eq.Eq();
                    Long l = (Long) Is.this.Eq.get(Eq);
                    if (vde.rJU() && vde.eV() != null && vde.eV().exists()) {
                        vde.eV();
                        if (l != null) {
                            Is.this.Eq.remove(Eq);
                            Is.this.Is(1, SystemClock.elapsedRealtime() - l.longValue(), -1, (String) null);
                        }
                        try {
                            bTR.vDE(vde.eV());
                        } catch (IOException e) {
                            ySz.Eq("MusicCacheManager", e.getMessage());
                        }
                    }
                    if (!vde.rJU() && l != null) {
                        Is.this.Is(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                    }
                }

                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                    Long l = (Long) Is.this.Eq.get(eq.Eq());
                    if (l != null) {
                        Is.this.Is(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private File Is(Context context, boolean z) {
        String str;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (vDE.Eq()) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(name, "/music");
        } else {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(name, "//music");
        }
        return bTR.Is(context, z, str);
    }

    /* access modifiers changed from: private */
    public void Is(int i, long j, int i2, String str) {
        final int i3 = i;
        final long j2 = j;
        final String str2 = str;
        final int i4 = i2;
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("music_preload_finish", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i3);
                long j = j2;
                if (j != -1) {
                    jSONObject.put("load_duration", j);
                }
                EM vDE2 = EM.vDE().Is("music_preload_finish").vDE(jSONObject.toString());
                if (!TextUtils.isEmpty(str2)) {
                    vDE2.vDE(i4);
                    vDE2.rJU(str2);
                }
                vDE2.Is();
                return vDE2;
            }
        });
    }

    public void Is(final boolean z) {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("music_cache", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z);
                EM vDE2 = EM.vDE().Is("music_cache").vDE(jSONObject.toString());
                vDE2.Is();
                return vDE2;
            }
        });
    }
}
