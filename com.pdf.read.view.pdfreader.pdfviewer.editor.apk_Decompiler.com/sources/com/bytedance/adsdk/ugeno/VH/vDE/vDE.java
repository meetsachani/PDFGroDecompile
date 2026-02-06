package com.bytedance.adsdk.ugeno.VH.vDE;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.vDE.Is;

public class vDE extends com.bytedance.adsdk.ugeno.vDE.Is<Is> {
    private Is YOp;

    public static class Is extends Is.C0040Is {
        protected int SSI = -1;

        public Is(com.bytedance.adsdk.ugeno.vDE.Is is) {
            super(is);
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private int vDE(java.lang.String r6) {
            /*
                r5 = this;
                r0 = 5
                r1 = 3
                r2 = 1
                r6.getClass()
                r3 = -1
                int r4 = r6.hashCode()
                switch(r4) {
                    case -1383228885: goto L_0x0052;
                    case -1364013995: goto L_0x0047;
                    case -348726240: goto L_0x003c;
                    case 115029: goto L_0x0031;
                    case 3317767: goto L_0x0026;
                    case 108511772: goto L_0x001b;
                    case 1063616078: goto L_0x0010;
                    default: goto L_0x000e;
                }
            L_0x000e:
                r6 = r3
                goto L_0x005c
            L_0x0010:
                java.lang.String r4 = "center_horizontal"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L_0x0019
                goto L_0x000e
            L_0x0019:
                r6 = 6
                goto L_0x005c
            L_0x001b:
                java.lang.String r4 = "right"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L_0x0024
                goto L_0x000e
            L_0x0024:
                r6 = r0
                goto L_0x005c
            L_0x0026:
                java.lang.String r4 = "left"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L_0x002f
                goto L_0x000e
            L_0x002f:
                r6 = 4
                goto L_0x005c
            L_0x0031:
                java.lang.String r4 = "top"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L_0x003a
                goto L_0x000e
            L_0x003a:
                r6 = r1
                goto L_0x005c
            L_0x003c:
                java.lang.String r4 = "center_vertical"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L_0x0045
                goto L_0x000e
            L_0x0045:
                r6 = 2
                goto L_0x005c
            L_0x0047:
                java.lang.String r4 = "center"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L_0x0050
                goto L_0x000e
            L_0x0050:
                r6 = r2
                goto L_0x005c
            L_0x0052:
                java.lang.String r4 = "bottom"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L_0x005b
                goto L_0x000e
            L_0x005b:
                r6 = 0
            L_0x005c:
                switch(r6) {
                    case 0: goto L_0x006e;
                    case 1: goto L_0x006b;
                    case 2: goto L_0x0068;
                    case 3: goto L_0x0065;
                    case 4: goto L_0x0063;
                    case 5: goto L_0x0070;
                    case 6: goto L_0x0061;
                    default: goto L_0x005f;
                }
            L_0x005f:
                r0 = r3
                goto L_0x0070
            L_0x0061:
                r0 = r2
                goto L_0x0070
            L_0x0063:
                r0 = r1
                goto L_0x0070
            L_0x0065:
                r0 = 48
                goto L_0x0070
            L_0x0068:
                r0 = 16
                goto L_0x0070
            L_0x006b:
                r0 = 17
                goto L_0x0070
            L_0x006e:
                r0 = 80
            L_0x0070:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.VH.vDE.vDE.Is.vDE(java.lang.String):int");
        }

        public void Is(Context context, String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                super.Is(context, str, str2);
                if (TextUtils.equals(str, "layoutGravity")) {
                    this.SSI = Is(str2);
                }
            }
        }

        /* renamed from: vDE */
        public FrameLayout.LayoutParams Is() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.Is, (int) this.vDE);
            layoutParams.leftMargin = (int) this.rJU;
            layoutParams.rightMargin = (int) this.bTR;
            layoutParams.topMargin = (int) this.Da;
            layoutParams.bottomMargin = (int) this.VH;
            layoutParams.gravity = this.SSI;
            return layoutParams;
        }

        private int Is(String str) {
            String[] split;
            if (TextUtils.isEmpty(str) || (split = str.split("\\|")) == null || split.length <= 0) {
                return -1;
            }
            int i = 0;
            for (String vDE : split) {
                i |= vDE(vDE);
            }
            return i;
        }
    }

    public vDE(Context context) {
        super(context);
    }

    /* renamed from: Eq */
    public Is Is() {
        Is is = new Is(this.vDE);
        this.YOp = is;
        is.Is(this);
        return this.YOp;
    }

    public Is.C0040Is nO() {
        return new Is(this);
    }

    public void vDE() {
        this.YOp.setEventMap(this.CM);
        super.vDE();
    }
}
