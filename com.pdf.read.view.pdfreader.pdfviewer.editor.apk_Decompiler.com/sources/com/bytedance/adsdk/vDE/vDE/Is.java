package com.bytedance.adsdk.vDE.vDE;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.vDE.Eq;
import com.bytedance.adsdk.vDE.Eq.bTR;
import java.util.HashMap;
import java.util.Map;

public class Is {
    private final AssetManager EM;
    private final Map<String, Typeface> Eq = new HashMap();
    private final bTR<String> Is = new bTR<>();
    private Eq eV;
    private String rJU = ".ttf";
    private final Map<bTR<String>, Typeface> vDE = new HashMap();

    public Is(Drawable.Callback callback, Eq eq) {
        this.eV = eq;
        if (!(callback instanceof View)) {
            this.EM = null;
        } else {
            this.EM = ((View) callback).getContext().getAssets();
        }
    }

    private Typeface vDE(com.bytedance.adsdk.vDE.Eq.Eq eq) {
        Typeface typeface;
        String Is2 = eq.Is();
        Typeface typeface2 = this.Eq.get(Is2);
        if (typeface2 != null) {
            return typeface2;
        }
        String Eq2 = eq.Eq();
        String vDE2 = eq.vDE();
        Eq eq2 = this.eV;
        if (eq2 != null) {
            typeface = eq2.Is(Is2, Eq2, vDE2);
            if (typeface == null) {
                typeface = this.eV.Is(Is2);
            }
        } else {
            typeface = null;
        }
        Eq eq3 = this.eV;
        if (eq3 != null && typeface == null) {
            String vDE3 = eq3.vDE(Is2, Eq2, vDE2);
            if (vDE3 == null) {
                vDE3 = this.eV.vDE(Is2);
            }
            if (vDE3 != null) {
                try {
                    typeface = Typeface.createFromAsset(this.EM, vDE3);
                } catch (Throwable unused) {
                    typeface = Typeface.DEFAULT;
                }
            }
        }
        if (eq.EM() != null) {
            return eq.EM();
        }
        if (typeface == null) {
            try {
                typeface = Typeface.createFromAsset(this.EM, "fonts/" + Is2 + this.rJU);
            } catch (Throwable unused2) {
                typeface = Typeface.DEFAULT;
            }
        }
        this.Eq.put(Is2, typeface);
        return typeface;
    }

    public void Is(Eq eq) {
        this.eV = eq;
    }

    public void Is(String str) {
        this.rJU = str;
    }

    public Typeface Is(com.bytedance.adsdk.vDE.Eq.Eq eq) {
        this.Is.Is(eq.Is(), eq.Eq());
        Typeface typeface = this.vDE.get(this.Is);
        if (typeface != null) {
            return typeface;
        }
        Typeface Is2 = Is(vDE(eq), eq.Eq());
        this.vDE.put(this.Is, Is2);
        return Is2;
    }

    private Typeface Is(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i = (!contains || !contains2) ? contains ? 2 : contains2 ? 1 : 0 : 3;
        if (typeface.getStyle() == i) {
            return typeface;
        }
        return Typeface.create(typeface, i);
    }
}
