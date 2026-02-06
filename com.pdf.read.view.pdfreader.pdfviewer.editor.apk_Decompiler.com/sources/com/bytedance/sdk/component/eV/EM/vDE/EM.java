package com.bytedance.sdk.component.eV.EM.vDE;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.eV.Dv;
import com.bytedance.sdk.component.eV.EM.Eq.Eq;
import com.bytedance.sdk.component.eV.EM.Eq.Is;
import com.bytedance.sdk.component.eV.EM.Eq.vDE.Is;
import com.bytedance.sdk.component.eV.vDE;
import com.bytedance.sdk.component.utils.PLq;
import com.bytedance.sdk.component.utils.rJU;
import java.util.Map;

public class EM<T> implements rJU {
    private void vDE(final Eq eq, final byte[] bArr, final Is is) {
        try {
            new com.bytedance.sdk.component.eV.EM.Eq.vDE.Is().Is(bArr, eq.uQ(), (Is.C0053Is) new Is.C0053Is() {
                public void Is(Drawable drawable) {
                    is.Is(new com.bytedance.sdk.component.eV.EM.Eq.EM().Is(eq, drawable, (Map<String, String>) null, true));
                }

                public void Is() {
                    is.Is(1002, "decode gif fail", new Exception("decode gif fail"));
                }

                public void Is(byte[] bArr) {
                    if (rJU.Is(bArr)) {
                        EM.this.Is(eq, bArr, true, is);
                    } else {
                        is.Is(1001, "result type is gif but data not image", new Exception("gif not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            is.Is(2000, "decode gif error", th);
        }
    }

    public boolean Is(Eq eq, Dv dv, com.bytedance.sdk.component.eV.EM.Eq.Is is) {
        byte[] Bm = eq.Bm();
        if (Bm == null) {
            is.Is(2000, "imageData is empty", new Exception("imageData is empty"));
            return false;
        }
        int eAq = eq.eAq();
        eq.Is(Bm.length);
        boolean z = true;
        if (eAq == 2) {
            if (rJU.vDE(Bm) || PLq.Is(Bm, 0)) {
                z = false;
            }
            if (rJU.Is(Bm)) {
                Is(eq, Bm, z, is);
            } else {
                is.Is(1001, "result type is bit but data not image", new Exception("not image format"));
            }
        } else if (eAq == 3) {
            is.Is(new com.bytedance.sdk.component.eV.EM.Eq.EM().Is(eq, Bm, (Map<String, String>) null, rJU.vDE(Bm)));
        } else if (rJU.vDE(Bm)) {
            vDE(eq, Bm, is);
        } else if (PLq.Is(Bm, 0)) {
            Is(eq, Bm, is);
        } else if (rJU.Is(Bm)) {
            Is(eq, Bm, true, is);
        } else {
            is.Is(1001, "is not supprot image type", new Exception("not supprot image type"));
        }
        return false;
    }

    private void Is(final Eq eq, final byte[] bArr, final com.bytedance.sdk.component.eV.EM.Eq.Is is) {
        try {
            new com.bytedance.sdk.component.eV.EM.Eq.vDE.Is().Is(bArr, new Is.C0053Is() {
                public void Is(Drawable drawable) {
                    is.Is(new com.bytedance.sdk.component.eV.EM.Eq.EM().Is(eq, drawable, (Map<String, String>) null, false));
                }

                public void Is() {
                    is.Is(1002, "decode webp animate fail", new Exception("decode webp animate fail"));
                }

                public void Is(byte[] bArr) {
                    if (rJU.Is(bArr)) {
                        EM.this.Is(eq, bArr, true, is);
                    } else {
                        is.Is(1001, "result type is webp animated but data not image", new Exception("webp animated not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            is.Is(2000, "decode webp animation error", th);
        }
    }

    public String Is() {
        return "decode";
    }

    /* access modifiers changed from: private */
    public void Is(Eq eq, byte[] bArr, boolean z, com.bytedance.sdk.component.eV.EM.Eq.Is is) {
        try {
            com.bytedance.sdk.component.eV.EM.Eq.rJU uQ = eq.uQ();
            Bitmap Is = uQ.Is(eq).Is(bArr);
            if (Is != null) {
                eq.nO();
                eq.Is();
                Is.getWidth();
                Is.getHeight();
                Is.getByteCount();
                is.Is(new com.bytedance.sdk.component.eV.EM.Eq.EM().Is(eq, Is, (Map<String, String>) null, false));
                if (z) {
                    Is(eq.ID(), uQ, eq.nO(), Is);
                    return;
                }
                return;
            }
            eq.nO();
            eq.Is();
            is.Is(1002, "decode failed bitmap null", new Exception("decode failed bitmap null"));
        } catch (Throwable th) {
            eq.nO();
            eq.Is();
            is.Is(1002, "decode failed:" + th.getMessage(), th);
        }
    }

    private void Is(vDE vde, com.bytedance.sdk.component.eV.EM.Eq.rJU rju, String str, Bitmap bitmap) {
        if (vde != null && rju != null && vde.eV()) {
            rju.Is(vde).Is(str, bitmap);
        }
    }
}
