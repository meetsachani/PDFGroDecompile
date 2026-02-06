package oOOO0O0O.o00ooo00;

import com.applovin.impl.privacy.cmp.a;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;

/* renamed from: oOOO0O0O.o00ooo00.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3432HISPj7KHQ7 implements ConsentInformation.OnConsentInfoUpdateFailureListener, UserMessagingPlatform.OnConsentFormLoadSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener {
    public final /* synthetic */ a.C0015a o0000OO;
    public final /* synthetic */ a o0000OO0;

    public /* synthetic */ C3432HISPj7KHQ7(a aVar, a.C0015a aVar2) {
        this.o0000OO0 = aVar;
        this.o0000OO = aVar2;
    }

    public void onConsentFormLoadFailure(FormError formError) {
        this.o0000OO0.a(this.o0000OO, formError);
    }

    public void onConsentFormLoadSuccess(ConsentForm consentForm) {
        this.o0000OO0.a(this.o0000OO, consentForm);
    }

    public void onConsentInfoUpdateFailure(FormError formError) {
        this.o0000OO0.b(this.o0000OO, formError);
    }
}
