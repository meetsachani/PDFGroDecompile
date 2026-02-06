package oOOO0O0O.o00000;

import android.view.View;
import android.view.autofill.AutofillManager;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 implements Wja3o2vx62 {
    private final AutofillManager autofillManager;
    private final R7N8DF4OVS autofillTree;
    private final View view;

    public HISPj7KHQ7(View view2, R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(view2, "view");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "autofillTree");
        this.view = view2;
        this.autofillTree = r7n8df4ovs;
        AutofillManager autofillManager2 = (AutofillManager) view2.getContext().getSystemService(AutofillManager.class);
        if (autofillManager2 != null) {
            this.autofillManager = autofillManager2;
            view2.setImportantForAutofill(1);
            return;
        }
        throw new IllegalStateException("Autofill service could not be located.".toString());
    }

    public final AutofillManager HISPj7KHQ7() {
        return this.autofillManager;
    }

    public final R7N8DF4OVS Wja3o2vx62() {
        return this.autofillTree;
    }

    public final View eyd3OXAZgV() {
        return this.view;
    }
}
