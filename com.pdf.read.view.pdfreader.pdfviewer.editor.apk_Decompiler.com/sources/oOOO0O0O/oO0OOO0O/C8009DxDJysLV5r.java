package oOOO0O0O.oO0Ooo0o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection.RedirectionUtilsKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0Ooo0o.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C8009DxDJysLV5r implements Function1 {
    public final /* synthetic */ CustomViewReceiver o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Context o0000OOO;

    public /* synthetic */ C8009DxDJysLV5r(CustomViewReceiver customViewReceiver, Context context, int i) {
        this.o0000OO0 = i;
        this.o0000OO = customViewReceiver;
        this.o0000OOO = context;
    }

    public final Object invoke(Object obj) {
        Class<HomeActivity> cls = HomeActivity.class;
        CustomViewReceiver customViewReceiver = this.o0000OO;
        int i = this.o0000OO0;
        ((Integer) obj).getClass();
        int i2 = CustomViewReceiver.HISPj7KHQ7;
        switch (i) {
            case 0:
                customViewReceiver.getClass();
                Context context = this.o0000OOO;
                Intent intent = new Intent(context, cls);
                int i3 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent, context, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_split_pdf, context), 16);
                Unit unit = Unit.INSTANCE;
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                    intent.addFlags(32768);
                }
                context.startActivity(intent);
                return Unit.INSTANCE;
            case 1:
                customViewReceiver.getClass();
                Context context2 = this.o0000OOO;
                Intent intent2 = new Intent(context2, cls);
                int i4 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent2, context2, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context2), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_merge_pdf, context2), 16);
                Unit unit2 = Unit.INSTANCE;
                if (!(context2 instanceof Activity)) {
                    intent2.addFlags(268435456);
                    intent2.addFlags(32768);
                }
                context2.startActivity(intent2);
                return Unit.INSTANCE;
            case 2:
                customViewReceiver.getClass();
                Context context3 = this.o0000OOO;
                Intent intent3 = new Intent(context3, cls);
                int i5 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent3, context3, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context3), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_recent, context3), 16);
                Unit unit3 = Unit.INSTANCE;
                if (!(context3 instanceof Activity)) {
                    intent3.addFlags(268435456);
                    intent3.addFlags(32768);
                }
                context3.startActivity(intent3);
                return Unit.INSTANCE;
            case 3:
                customViewReceiver.getClass();
                Context context4 = this.o0000OOO;
                Intent intent4 = new Intent(context4, cls);
                int i6 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent4, context4, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context4), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_compress_pdf, context4), 16);
                Unit unit4 = Unit.INSTANCE;
                if (!(context4 instanceof Activity)) {
                    intent4.addFlags(268435456);
                    intent4.addFlags(32768);
                }
                context4.startActivity(intent4);
                return Unit.INSTANCE;
            case 4:
                customViewReceiver.getClass();
                Context context5 = this.o0000OOO;
                Intent intent5 = new Intent(context5, cls);
                int i7 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent5, context5, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context5), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_lock_pdf, context5), 16);
                Unit unit5 = Unit.INSTANCE;
                if (!(context5 instanceof Activity)) {
                    intent5.addFlags(268435456);
                    intent5.addFlags(32768);
                }
                context5.startActivity(intent5);
                return Unit.INSTANCE;
            case 5:
                customViewReceiver.getClass();
                Context context6 = this.o0000OOO;
                Intent intent6 = new Intent(context6, cls);
                int i8 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent6, context6, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context6), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_unlock_pdf, context6), 16);
                Unit unit6 = Unit.INSTANCE;
                if (!(context6 instanceof Activity)) {
                    intent6.addFlags(268435456);
                    intent6.addFlags(32768);
                }
                context6.startActivity(intent6);
                return Unit.INSTANCE;
            case 6:
                customViewReceiver.getClass();
                Context context7 = this.o0000OOO;
                Intent intent7 = new Intent(context7, cls);
                int i9 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent7, context7, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context7), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_home, context7), 16);
                Unit unit7 = Unit.INSTANCE;
                if (!(context7 instanceof Activity)) {
                    intent7.addFlags(268435456);
                    intent7.addFlags(32768);
                }
                context7.startActivity(intent7);
                return Unit.INSTANCE;
            case 7:
                customViewReceiver.getClass();
                Context context8 = this.o0000OOO;
                Intent intent8 = new Intent(context8, cls);
                int i10 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent8, context8, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context8), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_setting, context8), 16);
                Unit unit8 = Unit.INSTANCE;
                if (!(context8 instanceof Activity)) {
                    intent8.addFlags(268435456);
                    intent8.addFlags(32768);
                }
                context8.startActivity(intent8);
                return Unit.INSTANCE;
            case 8:
                customViewReceiver.getClass();
                Context context9 = this.o0000OOO;
                Intent intent9 = new Intent(context9, cls);
                int i11 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent9, context9, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context9), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_image_to_pdf, context9), 16);
                Unit unit9 = Unit.INSTANCE;
                if (!(context9 instanceof Activity)) {
                    intent9.addFlags(268435456);
                    intent9.addFlags(32768);
                }
                context9.startActivity(intent9);
                return Unit.INSTANCE;
            default:
                customViewReceiver.getClass();
                Context context10 = this.o0000OOO;
                Intent intent10 = new Intent(context10, cls);
                int i12 = CustomViewReceiver.HISPj7KHQ7;
                RedirectionUtilsKt.HISPj7KHQ7(intent10, context10, C3607eyd3OXAZgV.OooOo0o(R.string.key_open_from_caller, context10), "true", C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_pdf_to_image, context10), 16);
                Unit unit10 = Unit.INSTANCE;
                if (!(context10 instanceof Activity)) {
                    intent10.addFlags(268435456);
                    intent10.addFlags(32768);
                }
                context10.startActivity(intent10);
                return Unit.INSTANCE;
        }
    }
}
