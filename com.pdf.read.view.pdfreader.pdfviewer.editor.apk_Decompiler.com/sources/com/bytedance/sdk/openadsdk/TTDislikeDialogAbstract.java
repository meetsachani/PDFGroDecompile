package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.Eq.nO;
import java.util.List;

public abstract class TTDislikeDialogAbstract extends Dialog implements nO.vDE {
    private View EM;
    protected final nO Eq;
    protected String Is;
    protected List<FilterWord> vDE;

    public TTDislikeDialogAbstract(@NonNull Context context) {
        super(context);
        nO nOVar = new nO();
        this.Eq = nOVar;
        nOVar.Is((nO.vDE) this);
    }

    public void destroy() {
        nO nOVar = this.Eq;
        if (nOVar != null) {
            nOVar.Is();
        }
    }

    public nO getDislikeManager() {
        return this.Eq;
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.EM = getLayoutView();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        View view = this.EM;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        setContentView(view, layoutParams);
    }

    public void onSuggestionSubmit(String str) {
        nO nOVar = this.Eq;
        if (nOVar != null) {
            nOVar.Eq(str);
        }
    }

    public void setMaterialMeta(String str, List<FilterWord> list) {
        this.Is = str;
        this.vDE = list;
        this.Eq.Is(str);
        this.Eq.Is(this.vDE);
    }

    public TTDislikeDialogAbstract(@NonNull Context context, int i) {
        super(context, i);
        nO nOVar = new nO();
        this.Eq = nOVar;
        nOVar.Is((nO.vDE) this);
    }
}
