package oOOO0O0O.o00000;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI extends AutofillManager.AutofillCallback {
    public static final BsUTWEAMAI HISPj7KHQ7 = new AutofillManager.AutofillCallback();

    public final void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "autofill");
        hISPj7KHQ7.HISPj7KHQ7().registerCallback(this);
    }

    public final void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "autofill");
        hISPj7KHQ7.HISPj7KHQ7().unregisterCallback(this);
    }

    public final void onAutofillEvent(View view, int i, int i2) {
        C8255OooO0o0.OooOOO0(view, "view");
        super.onAutofillEvent(view, i, i2);
        Log.d("Autofill Status", i2 != 1 ? i2 != 2 ? i2 != 3 ? "Unknown status event." : "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account" : "Autofill popup was hidden." : "Autofill popup was shown.");
    }
}
