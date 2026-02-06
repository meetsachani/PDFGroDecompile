package com.bytedance.sdk.openadsdk.Eq;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.Eq.EM;
import com.bytedance.sdk.openadsdk.Eq.eAq;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.util.List;

public class Eq implements SSI {
    private boolean EM;
    /* access modifiers changed from: private */
    public EM Eq;
    public eAq Is;
    /* access modifiers changed from: private */
    public SSI.Is eV;
    private final Context vDE;

    public Eq(Context context, String str, List<FilterWord> list, String str2, feP fep) {
        this.vDE = context;
        Is(str, list, str2, fep);
    }

    /* access modifiers changed from: private */
    public void EM() {
        Context context = this.vDE;
        if ((context instanceof Activity) && (!((Activity) context).isFinishing()) && !this.Is.isShowing()) {
            this.Is.show();
        }
    }

    private void Is(String str, List<FilterWord> list, String str2, feP fep) {
        this.Eq = new EM(this.vDE, str, list);
        eAq eaq = new eAq(this.vDE, this.Eq.getDislikeManager());
        this.Is = eaq;
        eaq.Is(str2, fep);
        this.Is.Is((eAq.Is) new eAq.Is() {
            public void Eq() {
                Eq.this.Is();
            }

            public void Is() {
            }

            public void vDE() {
                Eq.this.Is();
            }

            public void Is(int i, FilterWord filterWord, String str) {
                Eq.this.Eq.onSuggestionSubmit(str);
                Eq.this.Is();
            }
        });
        this.Eq.Is((EM.Is) new EM.Is() {
            public void Is() {
                Eq.this.Is(true);
                if (Eq.this.Eq != null && Eq.this.Eq.isShowing()) {
                    Eq.this.Eq.hide();
                }
                Eq.this.EM();
            }

            public void vDE() {
                try {
                    if (Eq.this.eV != null) {
                        Eq.this.eV.Is();
                    }
                } catch (Throwable th) {
                    ySz.Is("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            public void Is(int i, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && Eq.this.eV != null) {
                        Eq.this.eV.Is(i, filterWord.getName());
                    }
                    filterWord.getName();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public boolean Eq() {
        return this.EM;
    }

    public void vDE() {
        EM em = this.Eq;
        if (em != null) {
            em.destroy();
        }
    }

    public void Is() {
        Context context = this.vDE;
        if ((context instanceof Activity) && !((Activity) context).isFinishing() && !this.Eq.isShowing()) {
            this.Eq.show();
        }
    }

    public void Is(SSI.Is is) {
        this.eV = is;
    }

    public void Is(String str) {
        EM em = this.Eq;
        if (em != null) {
            em.Is(str);
        }
    }

    public void Is(boolean z) {
        this.EM = z;
    }
}
