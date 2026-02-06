package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.nO;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import org.json.JSONObject;

public class Da extends Is {
    public Da(@NonNull Context context, @NonNull feP fep, @NonNull String str, int i) {
        super(context, fep, str, i);
    }

    public nO Is(float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, long j, long j2, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        float f7;
        float f8;
        float f9;
        float f10;
        int i3;
        int i4;
        long j3;
        int i5;
        long j4;
        int i6;
        char c;
        int i7;
        int[] Is = Ayh.Is(view);
        int i8 = 0;
        if (Is == null || Is.length != 2) {
            f10 = f;
            f9 = f2;
            f8 = f3;
            f7 = f4;
            i4 = 0;
            i3 = 0;
        } else {
            i4 = Is[0];
            i3 = Is[1];
            if (this.ySz == 0) {
                f7 = ((float) (Ayh.vDE(this.EM, f4) + i3)) - 0.5f;
                f8 = ((float) (Ayh.vDE(this.EM, f3) + i4)) - 0.5f;
                f10 = ((float) (Ayh.vDE(this.EM, f) + i4)) - 0.5f;
                f9 = ((float) (Ayh.vDE(this.EM, f2) + i3)) - 0.5f;
            } else {
                f10 = f;
                f9 = f2;
                f8 = f3;
                f7 = f4;
            }
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        Bm bm = this.eV;
        if (bm != null) {
            j3 = bm.eV;
            j4 = bm.rJU;
            if (this.ySz == 0) {
                iArr[0] = Ayh.vDE(this.EM, (float) bm.bTR) + i4;
                iArr[1] = Ayh.vDE(this.EM, (float) this.eV.Da) + i3;
                i7 = Ayh.vDE(this.EM, (float) this.eV.VH);
                i6 = Ayh.vDE(this.EM, (float) this.eV.nO);
                c = 0;
                i5 = 1;
            } else {
                c = 0;
                iArr[0] = bm.bTR;
                i5 = 1;
                iArr[1] = bm.Da;
                i7 = bm.VH;
                i6 = bm.nO;
            }
            iArr2[c] = i7;
            iArr2[i5] = i6;
            if (i7 == 0 && i6 == 0 && view2 != null) {
                iArr = Ayh.Is(view2);
                iArr2 = Ayh.Eq(view2);
            }
            i8 = 0;
        } else {
            i5 = 1;
            j3 = j;
            j4 = j2;
        }
        this.ySz = i8;
        return new nO.Is().rJU(f10).eV(f9).EM(f8).Eq(f7).vDE(j3).Is(j4).vDE(Is).Is(iArr).Eq(Ayh.Eq(view)).EM(iArr2).EM(this.hi).eV(this.zN).rJU(this.aW).vDE(VH.vDE().Is() ? i5 : 2).Is(sparseArray).Is(str).Is(f5).Eq(i).vDE(f6).Is(i2).Is(jSONObject).vDE(jSONObject2).Is();
    }

    public void Is(Bm bm) {
        this.eV = bm;
    }
}
