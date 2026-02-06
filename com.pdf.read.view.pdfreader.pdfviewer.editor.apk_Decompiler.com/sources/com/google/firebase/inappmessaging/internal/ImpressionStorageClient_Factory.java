package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata({"com.google.firebase.inappmessaging.internal.injection.qualifiers.ImpressionStore"})
@ScopeMetadata("javax.inject.Singleton")
public final class ImpressionStorageClient_Factory implements Factory<ImpressionStorageClient> {
    private final C8196HISPj7KHQ7 storageClientProvider;

    public ImpressionStorageClient_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.storageClientProvider = hISPj7KHQ7;
    }

    public static ImpressionStorageClient_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new ImpressionStorageClient_Factory(hISPj7KHQ7);
    }

    public static ImpressionStorageClient newInstance(ProtoStorageClient protoStorageClient) {
        return new ImpressionStorageClient(protoStorageClient);
    }

    public ImpressionStorageClient get() {
        return newInstance((ProtoStorageClient) this.storageClientProvider.get());
    }
}
