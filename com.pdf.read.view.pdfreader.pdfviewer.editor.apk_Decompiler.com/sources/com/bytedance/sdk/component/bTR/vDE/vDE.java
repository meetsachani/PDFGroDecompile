package com.bytedance.sdk.component.bTR.vDE;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.vDE.Is.Bm;
import com.bytedance.sdk.component.vDE.Is.Eq;
import com.bytedance.sdk.component.vDE.Is.Is;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.bTR;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.component.vDE.Is.rJU;
import com.bytedance.sdk.component.vDE.Is.sWS;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class vDE extends Eq {
    public static final Is Is = new Is.C0061Is().Is().vDE();
    public static final Is vDE = new Is.C0061Is().vDE();
    private boolean PLq = false;
    private Map<String, String> eAq = new HashMap();
    private Is nO = Is;

    public vDE(PLq pLq) {
        super(pLq);
    }

    public void Is(boolean z) {
        this.PLq = z;
    }

    public void Is(final com.bytedance.sdk.component.bTR.Is.Is is) {
        try {
            eAq.Is is2 = new eAq.Is();
            if (this.PLq) {
                is2.vDE(this.Da);
            } else {
                bTR.Is is3 = new bTR.Is();
                Uri parse = Uri.parse(this.Da);
                is3.Is(parse.getScheme());
                is3.vDE(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                        encodedPath = encodedPath.substring(1);
                    }
                    is3.Eq(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String next : queryParameterNames) {
                        this.eAq.put(next, parse.getQueryParameter(next));
                    }
                }
                for (Map.Entry next2 : this.eAq.entrySet()) {
                    String str = (String) next2.getKey();
                    String str2 = (String) next2.getValue();
                    if (!TextUtils.isEmpty(str)) {
                        String encode = URLEncoder.encode(str, C.UTF8_NAME);
                        if (str2 == null) {
                            str2 = "";
                        }
                        is3.Is(encode, URLEncoder.encode(str2, C.UTF8_NAME));
                    }
                }
                is2.Is(is3.vDE());
            }
            Is(is2);
            is2.Is(this.nO);
            is2.Is((Object) Eq());
            if (!TextUtils.isEmpty(this.eV)) {
                is2.Is(this.eV);
            }
            int i = this.rJU;
            if (i > 0) {
                is2.Is(i);
            }
            this.Eq.Is(is2.Is().vDE()).Is(new Eq() {
                public void Is(com.bytedance.sdk.component.vDE.Is.vDE vde, IOException iOException) {
                    com.bytedance.sdk.component.bTR.Is.Is is = is;
                    if (is != null) {
                        is.Is((Eq) vDE.this, iOException);
                    }
                }

                public void Is(com.bytedance.sdk.component.vDE.Is.vDE vde, Bm bm) throws IOException {
                    String vDE2;
                    if (is != null) {
                        HashMap hashMap = new HashMap();
                        if (bm != null) {
                            rJU bTR = bm.bTR();
                            if (bTR != null) {
                                for (int i = 0; i < bTR.Is(); i++) {
                                    hashMap.put(bTR.Is(i), bTR.vDE(i));
                                }
                            }
                            sWS rJU = bm.rJU();
                            if (rJU == null) {
                                vDE2 = "";
                            } else {
                                vDE2 = rJU.vDE();
                            }
                            is.Is((Eq) vDE.this, new com.bytedance.sdk.component.bTR.vDE(bm.EM(), bm.Eq(), bm.eV(), hashMap, vDE2, bm.vDE(), bm.Is()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (is != null) {
                is.Is((Eq) this, new IOException(th.getMessage()));
            }
        }
    }

    public com.bytedance.sdk.component.bTR.vDE Is() {
        try {
            eAq.Is is = new eAq.Is();
            String str = "";
            if (this.PLq) {
                is.vDE(this.Da);
            } else {
                bTR.Is is2 = new bTR.Is();
                Uri parse = Uri.parse(this.Da);
                is2.Is(parse.getScheme());
                is2.vDE(parse.getHost());
                String encodedPath = parse.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
                        encodedPath = encodedPath.substring(1);
                    }
                    is2.Eq(encodedPath);
                }
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String next : queryParameterNames) {
                        this.eAq.put(next, parse.getQueryParameter(next));
                    }
                }
                for (Map.Entry next2 : this.eAq.entrySet()) {
                    String str2 = (String) next2.getKey();
                    String str3 = (String) next2.getValue();
                    if (!TextUtils.isEmpty(str2)) {
                        String encode = URLEncoder.encode(str2, C.UTF8_NAME);
                        if (str3 == null) {
                            str3 = str;
                        }
                        is2.Is(encode, URLEncoder.encode(str3, C.UTF8_NAME));
                    }
                }
                is.Is(is2.vDE());
            }
            Is(is);
            is.Is(this.nO);
            is.Is((Object) Eq());
            Bm vDE2 = this.Eq.Is(is.Is().vDE()).vDE();
            if (vDE2 == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            rJU bTR = vDE2.bTR();
            if (bTR != null) {
                for (int i = 0; i < bTR.Is(); i++) {
                    hashMap.put(bTR.Is(i), bTR.vDE(i));
                }
            }
            sWS rJU = vDE2.rJU();
            if (rJU != null) {
                str = rJU.vDE();
            }
            return new com.bytedance.sdk.component.bTR.vDE(vDE2.EM(), vDE2.Eq(), vDE2.eV(), hashMap, str, vDE2.vDE(), vDE2.Is());
        } catch (Throwable unused) {
            return null;
        }
    }
}
