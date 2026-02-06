package oOOO0O0O.oO000O0O;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.media3.common.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService;
import com.vungle.ads.internal.session.HISPj7KHQ7;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o00O000.C1907OooooOO;
import oOOO0O0O.oO00oOo0.OyIbF7L6XB;
import oOOO0O0O.oO0OO00O.C7751OooO0Oo;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00o0o.C9886R7N8DF4OVS;
import oOOO0O0O.oOo00o0o.C9888cWbN6pumKk;
import oOOO0O0O.oOo00ooo.C9920Wja3o2vx62;
import oOOO0O0O.oo0oOO0.C3542OooOOoo;

public final /* synthetic */ class OooOO0O implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ OooOO0O(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                Object systemService = ((C7203OooOO0o) this.o0000OO).getContext().getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput((AppCompatEditText) this.o0000OOO, 1);
                    return;
                }
                return;
            case 1:
                OyIbF7L6XB.m4411shouldOverrideUrlLoading$lambda6$lambda5$lambda4$lambda3((OyIbF7L6XB) this.o0000OO, (WebView) this.o0000OOO);
                return;
            case 2:
                C7751OooO0Oo.m4416getImageSize$lambda1((String) this.o0000OO, (Function2) this.o0000OOO);
                return;
            case 3:
                C7751OooO0Oo.m4415displayImage$lambda0((String) this.o0000OO, (Function1) this.o0000OOO);
                return;
            case 4:
                HISPj7KHQ7.m4379writeUnclosedAdToFile$lambda5((HISPj7KHQ7) this.o0000OO, (String) this.o0000OOO);
                return;
            case 5:
                String absolutePath = ((File) this.o0000OOO).getAbsolutePath();
                C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
                AppMonitorService.DxDJysLV5r((AppMonitorService) this.o0000OO, absolutePath);
                return;
            case 6:
                C8033Wja3o2vx62.m4426apply$lambda0((C8033Wja3o2vx62) this.o0000OO, (HashMap) ((Serializable) this.o0000OOO));
                return;
            case 7:
                View view = (View) this.o0000OO;
                C8255OooO0o0.OooOO0O(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).removeView((View) this.o0000OOO);
                return;
            case 8:
                ((View) this.o0000OO).startAnimation((TranslateAnimation) this.o0000OOO);
                return;
            case 9:
                View view2 = (View) this.o0000OO;
                com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(view2);
                view2.startAnimation((AlphaAnimation) this.o0000OOO);
                return;
            case 10:
                C9886R7N8DF4OVS.m4450onFailure$lambda1((C9888cWbN6pumKk) this.o0000OO, (Throwable) this.o0000OOO);
                return;
            case 11:
                C9920Wja3o2vx62.m4454getUserAgentLazy$lambda0((C9920Wja3o2vx62) this.o0000OO, (C1505Wja3o2vx62) this.o0000OOO);
                return;
            case 12:
                oOOO0O0O.oo00o.OyIbF7L6XB.HISPj7KHQ7((oOOO0O0O.oo00o.OyIbF7L6XB) this.o0000OO, (Wja3o2vx62) this.o0000OOO);
                return;
            case 13:
                C3542OooOOoo.R7N8DF4OVS((C3542OooOOoo) this.o0000OO, (C1907OooooOO) this.o0000OOO);
                return;
            case 14:
                C3542OooOOoo.Wja3o2vx62((C3542OooOOoo) this.o0000OO, (Exception) this.o0000OOO);
                return;
            default:
                C3542OooOOoo.OyIbF7L6XB((C3542OooOOoo) this.o0000OO, (String) this.o0000OOO);
                return;
        }
    }
}
