package oOOO0O0O.R7N8DF4OVS;

import android.app.Activity;
import android.app.Fragment;
import android.archv1.lifecycle.c$a;
import android.os.Bundle;

public final class cWbN6pumKk extends Fragment {
    public static final /* synthetic */ int o0000OO0 = 0;
    private R7N8DF4OVS a;

    public final void HISPj7KHQ7(c$a c_a) {
        Activity activity = getActivity();
        if (activity instanceof Wja3o2vx62) {
            DxDJysLV5r lifecycle = ((Wja3o2vx62) activity).getLifecycle();
            if (lifecycle instanceof DxDJysLV5r) {
                lifecycle.Wja3o2vx62(c_a);
            }
        }
    }

    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        HISPj7KHQ7(c$a.ON_CREATE);
    }

    public final void onDestroy() {
        super.onDestroy();
        HISPj7KHQ7(c$a.ON_DESTROY);
    }

    public final void onPause() {
        super.onPause();
        HISPj7KHQ7(c$a.ON_PAUSE);
    }

    public final void onResume() {
        super.onResume();
        HISPj7KHQ7(c$a.ON_RESUME);
    }

    public final void onStart() {
        super.onStart();
        HISPj7KHQ7(c$a.ON_START);
    }

    public final void onStop() {
        super.onStop();
        HISPj7KHQ7(c$a.ON_STOP);
    }
}
