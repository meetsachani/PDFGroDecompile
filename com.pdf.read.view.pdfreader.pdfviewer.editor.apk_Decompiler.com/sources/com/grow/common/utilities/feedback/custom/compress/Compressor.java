package com.grow.common.utilities.feedback.custom.compress;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.grow.common.utilities.feedback.custom.compress.constraint.Compression;
import com.grow.common.utilities.feedback.custom.compress.constraint.DefaultConstraintKt;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class Compressor {
    @NotNull
    public static final Compressor INSTANCE = new Compressor();

    private Compressor() {
    }

    public static /* synthetic */ Object compress$default(Compressor compressor, Context context, File file, C9869SJowARcXwM sJowARcXwM, Function1 function1, C9872eyd3OXAZgV eyd3oxazgv, int i, Object obj) {
        if ((i & 4) != 0) {
            sJowARcXwM = C8374OooOooO.Wja3o2vx62();
        }
        C9869SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        if ((i & 8) != 0) {
            function1 = new HISPj7KHQ7(11);
        }
        return compressor.compress(context, file, sJowARcXwM2, function1, eyd3oxazgv);
    }

    /* access modifiers changed from: private */
    public static final Unit compress$lambda$0(Compression compression) {
        C8255OooO0o0.OooOOO0(compression, "<this>");
        DefaultConstraintKt.m269default(compression, IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION, 816, Bitmap.CompressFormat.JPEG, 80);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object compress(@NotNull Context context, @NotNull File file, @NotNull C9869SJowARcXwM sJowARcXwM, @NotNull Function1<? super Compression, Unit> function1, @NotNull C9872eyd3OXAZgV<? super File> eyd3oxazgv) {
        return kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(sJowARcXwM, new Compressor$compress$3(context, file, function1, (C9872eyd3OXAZgV<? super Compressor$compress$3>) null), eyd3oxazgv);
    }
}
