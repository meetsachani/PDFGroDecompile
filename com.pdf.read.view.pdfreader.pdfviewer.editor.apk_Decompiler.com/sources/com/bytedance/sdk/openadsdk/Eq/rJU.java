package com.bytedance.sdk.openadsdk.Eq;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import java.util.Iterator;
import java.util.List;

public class rJU extends ScrollView {
    private final nO Is;
    private final eV vDE;

    public rJU(Context context, nO nOVar) {
        super(context);
        this.Is = nOVar;
        eV eVVar = new eV(context);
        this.vDE = eVVar;
        eVVar.setOrientation(1);
        addView(eVVar, new FrameLayout.LayoutParams(-1, -2));
        if (nOVar.Da() == 0) {
            Is();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setVerticalScrollBarEnabled(false);
    }

    private static List<FilterWord> Eq(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i = 0;
        int i2 = -1;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (list.get(i3).hasSecondOptions()) {
                i2 = i3;
            }
        }
        if (i2 != -1 && i2 <= list.size()) {
            i = i2;
        }
        FilterWord filterWord = list.get(i);
        Iterator<FilterWord> it2 = list.iterator();
        while (it2.hasNext()) {
            FilterWord next = it2.next();
            if (!next.hasSecondOptions()) {
                filterWord.addOption(next);
                it2.remove();
            }
        }
        return list;
    }

    private void Is() {
        if (this.Is.Da() == 0) {
            this.Is.Is(Ayh.Eq(getContext()), Ayh.eV(getContext()));
        }
    }

    private void vDE(List<FilterWord> list) {
        this.vDE.removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            FilterWord filterWord = list.get(i);
            if (filterWord != null) {
                this.vDE.addView(new bTR(getContext(), filterWord, this.Is));
            }
            if (i < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int vDE2 = Ayh.vDE(getContext(), this.Is.VH() ? 16.0f : 8.0f);
                layoutParams.topMargin = vDE2;
                layoutParams.bottomMargin = vDE2;
                this.vDE.addView(new PLq(getContext()), layoutParams);
            }
        }
    }

    public void Is(List<FilterWord> list) {
        List<FilterWord> Eq = Eq(list);
        if (Eq != null) {
            vDE(Eq);
        }
    }
}
