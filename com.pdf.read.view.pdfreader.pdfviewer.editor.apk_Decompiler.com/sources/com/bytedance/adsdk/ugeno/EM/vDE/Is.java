package com.bytedance.adsdk.ugeno.EM.vDE;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.EM.EM;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.EM.vDE;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public abstract class Is {
    public static final HashSet<String> Is = new HashSet<>(Arrays.asList(new String[]{"convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"}));
    protected String Da;
    protected String EM;
    protected Eq Eq;
    protected String bTR;
    protected String eV;
    protected Map<String, String> rJU;
    protected rJU.Is vDE;

    /* renamed from: com.bytedance.adsdk.ugeno.EM.vDE.Is$Is  reason: collision with other inner class name */
    public static class C0033Is {
        public static Is Is(Eq eq, String str, rJU.Is is) {
            if (is == null) {
                return null;
            }
            vDE Is = EM.Is(is.vDE());
            if (Is == null) {
                return new Eq(eq, str, is);
            }
            Is Is2 = Is.Is(eq, str, is);
            return Is2 == null ? new Eq(eq, str, is) : Is2;
        }
    }

    public Is(Eq eq, String str, rJU.Is is) {
        this.Eq = eq;
        this.vDE = is;
        this.bTR = str;
        eV();
    }

    private void eV() {
        rJU.Is is = this.vDE;
        if (is != null) {
            this.EM = is.Is();
            this.eV = this.vDE.vDE();
            Map<String, String> Eq2 = this.vDE.Eq();
            this.rJU = Eq2;
            if (Eq2 != null && !Eq2.isEmpty() && this.rJU.containsKey("emitCustomEvent")) {
                this.Da = this.rJU.get("emitCustomEvent");
            }
        }
    }

    public boolean EM() {
        return !TextUtils.isEmpty(this.Da);
    }

    public void Eq() {
        if (EM()) {
            rJU.Is is = new rJU.Is();
            is.Is("custom");
            is.vDE("emit");
            HashMap hashMap = new HashMap();
            hashMap.put("name", this.Da);
            is.Is((Map<String, String>) hashMap);
            new vDE(this.Eq, this.eV, is).Is();
        }
    }

    public abstract void Is();

    public void vDE() {
        Eq();
    }
}
