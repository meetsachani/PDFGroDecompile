package oOOO0O0O.o0oOo;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel;
import oOOO0O0O.oO000.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6338HISPj7KHQ7 implements ViewModelProvider.Factory {
    @Nullable
    private final HISPj7KHQ7 apiServices;

    public C6338HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        this.apiServices = hISPj7KHQ7;
    }

    public final ViewModel create(Class cls) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        if (cls.isAssignableFrom(FeedbackViewModel.class)) {
            return new FeedbackViewModel(this.apiServices);
        }
        throw new IllegalArgumentException("ViewModel Not Found");
    }
}
