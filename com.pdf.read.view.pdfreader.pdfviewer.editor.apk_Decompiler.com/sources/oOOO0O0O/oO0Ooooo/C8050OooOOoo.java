package oOOO0O0O.oO0OoooO;

import oOOO0O0O.oO0OOOo0.BsUTWEAMAI;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoooO.OooOOoo  reason: case insensitive filesystem */
public final class C8050OooOOoo implements C8057Wja3o2vx62 {
    final /* synthetic */ BsUTWEAMAI $requestListener;

    public C8050OooOOoo(BsUTWEAMAI bsUTWEAMAI) {
        this.$requestListener = bsUTWEAMAI;
    }

    public void onFailure(@Nullable C8038HISPj7KHQ7 hISPj7KHQ7, @Nullable Throwable th) {
        this.$requestListener.onFailure();
    }

    public void onResponse(@Nullable C8038HISPj7KHQ7 hISPj7KHQ7, @Nullable OooO0o oooO0o) {
        this.$requestListener.onSuccess();
    }
}
