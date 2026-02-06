package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.AppExtKt$isPlayStoreEnable$1", f = "AppExt.kt", l = {}, m = "invokeSuspend")
final class AppExtKt$isPlayStoreEnable$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $onSuccess;
    final /* synthetic */ Activity $this_isPlayStoreEnable;
    int label;

    @C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.AppExtKt$isPlayStoreEnable$1$1", f = "AppExt.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.AppExtKt$isPlayStoreEnable$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(function1, z, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                function1.invoke(Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppExtKt$isPlayStoreEnable$1(Activity activity, Function1<? super Boolean, Unit> function1, C9872eyd3OXAZgV<? super AppExtKt$isPlayStoreEnable$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_isPlayStoreEnable = activity;
        this.$onSuccess = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AppExtKt$isPlayStoreEnable$1(this.$this_isPlayStoreEnable, this.$onSuccess, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            String string = this.$this_isPlayStoreEnable.getResources().getString(R.string.app_store_link);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            List<ResolveInfo> queryIntentActivities = this.$this_isPlayStoreEnable.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(string)), 65536);
            C8255OooO0o0.OooOO0o(queryIntentActivities, "queryIntentActivities(...)");
            Iterable iterable = queryIntentActivities;
            final boolean z = false;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (C8255OooO0o0.OooO0o(((ResolveInfo) it2.next()).activityInfo.packageName, "com.android.vending")) {
                            z = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            C8365OooOo0 SJowARcXwM = HISPj7KHQ7.SJowARcXwM();
            final Function1<Boolean, Unit> function1 = this.$onSuccess;
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(SJowARcXwM, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AppExtKt$isPlayStoreEnable$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
