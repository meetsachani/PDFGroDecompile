package com.bytedance.adsdk.vDE.eV;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.view.animation.Interpolator;
import com.artifex.sonui.editor.R;
import com.bytedance.adsdk.vDE.Eq.Is.EM;
import com.bytedance.adsdk.vDE.Eq.Is.VH;
import com.bytedance.adsdk.vDE.Eq.Is.eAq;
import com.bytedance.adsdk.vDE.Eq.Is.eV;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.Is.vZ;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.bTR.Is;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;

public class Eq {
    private static boolean Eq(vDE vde) {
        if (vde != null) {
            return vde.vDE() && ((Float) ((Is) vde.Eq().get(0)).Is).floatValue() == 0.0f;
        }
        return true;
    }

    public static eAq Is(JsonReader jsonReader, bTR btr) throws IOException {
        JsonReader jsonReader2 = jsonReader;
        bTR btr2 = btr;
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        vDE vde = null;
        eV eVVar = null;
        vZ<PointF, PointF> vZVar = null;
        com.bytedance.adsdk.vDE.Eq.Is.bTR btr3 = null;
        vDE vde2 = null;
        vDE vde3 = null;
        EM em = null;
        vDE vde4 = null;
        vDE vde5 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case R.styleable.AppCompatTheme_textAppearanceListItem:
                    if (nextName.equals("a")) {
                        c = 0;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c = 1;
                        break;
                    }
                    break;
                case 112:
                    if (nextName.equals(TtmlNode.TAG_P)) {
                        c = 2;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
                        c = 3;
                        break;
                    }
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3242:
                    if (nextName.equals("eo")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3656:
                    if (nextName.equals("rz")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3662:
                    if (nextName.equals("sa")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3672:
                    if (nextName.equals("sk")) {
                        c = 8;
                        break;
                    }
                    break;
                case 3676:
                    if (nextName.equals("so")) {
                        c = 9;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        if (!nextName2.equals(CampaignEx.JSON_KEY_AD_K)) {
                            jsonReader.skipValue();
                        } else {
                            eVVar = Is.Is(jsonReader, btr);
                        }
                    }
                    jsonReader.endObject();
                    continue;
                case 1:
                    em = EM.vDE(jsonReader, btr);
                    continue;
                case 2:
                    vZVar = Is.vDE(jsonReader, btr);
                    continue;
                case 3:
                    break;
                case 4:
                    btr3 = EM.EM(jsonReader, btr);
                    continue;
                case 5:
                    vde5 = EM.Is(jsonReader2, btr2, false);
                    continue;
                case 6:
                    btr2.Is("Lottie doesn't support 3D layers.");
                    break;
                case 7:
                    vde3 = EM.Is(jsonReader2, btr2, false);
                    continue;
                case 8:
                    vde2 = EM.Is(jsonReader2, btr2, false);
                    continue;
                case 9:
                    vde4 = EM.Is(jsonReader2, btr2, false);
                    continue;
                default:
                    jsonReader.skipValue();
                    continue;
            }
            vDE Is = EM.Is(jsonReader2, btr2, false);
            if (Is.Eq().isEmpty()) {
                Is is = r1;
                Is is2 = new Is(btr, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(btr.bTR()));
                Is.Eq().add(is);
            } else if (((Is) Is.Eq().get(0)).Is == null) {
                Is.Eq().set(0, new Is(btr, Float.valueOf(0.0f), Float.valueOf(0.0f), (Interpolator) null, 0.0f, Float.valueOf(btr.bTR())));
            }
            vde = Is;
        }
        if (z) {
            jsonReader.endObject();
        }
        eV eVVar2 = Is(eVVar) ? null : eVVar;
        if (Is(vZVar)) {
            vZVar = null;
        }
        return new eAq(eVVar2, vZVar, Is(btr3) ? null : btr3, Is(vde) ? null : vde, em, vde4, vde5, vDE(vde2) ? null : vde2, Eq(vde3) ? null : vde3);
    }

    private static boolean vDE(vDE vde) {
        if (vde != null) {
            return vde.vDE() && ((Float) ((Is) vde.Eq().get(0)).Is).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean Is(eV eVVar) {
        if (eVVar != null) {
            return eVVar.vDE() && ((PointF) eVVar.Eq().get(0).Is).equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean Is(vZ<PointF, PointF> vZVar) {
        if (vZVar == null) {
            return true;
        }
        if ((vZVar instanceof VH) || !vZVar.vDE() || !((PointF) vZVar.Eq().get(0).Is).equals(0.0f, 0.0f)) {
            return false;
        }
        return true;
    }

    private static boolean Is(vDE vde) {
        if (vde != null) {
            return vde.vDE() && ((Float) ((Is) vde.Eq().get(0)).Is).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean Is(com.bytedance.adsdk.vDE.Eq.Is.bTR btr) {
        if (btr != null) {
            return btr.vDE() && ((com.bytedance.adsdk.vDE.bTR.Eq) ((Is) btr.Eq().get(0)).Is).vDE(1.0f, 1.0f);
        }
        return true;
    }
}
