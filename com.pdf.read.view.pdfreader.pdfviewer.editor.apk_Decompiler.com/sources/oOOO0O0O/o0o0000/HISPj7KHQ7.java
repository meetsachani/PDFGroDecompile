package oOOO0O0O.o0o0000;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class HISPj7KHQ7 implements Provider {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ HISPj7KHQ7(int i, Object obj, Object obj2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = obj2;
    }

    public final Object get() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ((FirebaseApp) this.Wja3o2vx62).lambda$new$0((Context) this.eyd3OXAZgV);
            case 1:
                return ((ComponentRuntime) this.Wja3o2vx62).lambda$discoverComponents$0((Component) this.eyd3OXAZgV);
            default:
                return DefaultHeartBeatController.lambda$new$2((Context) this.eyd3OXAZgV, (String) this.Wja3o2vx62);
        }
    }

    public /* synthetic */ HISPj7KHQ7(Context context, String str) {
        this.HISPj7KHQ7 = 2;
        this.eyd3OXAZgV = context;
        this.Wja3o2vx62 = str;
    }
}
