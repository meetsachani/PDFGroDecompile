package oOOO0O0O.o0oooo;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.d9;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo.OooO0oO  reason: case insensitive filesystem */
public final /* synthetic */ class C7090OooO0oO implements Function6 {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ Function1 o0000OO0;

    public /* synthetic */ C7090OooO0oO(Function1 function1, Context context) {
        this.o0000OO0 = function1;
        this.o0000OO = context;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        String str;
        String str2 = (String) obj;
        String str3 = (String) obj2;
        Context context = (Context) obj3;
        String str4 = (String) obj4;
        String str5 = (String) obj5;
        String str6 = (String) obj6;
        C8255OooO0o0.OooOOO0(str2, d9.h.j0);
        C8255OooO0o0.OooOOO0(str3, "paramName");
        C8255OooO0o0.OooOOO0(context, "context");
        Function1 function1 = this.o0000OO0;
        String str7 = function1 != null ? (String) function1.invoke(context) : null;
        String concat = str6 == null ? "" : "_".concat(str6);
        if (str7 == null || str7.length() == 0) {
            str = str2 + '_' + str3 + concat;
        } else {
            str = str7 + '_' + str2 + '_' + str3 + concat;
        }
        Bundle bundle = new Bundle();
        if (!(str4 == null || str4.length() == 0)) {
            bundle.putString(this.o0000OO.getResources().getString(R.string.AD_ID_EVENT), str4);
        }
        HISPj7KHQ7.HISPj7KHQ7.DxDJysLV5r().BsUTWEAMAI(bundle, str);
        return Unit.INSTANCE;
    }
}
