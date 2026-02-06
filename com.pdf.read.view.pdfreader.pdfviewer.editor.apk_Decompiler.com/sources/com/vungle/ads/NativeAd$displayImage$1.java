package com.vungle.ads;

import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class NativeAd$displayImage$1 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ ImageView $imageView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NativeAd$displayImage$1(ImageView imageView) {
        super(1);
        this.$imageView = imageView;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Bitmap) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull final Bitmap bitmap) {
        C8255OooO0o0.OooOOO0(bitmap, "it");
        final ImageView imageView = this.$imageView;
        if (imageView != null) {
            C7756OooOOOo.INSTANCE.runOnUiThread(new Function0<Unit>() {
                public final void invoke() {
                    imageView.setImageBitmap(bitmap);
                }
            });
        }
    }
}
