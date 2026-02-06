package com.facebook.internal;

import com.facebook.FacebookException;
import com.facebook.internal.CollectionMapper;

public final class eyd3OXAZgV implements CollectionMapper.OnMapperCompleteListener {
    public final /* synthetic */ Mutable HISPj7KHQ7;
    public final /* synthetic */ Mutable Wja3o2vx62;
    public final /* synthetic */ CollectionMapper.OnMapperCompleteListener eyd3OXAZgV;

    public eyd3OXAZgV(Mutable mutable, Mutable mutable2, CollectionMapper.OnMapperCompleteListener onMapperCompleteListener) {
        this.HISPj7KHQ7 = mutable;
        this.Wja3o2vx62 = mutable2;
        this.eyd3OXAZgV = onMapperCompleteListener;
    }

    public final void onComplete() {
        if (!((Boolean) this.HISPj7KHQ7.value).booleanValue()) {
            Mutable mutable = this.Wja3o2vx62;
            int intValue = ((Integer) mutable.value).intValue() - 1;
            mutable.value = Integer.valueOf(intValue);
            if (intValue == 0) {
                this.eyd3OXAZgV.onComplete();
            }
        }
    }

    public final void onError(FacebookException facebookException) {
        Mutable mutable = this.HISPj7KHQ7;
        if (!((Boolean) mutable.value).booleanValue()) {
            mutable.value = Boolean.TRUE;
            this.eyd3OXAZgV.onError(facebookException);
        }
    }
}
