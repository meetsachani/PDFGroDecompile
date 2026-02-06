package oOOO0O0O.o0o00OOO;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import oOOO0O0O.oO0OOO0.C7782OooO00o;

/* renamed from: oOOO0O0O.o0o00OOO.OooO0OO  reason: case insensitive filesystem */
public final /* synthetic */ class C4778OooO0OO implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ C7782OooO00o o0000OO0;

    public /* synthetic */ C4778OooO0OO(C7782OooO00o oooO00o) {
        this.o0000OO0 = oooO00o;
    }

    public void onFailure(Exception exc) {
        InAppMessageStreamManager.lambda$taskToMaybe$29(this.o0000OO0, exc);
    }

    public void onSuccess(Object obj) {
        InAppMessageStreamManager.lambda$taskToMaybe$28(this.o0000OO0, obj);
    }
}
