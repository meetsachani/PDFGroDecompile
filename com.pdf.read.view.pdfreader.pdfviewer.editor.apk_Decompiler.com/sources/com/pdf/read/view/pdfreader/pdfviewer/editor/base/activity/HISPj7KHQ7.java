package com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0o0.C0621OooO0oO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0oOoOO0.C6375HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class HISPj7KHQ7 implements Function0 {
    public final /* synthetic */ ParentBaseActivity o0000OO0;

    public /* synthetic */ HISPj7KHQ7(ParentBaseActivity parentBaseActivity) {
        this.o0000OO0 = parentBaseActivity;
    }

    public final Object invoke() {
        String str;
        int i = ParentBaseActivity.o0000OO;
        String selectedAppLanguageCode = PreferenceHolder.INSTANCE.getSelectedAppLanguageCode(this.o0000OO0);
        if (!C0621OooO0oO.cWbN6pumKk().DxDJysLV5r()) {
            Locale Wja3o2vx62 = C0621OooO0oO.cWbN6pumKk().Wja3o2vx62(0);
            str = Wja3o2vx62 != null ? Wja3o2vx62.getLanguage() : null;
        } else {
            str = Locale.getDefault().getLanguage();
        }
        if (!C8255OooO0o0.OooO0o(str, selectedAppLanguageCode) && C3595DxDJysLV5r.OooOOO0(selectedAppLanguageCode)) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6375HISPj7KHQ7.HISPj7KHQ7(), (C9869SJowARcXwM) null, (CoroutineStart) null, new ParentBaseActivity$changeApplicationLocale$1$1(selectedAppLanguageCode, (C9872eyd3OXAZgV<? super ParentBaseActivity$changeApplicationLocale$1$1>) null), 3);
        }
        return Unit.INSTANCE;
    }
}
