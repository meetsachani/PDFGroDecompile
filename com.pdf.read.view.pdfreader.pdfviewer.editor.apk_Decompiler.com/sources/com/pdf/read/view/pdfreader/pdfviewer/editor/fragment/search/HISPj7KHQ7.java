package com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search;

import androidx.lifecycle.LifecycleOwnerKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ MasterDocsFragment o0000OO0;

    public /* synthetic */ HISPj7KHQ7(MasterDocsFragment masterDocsFragment, boolean z) {
        this.o0000OO0 = masterDocsFragment;
        this.o0000OO = z;
    }

    public final Object invoke(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C8255OooO0o0.OooOOO0(arrayList, "it");
        MasterDocsFragment masterDocsFragment = this.o0000OO0;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(masterDocsFragment), (C9869SJowARcXwM) null, (CoroutineStart) null, new MasterDocsFragment$reloadDocuments$2$1$1(arrayList, masterDocsFragment, this.o0000OO, (C9872eyd3OXAZgV<? super MasterDocsFragment$reloadDocuments$2$1$1>) null), 3);
        return Unit.INSTANCE;
    }
}
