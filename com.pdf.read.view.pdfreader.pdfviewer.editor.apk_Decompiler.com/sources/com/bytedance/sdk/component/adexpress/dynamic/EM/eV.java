package com.bytedance.sdk.component.adexpress.dynamic.EM;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class eV {
    public static final Map<String, Integer> Is;
    private rJU EM;
    private String Eq;
    private rJU eV;
    private String rJU;
    private String vDE;

    static {
        HashMap hashMap = new HashMap();
        Is = hashMap;
        hashMap.put("root", 8);
        hashMap.put("footer", 6);
        hashMap.put("empty", 6);
        hashMap.put("title", 0);
        hashMap.put("subtitle", 0);
        hashMap.put("source", 0);
        hashMap.put("score-count", 0);
        hashMap.put("text_star", 0);
        OooOOO0.OooOOoo(hashMap, "text", 0, 17, "tag-group");
        hashMap.put("app-version", 0);
        OooOOO0.OooOOoo(hashMap, "development-name", 0, 23, "privacy-detail");
        hashMap.put("image", 1);
        hashMap.put("image-wide", 1);
        hashMap.put("image-square", 1);
        hashMap.put("image-long", 1);
        hashMap.put("image-splash", 1);
        hashMap.put("image-cover", 1);
        hashMap.put("app-icon", 1);
        OooOOO0.OooOOoo(hashMap, "icon-download", 1, 4, "logoad");
        OooOOO0.OooOO0O(5, hashMap, "logounion", 9, "logo-union");
        hashMap.put("dislike", 3);
        hashMap.put("close", 3);
        hashMap.put("close-fill", 3);
        OooOOO0.OooOO0O(22, hashMap, "webview-close", 12, "feedback-dislike");
        hashMap.put("button", 2);
        hashMap.put("downloadWithIcon", 2);
        hashMap.put("downloadButton", 2);
        hashMap.put("fillButton", 2);
        hashMap.put("laceButton", 2);
        hashMap.put("cardButton", 2);
        hashMap.put("colourMixtureButton", 2);
        hashMap.put("arrowButton", 1);
        hashMap.put("download-progress-button", 2);
        hashMap.put("vessel", 6);
        hashMap.put("image-group", 6);
        OooOOO0.OooOOoo(hashMap, "custom-component-vessel", 6, 24, "carousel");
        OooOOO0.OooOO0O(26, hashMap, "carousel-vessel", 25, "leisure-interact");
        hashMap.put("video-hd", 7);
        hashMap.put("video", 7);
        hashMap.put("video-vd", 7);
        OooOOO0.OooOOoo(hashMap, "video-sq", 7, 10, "muted");
        OooOOO0.OooOO0O(11, hashMap, "star", 19, "skip-countdowns");
        hashMap.put("skip-with-countdowns-skip-btn", 21);
        hashMap.put("skip-with-countdowns-video-countdown", 13);
        OooOOO0.OooOO0O(20, hashMap, "skip-with-countdowns-skip-countdown", 14, "skip-with-time");
        OooOOO0.OooOOoo(hashMap, "skip-with-time-countdown", 13, 15, "skip-with-time-skip-btn");
        hashMap.put("skip", 27);
        hashMap.put("timedown", 13);
        hashMap.put("icon", 16);
        hashMap.put("scoreCountWithIcon", 6);
        hashMap.put("split-line", 18);
        hashMap.put("creative-playable-bait", 0);
        OooOOO0.OooOOoo(hashMap, "score-count-type-2", 0, 28, "lottie");
    }

    public String EM() {
        return this.rJU;
    }

    public String Eq() {
        return this.Eq;
    }

    public int Is() {
        if (TextUtils.isEmpty(this.vDE)) {
            return 0;
        }
        if (this.vDE.equals("logo")) {
            String str = this.vDE + this.Eq;
            this.vDE = str;
            if (str.contains("logoad")) {
                return 4;
            }
            if (this.vDE.contains("logounion")) {
                return 5;
            }
        }
        Map<String, Integer> map = Is;
        if (map.get(this.vDE) != null) {
            return map.get(this.vDE).intValue();
        }
        return -1;
    }

    public rJU bTR() {
        return this.eV;
    }

    public rJU eV() {
        return this.EM;
    }

    public int rJU() {
        return this.EM.sY();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DynamicLayoutBrick{type='");
        sb.append(this.vDE);
        sb.append("', data='");
        sb.append(this.Eq);
        sb.append("', value=");
        sb.append(this.EM);
        sb.append(", themeValue=");
        sb.append(this.eV);
        sb.append(", dataExtraInfo='");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.rJU, "'}");
    }

    public String vDE() {
        return this.vDE;
    }

    public void Eq(String str) {
        this.rJU = str;
    }

    public void vDE(String str) {
        this.Eq = str;
    }

    public void vDE(rJU rju) {
        this.eV = rju;
    }

    public void Is(String str) {
        this.vDE = str;
    }

    public void Is(rJU rju) {
        this.EM = rju;
    }
}
