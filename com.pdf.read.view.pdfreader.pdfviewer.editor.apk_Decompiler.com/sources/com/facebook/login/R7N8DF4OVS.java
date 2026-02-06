package com.facebook.login;

import androidx.activity.result.ActivityResult;
import com.facebook.login.LoginFragment;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.inmobi.media.C5791e1;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class R7N8DF4OVS implements HISPj7KHQ7, OnSuccessListener, OnCompleteListener {
    public final /* synthetic */ Function1 o0000OO0;

    public /* synthetic */ R7N8DF4OVS(Function1 function1) {
        this.o0000OO0 = function1;
    }

    public void HISPj7KHQ7(Object obj) {
        LoginFragment.Companion companion = LoginFragment.Companion;
        Function1 function1 = this.o0000OO0;
        C8255OooO0o0.OooOOO0(function1, "$tmp0");
        function1.invoke((ActivityResult) obj);
    }

    public void onComplete(Task task) {
        C8255OooO0o0.OooOOO0(task, "result");
        this.o0000OO0.invoke(Boolean.valueOf(task.isSuccessful()));
    }

    public void onSuccess(Object obj) {
        C5791e1.a(this.o0000OO0, obj);
    }
}
