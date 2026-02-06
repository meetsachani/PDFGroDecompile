package com.bytedance.sdk.openadsdk.ID.Is;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.eV.Da;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.eV.nO;
import com.bytedance.sdk.openadsdk.VH.EM;
import com.bytedance.sdk.openadsdk.VH.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;

public class Is {

    /* renamed from: com.bytedance.sdk.openadsdk.ID.Is.Is$Is  reason: collision with other inner class name */
    public interface C0066Is {
        void Is(int i, String str, Throwable th);

        void Is(String str, vDE vde);
    }

    public void Is(com.bytedance.sdk.openadsdk.ID.Is is, final C0066Is is2, int i, int i2, ImageView.ScaleType scaleType, String str, final int i3, feP fep) {
        nO Is = EM.Is(is.Is).Is(is.vDE).Is(i).vDE(i2).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is())).vDE(str).Is(scaleType).Is(!TextUtils.isEmpty(str));
        if (i3 > 0) {
            Is.Eq(2).Is((Da) new Da() {
                public Bitmap Is(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.EM.Is.Is(uQ.Is(), bitmap, i3);
                }
            });
        } else {
            Is.Eq(1);
        }
        Is.Is((YWK) new vDE(fep, is.Is, new YWK() {
            public void Is(PLq pLq) {
                Is.this.Is(pLq, is2);
            }

            public void Is(int i, String str, Throwable th) {
                Is.this.Is(i, str, th, is2);
            }
        }));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: android.graphics.Bitmap} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(com.bytedance.sdk.component.eV.PLq r5, com.bytedance.sdk.openadsdk.ID.Is.Is.C0066Is r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L_0x0059
            java.lang.Object r0 = r5.vDE()
            int r1 = r4.Is(r5)
            boolean r2 = r0 instanceof android.graphics.drawable.Drawable
            if (r2 == 0) goto L_0x001d
            java.lang.String r5 = r5.Is()
            com.bytedance.sdk.openadsdk.ID.Is.vDE r2 = new com.bytedance.sdk.openadsdk.ID.Is.vDE
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r2.<init>((android.graphics.drawable.Drawable) r0, (int) r1)
            r6.Is(r5, r2)
            return
        L_0x001d:
            boolean r2 = r0 instanceof byte[]
            if (r2 == 0) goto L_0x0030
            java.lang.String r5 = r5.Is()
            com.bytedance.sdk.openadsdk.ID.Is.vDE r2 = new com.bytedance.sdk.openadsdk.ID.Is.vDE
            byte[] r0 = (byte[]) r0
            r2.<init>((byte[]) r0, (int) r1)
            r6.Is(r5, r2)
            return
        L_0x0030:
            boolean r2 = r0 instanceof android.graphics.Bitmap
            r3 = 0
            if (r2 == 0) goto L_0x0053
            java.lang.Object r2 = r5.Eq()
            boolean r2 = r2 instanceof android.graphics.Bitmap
            if (r2 == 0) goto L_0x0044
            java.lang.Object r2 = r5.Eq()
            r3 = r2
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
        L_0x0044:
            java.lang.String r5 = r5.Is()
            com.bytedance.sdk.openadsdk.ID.Is.vDE r2 = new com.bytedance.sdk.openadsdk.ID.Is.vDE
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r2.<init>(r0, r3, r1)
            r6.Is(r5, r2)
            return
        L_0x0053:
            r5 = 0
            java.lang.String r0 = "not bitmap or gif result!"
            r6.Is(r5, r0, r3)
        L_0x0059:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.ID.Is.Is.Is(com.bytedance.sdk.component.eV.PLq, com.bytedance.sdk.openadsdk.ID.Is.Is$Is):void");
    }

    private int Is(PLq pLq) {
        String str;
        Map<String, String> EM = pLq.EM();
        if (EM == null || (str = EM.get(CampaignEx.JSON_KEY_IMAGE_SIZE)) == null || !(str instanceof Integer)) {
            return 0;
        }
        return ((Integer) str).intValue();
    }

    public void Is(int i, String str, Throwable th, C0066Is is) {
        if (is != null) {
            is.Is(i, str, th);
        }
    }
}
