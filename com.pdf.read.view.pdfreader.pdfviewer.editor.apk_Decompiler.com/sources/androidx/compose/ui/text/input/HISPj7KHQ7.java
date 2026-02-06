package androidx.compose.ui.text.input;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.o0000oo0.C1373OooO0OO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public final class HISPj7KHQ7 implements C1373OooO0OO {
    private final C8218SJowARcXwM imm$delegate;

    public HISPj7KHQ7(Context context) {
        this.imm$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.NONE, new InputMethodManagerImpl$imm$2(context));
    }

    public final InputMethodManager HISPj7KHQ7() {
        return (InputMethodManager) this.imm$delegate.getValue();
    }
}
