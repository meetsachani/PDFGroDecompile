package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions;

import android.content.Context;
import android.os.Bundle;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.EventExtKt$sessionEvent$1", f = "EventExt.kt", l = {60}, m = "invokeSuspend")
final class EventExtKt$sessionEvent$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function3<Integer, Long, C9872eyd3OXAZgV<? super Unit>, Object> $onComplete;
    final /* synthetic */ Context $this_sessionEvent;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EventExtKt$sessionEvent$1(Context context, Function3<? super Integer, ? super Long, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function3, C9872eyd3OXAZgV<? super EventExtKt$sessionEvent$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_sessionEvent = context;
        this.$onComplete = function3;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new EventExtKt$sessionEvent$1(this.$this_sessionEvent, this.$onComplete, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
            Calendar instance = Calendar.getInstance();
            instance.set(10, 0);
            instance.set(12, 0);
            instance.set(13, 0);
            instance.set(14, 0);
            PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
            if (preferenceHolder.getAppInstallDate(this.$this_sessionEvent).length() == 0) {
                preferenceHolder.setAppInstallDate(this.$this_sessionEvent, simpleDateFormat.format(new Date()));
                preferenceHolder.setAppOpenDayCount(this.$this_sessionEvent, 1);
            } else if (!C8255OooO0o0.OooO0o(preferenceHolder.getAppInstallDate(this.$this_sessionEvent), simpleDateFormat.format(new Date()))) {
                preferenceHolder.setAppInstallDate(this.$this_sessionEvent, simpleDateFormat.format(new Date()));
                Context context = this.$this_sessionEvent;
                preferenceHolder.setAppOpenDayCount(context, preferenceHolder.getAppOpenDayCount(context) + 1);
                preferenceHolder.setSessionCount(this.$this_sessionEvent, 1);
            }
            preferenceHolder.setCurrentDateTime(this.$this_sessionEvent, instance.getTimeInMillis());
            if (preferenceHolder.isUserReachedAtHome(this.$this_sessionEvent)) {
                Context context2 = this.$this_sessionEvent;
                preferenceHolder.setSessionCount(context2, preferenceHolder.getSessionCount(context2) + 1);
            }
            C6668Wja3o2vx62 wja3o2vx62 = HISPj7KHQ7.HISPj7KHQ7;
            HISPj7KHQ7 DxDJysLV5r = wja3o2vx62.DxDJysLV5r();
            DxDJysLV5r.BsUTWEAMAI(new Bundle(), this.$this_sessionEvent.getResources().getString(R.string.event_day) + preferenceHolder.getAppOpenDayCount(this.$this_sessionEvent));
            HISPj7KHQ7 DxDJysLV5r2 = wja3o2vx62.DxDJysLV5r();
            DxDJysLV5r2.BsUTWEAMAI(new Bundle(), this.$this_sessionEvent.getResources().getString(R.string.event_session) + preferenceHolder.getSessionCount(this.$this_sessionEvent));
            Function3<Integer, Long, C9872eyd3OXAZgV<? super Unit>, Object> function3 = this.$onComplete;
            Integer num = new Integer(preferenceHolder.getAppOpenDayCount(this.$this_sessionEvent));
            Long l = new Long(preferenceHolder.getSessionCount(this.$this_sessionEvent));
            this.label = 1;
            if (function3.invoke(num, l, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((EventExtKt$sessionEvent$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
