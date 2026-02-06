package oOOO0O0O.o0o00OoO;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.tracing.ComponentMonitor;

/* renamed from: oOOO0O0O.o0o00OoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4794HISPj7KHQ7 implements ComponentFactory {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ String Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ C4794HISPj7KHQ7(String str, Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = obj;
    }

    public final Object create(ComponentContainer componentContainer) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return LibraryVersion.create(this.Wja3o2vx62, ((LibraryVersionComponent.VersionExtractor) this.eyd3OXAZgV).extract((Context) componentContainer.get(Context.class)));
            default:
                return ComponentMonitor.lambda$processRegistrar$0(this.Wja3o2vx62, (Component) this.eyd3OXAZgV, componentContainer);
        }
    }
}
