package oOOO0O0O.o0O000Oo;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxIterator;
import com.box.androidsdk.content.models.BoxIteratorBoxEntity;
import com.box.androidsdk.content.models.BoxObject;
import com.box.androidsdk.content.requests.BoxRequest;
import oOOO0O0O.o0O000o0.BsUTWEAMAI;
import oOOO0O0O.o0O000o0.Wja3o2vx62;

public final class eyd3OXAZgV extends Wja3o2vx62 {
    public final /* synthetic */ int eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eyd3OXAZgV(BoxRequest boxRequest, int i) {
        super(boxRequest);
        this.eyd3OXAZgV = i;
    }

    public BoxObject Wja3o2vx62(Class cls, BsUTWEAMAI bsUTWEAMAI) {
        switch (this.eyd3OXAZgV) {
            case 1:
                return ((BoxIterator) super.Wja3o2vx62(BoxIteratorBoxEntity.class, bsUTWEAMAI)).a(0);
            default:
                return super.Wja3o2vx62(cls, bsUTWEAMAI);
        }
    }

    public boolean eyd3OXAZgV(BoxRequest boxRequest, BsUTWEAMAI bsUTWEAMAI, BoxException boxException) {
        switch (this.eyd3OXAZgV) {
            case 0:
                return false;
            default:
                return super.eyd3OXAZgV(boxRequest, bsUTWEAMAI, boxException);
        }
    }
}
