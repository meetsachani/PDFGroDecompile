package oOOO0O0O.o0o000;

import android.content.Context;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import oOOO0O0O.o0OOOoOo.OooOo00;

/* renamed from: oOOO0O0O.o0o000.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C4759Wja3o2vx62 implements ComponentFactory {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4759Wja3o2vx62(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object create(ComponentContainer componentContainer) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ExecutorsRegistrar.BG_EXECUTOR.get();
            case 1:
                return ExecutorsRegistrar.BLOCKING_EXECUTOR.get();
            case 2:
                return ExecutorsRegistrar.LITE_EXECUTOR.get();
            case 3:
                return UiExecutor.INSTANCE;
            case 4:
                return OooOo00.eyd3OXAZgV((Context) componentContainer.get(Context.class));
            case 5:
                return OooOo00.eyd3OXAZgV((Context) componentContainer.get(Context.class));
            case 6:
                return OooOo00.eyd3OXAZgV((Context) componentContainer.get(Context.class));
            case 7:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(componentContainer);
            case 8:
                return DefaultUserAgentPublisher.lambda$component$0(componentContainer);
            case 9:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(componentContainer);
            case 10:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(componentContainer);
            default:
                return AbtRegistrar.lambda$getComponents$0(componentContainer);
        }
    }
}
