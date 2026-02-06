package oOOO0O0O.oO00oOO;

import com.vungle.ads.internal.protos.HISPj7KHQ7;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKErrorBatch;
import com.vungle.ads.internal.protos.Wja3o2vx62;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;

/* renamed from: oOOO0O0O.oO00oOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7517eyd3OXAZgV extends C6135Oooo0O0 implements C7514DxDJysLV5r {
    public /* synthetic */ C7517eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7) {
        this();
    }

    public C7517eyd3OXAZgV addAllErrors(Iterable<? extends Sdk$SDKError> iterable) {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).addAllErrors(iterable);
        return this;
    }

    public C7517eyd3OXAZgV addErrors(Sdk$SDKError sdk$SDKError) {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).addErrors(sdk$SDKError);
        return this;
    }

    public C7517eyd3OXAZgV clearErrors() {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).clearErrors();
        return this;
    }

    public Sdk$SDKError getErrors(int i) {
        return ((Sdk$SDKErrorBatch) this.instance).getErrors(i);
    }

    public int getErrorsCount() {
        return ((Sdk$SDKErrorBatch) this.instance).getErrorsCount();
    }

    public List<Sdk$SDKError> getErrorsList() {
        return Collections.unmodifiableList(((Sdk$SDKErrorBatch) this.instance).getErrorsList());
    }

    public C7517eyd3OXAZgV removeErrors(int i) {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).removeErrors(i);
        return this;
    }

    public C7517eyd3OXAZgV setErrors(int i, Sdk$SDKError sdk$SDKError) {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).setErrors(i, sdk$SDKError);
        return this;
    }

    private C7517eyd3OXAZgV() {
        super(Sdk$SDKErrorBatch.DEFAULT_INSTANCE);
    }

    public C7517eyd3OXAZgV addErrors(int i, Sdk$SDKError sdk$SDKError) {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).addErrors(i, sdk$SDKError);
        return this;
    }

    public C7517eyd3OXAZgV setErrors(int i, Wja3o2vx62 wja3o2vx62) {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).setErrors(i, (Sdk$SDKError) wja3o2vx62.build());
        return this;
    }

    public C7517eyd3OXAZgV addErrors(Wja3o2vx62 wja3o2vx62) {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).addErrors((Sdk$SDKError) wja3o2vx62.build());
        return this;
    }

    public C7517eyd3OXAZgV addErrors(int i, Wja3o2vx62 wja3o2vx62) {
        copyOnWrite();
        ((Sdk$SDKErrorBatch) this.instance).addErrors(i, (Sdk$SDKError) wja3o2vx62.build());
        return this;
    }
}
