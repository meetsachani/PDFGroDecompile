package io.reactivex.rxjava3.disposables;

import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class SubscriptionDisposable extends ReferenceDisposable<DxDJysLV5r> {
    private static final long serialVersionUID = -707001650852963139L;

    public SubscriptionDisposable(DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
    }

    public void onDisposed(DxDJysLV5r dxDJysLV5r) {
        dxDJysLV5r.cancel();
    }
}
