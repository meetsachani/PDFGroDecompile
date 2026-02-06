package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.eV;
import com.bytedance.adsdk.Is.vDE.EM.rJU;
import com.bytedance.adsdk.Is.vDE.vDE.Is;
import com.ironsource.d9;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONObject;

public class bTR implements Is {
    private final Object Is;

    public bTR(String str) {
        if (str.equalsIgnoreCase("true")) {
            this.Is = Boolean.TRUE;
        } else if (str.equalsIgnoreCase(PdfBoolean.FALSE)) {
            this.Is = Boolean.FALSE;
        } else if (str.equalsIgnoreCase("null")) {
            this.Is = null;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public Object Is(Map<String, JSONObject> map) {
        return this.Is;
    }

    public String toString() {
        return C0810OooO0o.OooOO0(new StringBuilder("KeywordNode [keywordValue="), this.Is, d9.i.e);
    }

    public String vDE() {
        Object obj = this.Is;
        return obj != null ? obj.toString() : "NULL";
    }

    public eV Is() {
        return rJU.CONSTANT;
    }
}
