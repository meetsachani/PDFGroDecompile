package com.vungle.ads.internal.presenter;

import com.vungle.ads.HeartbeatMissingError;
import com.vungle.ads.internal.util.SuspendableTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class MRAIDPresenter$suspendableTimer$2 extends Lambda implements Function0<SuspendableTimer> {
    final /* synthetic */ MRAIDPresenter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MRAIDPresenter$suspendableTimer$2(MRAIDPresenter mRAIDPresenter) {
        super(0);
        this.this$0 = mRAIDPresenter;
    }

    @NotNull
    public final SuspendableTimer invoke() {
        final MRAIDPresenter mRAIDPresenter = this.this$0;
        return new SuspendableTimer(6.0d, true, (Function0) null, new Function0<Unit>() {
            public final void invoke() {
                mRAIDPresenter.reportErrorAndCloseAd(new HeartbeatMissingError());
            }
        }, 4, (C8263OyIbF7L6XB) null);
    }
}
