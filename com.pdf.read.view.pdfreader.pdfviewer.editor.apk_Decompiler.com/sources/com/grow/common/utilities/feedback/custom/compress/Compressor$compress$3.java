package com.grow.common.utilities.feedback.custom.compress;

import android.content.Context;
import com.grow.common.utilities.feedback.custom.compress.constraint.Compression;
import com.grow.common.utilities.feedback.custom.compress.constraint.Constraint;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0oOo0.C6340Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.feedback.custom.compress.Compressor$compress$3", f = "Compressor.kt", l = {}, m = "invokeSuspend")
public final class Compressor$compress$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super File>, Object> {
    final /* synthetic */ Function1<Compression, Unit> $compressionPatch;
    final /* synthetic */ Context $context;
    final /* synthetic */ File $imageFile;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Compressor$compress$3(Context context, File file, Function1<? super Compression, Unit> function1, C9872eyd3OXAZgV<? super Compressor$compress$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$context = context;
        this.$imageFile = file;
        this.$compressionPatch = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new Compressor$compress$3(this.$context, this.$imageFile, this.$compressionPatch, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Ref$ObjectRef OooOOOO = C0810OooO0o.OooOOOO(obj);
            OooOOOO.element = C6340Wja3o2vx62.eyd3OXAZgV(this.$context, this.$imageFile);
            Compression compression = new Compression();
            this.$compressionPatch.invoke(compression);
            for (Constraint constraint : compression.getConstraints$feedbackModule_release()) {
                while (!constraint.isSatisfied((File) OooOOOO.element)) {
                    OooOOOO.element = constraint.satisfy((File) OooOOOO.element);
                }
            }
            return OooOOOO.element;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super File> eyd3oxazgv) {
        return ((Compressor$compress$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
