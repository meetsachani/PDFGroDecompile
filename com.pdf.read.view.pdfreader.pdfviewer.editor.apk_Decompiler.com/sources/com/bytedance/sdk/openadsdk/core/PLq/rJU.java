package com.bytedance.sdk.openadsdk.core.PLq;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class rJU {
    final Set<Pair<View, FriendlyObstructionPurpose>> Is = new HashSet();
    private bTR vDE;

    private rJU() {
        eV.Is(uQ.Is());
    }

    /* access modifiers changed from: private */
    public void Da() {
        bTR btr = this.vDE;
        if (btr != null) {
            try {
                btr.Eq();
            } catch (Throwable unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public void bTR() {
        bTR btr = this.vDE;
        if (btr != null) {
            try {
                btr.EM();
            } catch (Throwable unused) {
            }
        }
    }

    private Handler eV() {
        return VH.vDE();
    }

    /* access modifiers changed from: private */
    public void rJU() {
        if (this.vDE != null) {
            try {
                Is((View) null, (FriendlyObstructionPurpose) null);
                this.vDE.vDE();
            } catch (Throwable unused) {
            }
        }
    }

    public void EM() {
        if (C6887OooO0oo.Wja3o2vx62()) {
            Da();
        } else {
            eV().post(new Runnable() {
                public void run() {
                    rJU.this.Da();
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void vDE(WebView webView) {
        try {
            if (this.vDE == null) {
                this.vDE = Da.Is(webView);
            }
        } catch (Throwable th) {
            ySz.Eq("createWebViewSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap hashMap = new HashMap();
            hashMap.put("scene", "createWebViewSession");
            hashMap.put("message", th.getMessage());
            eV.Is((Map<String, String>) hashMap);
        }
    }

    public void Eq() {
        if (C6887OooO0oo.Wja3o2vx62()) {
            bTR();
        } else {
            eV().post(new Runnable() {
                public void run() {
                    rJU.this.bTR();
                }
            });
        }
    }

    public static rJU Is() {
        return new rJU();
    }

    /* access modifiers changed from: private */
    public void vDE(View view, Set<nO> set) {
        try {
            if (this.vDE == null) {
                this.vDE = Da.Is(view, set);
            }
        } catch (Throwable th) {
            ySz.Eq("createVideoSession failed : ".concat(String.valueOf(th)), new Object[0]);
            HashMap hashMap = new HashMap();
            hashMap.put("scene", "createVideoSession");
            hashMap.put("message", th.getMessage());
            eV.Is((Map<String, String>) hashMap);
        }
    }

    public void Is(final WebView webView) {
        if (webView != null && this.vDE == null) {
            if (C6887OooO0oo.Wja3o2vx62()) {
                vDE(webView);
            } else {
                eV().post(new Runnable() {
                    public void run() {
                        rJU.this.vDE(webView);
                    }
                });
            }
        }
    }

    public void Is(final View view, final Set<nO> set) {
        if (this.vDE == null && view != null && set != null) {
            if (C6887OooO0oo.Wja3o2vx62()) {
                vDE(view, set);
            } else {
                eV().post(new Runnable() {
                    public void run() {
                        rJU.this.vDE(view, (Set<nO>) set);
                    }
                });
            }
        }
    }

    public void vDE() {
        if (C6887OooO0oo.Wja3o2vx62()) {
            rJU();
        } else {
            eV().post(new Runnable() {
                public void run() {
                    rJU.this.rJU();
                }
            });
        }
    }

    public void Is(final boolean z, final float f) {
        if (C6887OooO0oo.Wja3o2vx62()) {
            vDE(z, f);
        } else {
            eV().post(new Runnable() {
                public void run() {
                    rJU.this.vDE(z, f);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void vDE(boolean z, float f) {
        if (this.vDE != null) {
            try {
                Is((View) null, (FriendlyObstructionPurpose) null);
                this.vDE.Is(z, f);
            } catch (Throwable unused) {
            }
        }
    }

    public void Is(@Nullable final View view, @Nullable final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (C6887OooO0oo.Wja3o2vx62()) {
            vDE(view, friendlyObstructionPurpose);
        } else {
            eV().post(new Runnable() {
                public void run() {
                    rJU.this.vDE(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void vDE(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        bTR btr = this.vDE;
        if (btr != null) {
            if (!(view == null || friendlyObstructionPurpose == null)) {
                btr.Is(view, friendlyObstructionPurpose);
            }
            if (this.Is.size() > 0) {
                btr.Is(this.Is);
                this.Is.clear();
            }
        } else if (view != null && friendlyObstructionPurpose != null) {
            try {
                this.Is.add(new Pair(view, friendlyObstructionPurpose));
            } catch (Throwable unused) {
            }
        }
    }

    public void Is(final long j, final boolean z) {
        if (C6887OooO0oo.Wja3o2vx62()) {
            vDE(j, z);
        } else {
            eV().post(new Runnable() {
                public void run() {
                    rJU.this.vDE(j, z);
                }
            });
        }
    }

    public void Is(final boolean z) {
        if (C6887OooO0oo.Wja3o2vx62()) {
            vDE(z);
        } else {
            eV().post(new Runnable() {
                public void run() {
                    rJU.this.vDE(z);
                }
            });
        }
    }

    public void vDE(long j, boolean z) {
        bTR btr = this.vDE;
        if (btr != null) {
            try {
                btr.Is(((float) j) / 1000.0f, z);
            } catch (Throwable unused) {
            }
        }
    }

    public void Is(final int i) {
        if (C6887OooO0oo.Wja3o2vx62()) {
            vDE(i);
        } else {
            eV().post(new Runnable() {
                public void run() {
                    rJU.this.vDE(i);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void vDE(boolean z) {
        bTR btr = this.vDE;
        if (btr != null) {
            try {
                btr.Is(z);
            } catch (Throwable unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public void vDE(int i) {
        bTR btr = this.vDE;
        if (btr != null) {
            try {
                btr.vDE(i);
            } catch (Throwable unused) {
            }
        }
    }
}
