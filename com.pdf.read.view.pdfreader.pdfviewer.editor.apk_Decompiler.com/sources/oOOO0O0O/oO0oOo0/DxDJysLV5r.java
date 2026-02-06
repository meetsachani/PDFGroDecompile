package oOOO0O0O.oo0oOO0;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import com.google.common.collect.ImmutableList;
import oOOO0O0O.o00O000.C1892Oooo0oO;
import oOOO0O0O.o00O000.C1905Ooooo0o;
import oOOO0O0O.o00O000.OooO0OO;
import oOOO0O0O.o00O00oO.C2045Oooo0OO;

public final class DxDJysLV5r implements C1892Oooo0oO {
    private final C1905Ooooo0o videoFrameProcessorFactory;

    public DxDJysLV5r(C1905Ooooo0o ooooo0o) {
        this.videoFrameProcessorFactory = ooooo0o;
    }

    public final void HISPj7KHQ7(Context context, OooO0OO oooO0OO, SJowARcXwM sJowARcXwM, C2045Oooo0OO oooo0OO, ImmutableList immutableList) {
        try {
            ((DxDJysLV5r) ((C1892Oooo0oO) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(new Class[]{C1905Ooooo0o.class}).newInstance(new Object[]{this.videoFrameProcessorFactory}))).HISPj7KHQ7(context, oooO0OO, sJowARcXwM, oooo0OO, immutableList);
        } catch (Exception e) {
            throw VideoFrameProcessingException.from(e);
        }
    }
}
