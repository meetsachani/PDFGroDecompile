package kotlinx.coroutines.tasks;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8358OooOOO0;
import oOOO0O0O.oO0oOoO0.C8370OooOoO0;
import oOOO0O0O.oO0oOoO0.C8391OoooOO0;
import org.jetbrains.annotations.Nullable;

final class TasksKt$asTask$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ CancellationTokenSource $cancellation;
    final /* synthetic */ TaskCompletionSource<Object> $source;
    final /* synthetic */ C8370OooOoO0 $this_asTask;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TasksKt$asTask$1(CancellationTokenSource cancellationTokenSource, C8370OooOoO0 oooOoO0, TaskCompletionSource<Object> taskCompletionSource) {
        super(1);
        this.$cancellation = cancellationTokenSource;
        this.$this_asTask = oooOoO0;
        this.$source = taskCompletionSource;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        if (th instanceof CancellationException) {
            this.$cancellation.cancel();
            return;
        }
        Object Oooo0oo = ((OyIbF7L6XB) this.$this_asTask).Oooo0oo();
        if (!(Oooo0oo instanceof C8391OoooOO0)) {
            Exception exc = null;
            C8358OooOOO0 oooOOO0 = Oooo0oo instanceof C8358OooOOO0 ? (C8358OooOOO0) Oooo0oo : null;
            Throwable th2 = oooOOO0 != null ? oooOOO0.HISPj7KHQ7 : null;
            if (th2 == null) {
                this.$source.setResult(this.$this_asTask.OyIbF7L6XB());
                return;
            }
            TaskCompletionSource<Object> taskCompletionSource = this.$source;
            if (th2 instanceof Exception) {
                exc = (Exception) th2;
            }
            if (exc == null) {
                exc = new RuntimeExecutionException(th2);
            }
            taskCompletionSource.setException(exc);
            return;
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }
}
