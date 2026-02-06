package oOOO0O0O.o0o0000o;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

public final /* synthetic */ class HISPj7KHQ7 implements ComponentFactory {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ HISPj7KHQ7(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final Object create(ComponentContainer componentContainer) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return Component.lambda$of$2(this.Wja3o2vx62, componentContainer);
            case 1:
                return Component.lambda$intoSet$4(this.Wja3o2vx62, componentContainer);
            case 2:
                return Component.lambda$intoSet$3(this.Wja3o2vx62, componentContainer);
            case 3:
                return Component.lambda$of$0(this.Wja3o2vx62, componentContainer);
            default:
                return Component.lambda$of$1(this.Wja3o2vx62, componentContainer);
        }
    }
}
