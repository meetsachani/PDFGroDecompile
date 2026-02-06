package com.bytedance.adsdk.ugeno.VH.bTR;

import android.content.Context;

public abstract class Is extends com.bytedance.adsdk.ugeno.vDE.Is<com.bytedance.adsdk.ugeno.VH.vDE.Is> {
    public Is(Context context) {
        super(context);
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -411339735:
                if (str.equals("onVideoProgress")) {
                    c = 0;
                    break;
                }
                break;
            case 1139576207:
                if (str.equals("onVideoFinish")) {
                    c = 1;
                    break;
                }
                break;
            case 1302043440:
                if (str.equals("onVideoPlay")) {
                    c = 2;
                    break;
                }
                break;
            case 1479592233:
                if (str.equals("onVideoResume")) {
                    c = 3;
                    break;
                }
                break;
            case 1708332410:
                if (str.equals("onVideoPause")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                vDE(str, str2);
                return;
            default:
                return;
        }
    }

    public void vDE() {
        super.vDE();
    }
}
