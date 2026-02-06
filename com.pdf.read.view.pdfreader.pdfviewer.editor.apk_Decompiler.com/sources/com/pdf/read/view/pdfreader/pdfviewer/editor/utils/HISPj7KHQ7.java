package com.pdf.read.view.pdfreader.pdfviewer.editor.utils;

import android.content.Context;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8390OoooO0O;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new Object();
    /* access modifiers changed from: private */
    public static volatile boolean isInitialized;

    public final void Wja3o2vx62(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (!isInitialized) {
            synchronized (this) {
                try {
                    if (!isInitialized) {
                        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C8390OoooO0O.o0000OO0, C8374OooOooO.Wja3o2vx62(), (CoroutineStart) null, new DummyFileInitializer$initialize$1$1(context, (C9872eyd3OXAZgV<? super DummyFileInitializer$initialize$1$1>) null), 2);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
