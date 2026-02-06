package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.o0000Oo0.o0O0O00;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8417o0ooOoO;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oO0oOoo0.C8499OooooO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class OooOO0O {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Map<Context, C8501OooooOo> animationScale = new LinkedHashMap();

    public static final C8501OooooOo HISPj7KHQ7(Context context) {
        C8501OooooOo oooooOo;
        Map<Context, C8501OooooOo> map = animationScale;
        synchronized (map) {
            try {
                C8501OooooOo oooooOo2 = map.get(context);
                if (oooooOo2 == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    HISPj7KHQ7 HISPj7KHQ72 = C4651Wja3o2vx62.HISPj7KHQ7(-1, 6, (BufferOverflow) null);
                    C8493OoooOOo ooooOOo = new C8493OoooOOo(new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(contentResolver, uriFor, new o0O0O00(HISPj7KHQ72, Handler.createAsync(Looper.getMainLooper())), HISPj7KHQ72, context, (C9872eyd3OXAZgV<? super WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1>) null));
                    C8417o0ooOoO HISPj7KHQ73 = OooO0O0.HISPj7KHQ7();
                    int i = C8374OooOooO.HISPj7KHQ7;
                    oooooOo2 = BsUTWEAMAI.OooO0oo(ooooOOo, new C8577R7N8DF4OVS(oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(C8562OooO0oo.HISPj7KHQ7, HISPj7KHQ73)), C8499OooooO0.HISPj7KHQ7(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, oooooOo2);
                }
                oooooOo = oooooOo2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooooOo;
    }

    public static final C3002OooO0Oo Wja3o2vx62(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof C3002OooO0Oo) {
            return (C3002OooO0Oo) tag;
        }
        return null;
    }
}
