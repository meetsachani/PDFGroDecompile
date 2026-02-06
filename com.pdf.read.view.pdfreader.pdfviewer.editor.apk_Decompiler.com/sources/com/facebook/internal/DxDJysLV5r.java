package com.facebook.internal;

import com.facebook.FacebookException;
import com.facebook.internal.CollectionMapper;

public final class DxDJysLV5r implements CollectionMapper.OnMapValueCompleteListener {
    public final /* synthetic */ CollectionMapper.Collection HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ CollectionMapper.OnMapperCompleteListener eyd3OXAZgV;

    public DxDJysLV5r(CollectionMapper.Collection collection, Object obj, eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = collection;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = eyd3oxazgv;
    }

    public final void onComplete(Object obj) {
        CollectionMapper.Collection collection = this.HISPj7KHQ7;
        Object obj2 = this.Wja3o2vx62;
        CollectionMapper.OnMapperCompleteListener onMapperCompleteListener = this.eyd3OXAZgV;
        collection.set(obj2, obj, onMapperCompleteListener);
        onMapperCompleteListener.onComplete();
    }

    public final void onError(FacebookException facebookException) {
        this.eyd3OXAZgV.onError(facebookException);
    }
}
