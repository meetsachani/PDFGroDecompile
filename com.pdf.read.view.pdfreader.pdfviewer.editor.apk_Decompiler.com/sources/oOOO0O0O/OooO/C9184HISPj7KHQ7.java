package oOOO0O0O.oOOO;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

/* renamed from: oOOO0O0O.oOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9184HISPj7KHQ7 {
    public static final CreationExtras HISPj7KHQ7(Bundle bundle, ViewModelStoreOwner viewModelStoreOwner) {
        Object obj;
        C8255OooO0o0.OooOOO0(bundle, "<this>");
        C8255OooO0o0.OooOOO0(viewModelStoreOwner, "viewModelStoreOwner");
        CreationExtras creationExtras = null;
        if (bundle.keySet().isEmpty()) {
            return null;
        }
        try {
            MutableCreationExtras mutableCreationExtras = new MutableCreationExtras((CreationExtras) null, 1, (C8263OyIbF7L6XB) null);
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, bundle);
            mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, viewModelStoreOwner);
            mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, (SJowARcXwM) viewModelStoreOwner);
            obj = Result.m4391constructorimpl(mutableCreationExtras);
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        if (!Result.m4397isFailureimpl(obj)) {
            creationExtras = obj;
        }
        return creationExtras;
    }
}
