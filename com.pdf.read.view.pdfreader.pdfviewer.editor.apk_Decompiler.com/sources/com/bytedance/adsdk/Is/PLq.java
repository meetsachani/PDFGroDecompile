package com.bytedance.adsdk.Is;

import android.text.TextUtils;
import com.bytedance.adsdk.Is.vDE.Is.Is;
import org.json.JSONObject;

public class PLq {
    public static Object Is(Is is) {
        Da Is;
        if (is == null || (Is = Is(is.Is())) == null) {
            return null;
        }
        return Is.Is((JSONObject) null, is.vDE());
    }

    public static Da Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -652088201:
                if (str.equals("modArray")) {
                    c = 0;
                    break;
                }
                break;
            case 3143097:
                if (str.equals("find")) {
                    c = 1;
                    break;
                }
                break;
            case 94642797:
                if (str.equals("chunk")) {
                    c = 2;
                    break;
                }
                break;
            case 96955127:
                if (str.equals("exist")) {
                    c = 3;
                    break;
                }
                break;
            case 515198113:
                if (str.equals("decodeUrl")) {
                    c = 4;
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    c = 5;
                    break;
                }
                break;
            case 1508134777:
                if (str.equals("encodeUrl")) {
                    c = 6;
                    break;
                }
                break;
            case 2056988195:
                if (str.equals("isDigit")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new VH();
            case 1:
                return new rJU();
            case 2:
                return new Is();
            case 3:
                return new eV();
            case 4:
                return new vDE();
            case 5:
                return new nO();
            case 6:
                return new EM();
            case 7:
                return new bTR();
            default:
                return null;
        }
    }
}
