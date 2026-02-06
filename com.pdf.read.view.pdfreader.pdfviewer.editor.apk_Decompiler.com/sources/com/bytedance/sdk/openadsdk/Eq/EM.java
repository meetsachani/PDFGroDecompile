package com.bytedance.sdk.openadsdk.Eq;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import java.util.List;

public class EM extends TTDislikeDialogAbstract {
    /* access modifiers changed from: private */
    public Is EM;
    private String eV;

    public interface Is {
        void Is();

        void Is(int i, FilterWord filterWord);

        void vDE();
    }

    public EM(Context context, String str, List<FilterWord> list) {
        super(context, iEF.rJU(context, "tt_dislikeDialog"));
        this.Is = str;
        this.vDE = list;
    }

    private void vDE() {
        setOnShowListener(new DialogInterface.OnShowListener() {
            public void onShow(DialogInterface dialogInterface) {
                if (EM.this.EM != null) {
                    Is unused = EM.this.EM;
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() {
            public void onDismiss(DialogInterface dialogInterface) {
                if (EM.this.EM != null) {
                    EM.this.EM.vDE();
                }
            }
        });
    }

    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(Ayh.Eq(getContext()) - 120, -2);
    }

    public View getLayoutView() {
        return new VH(getContext(), this.Eq, this.vDE);
    }

    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setCanceledOnTouchOutside(true);
            setCancelable(true);
            Is();
            vDE();
            setMaterialMeta(this.Is, this.vDE);
        } catch (Throwable unused) {
            dismiss();
        }
    }

    public void show() {
        try {
            super.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    public void Is(Is is) {
        this.EM = is;
    }

    public void Is(String str) {
        this.eV = str;
    }

    public void Is(int i) {
        FilterWord vDE;
        if (nO.Eq == i) {
            dismiss();
        } else if (nO.eV == i) {
            Is is = this.EM;
            if (is != null) {
                is.Is();
            }
        } else if (nO.vDE == i && (vDE = this.Eq.vDE()) != null && !nO.Is.equals(vDE)) {
            Is is2 = this.EM;
            if (is2 != null) {
                try {
                    is2.Is(0, vDE);
                } catch (Throwable unused) {
                }
            }
            dismiss();
        }
    }

    private void Is() {
        Window window = getWindow();
        if (window != null && window.getAttributes() != null) {
            window.getAttributes().windowAnimations = 0;
        }
    }
}
