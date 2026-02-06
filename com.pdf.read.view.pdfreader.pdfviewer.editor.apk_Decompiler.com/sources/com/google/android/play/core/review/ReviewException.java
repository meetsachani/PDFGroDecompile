package com.google.android.play.core.review;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;
import oOOO0O0O.o0Ooo0o0.C5359HISPj7KHQ7;

public class ReviewException extends ApiException {
    public ReviewException(int i) {
        super(new Status(i, String.format(Locale.getDefault(), "Review Error(%d): %s", new Object[]{Integer.valueOf(i), C5359HISPj7KHQ7.HISPj7KHQ7(i)})));
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
