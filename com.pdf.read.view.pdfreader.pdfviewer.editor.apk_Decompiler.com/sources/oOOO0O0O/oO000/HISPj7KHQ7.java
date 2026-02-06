package oOOO0O0O.oO000;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryResponse;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackResponse;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.ItemUtcTime;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.oOOOOoO0.C9305OooO0oo;
import oOOO0O0O.oOOOOoO0.C9307OooOOOo;
import oOOO0O0O.oOOOOoO0.OooO;
import oOOO0O0O.oOOOOoO0.OooO0OO;
import oOOO0O0O.oOOOOoO0.OooO0o;
import oOOO0O0O.oOOOOoO0.OyIbF7L6XB;
import oOOO0O0O.oOOOOoO0.R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface HISPj7KHQ7 {
    @Nullable
    @OooO0OO
    @OooO0o("feedback/addFeedback")
    Object DxDJysLV5r(@NotNull @OyIbF7L6XB("Accept-Language") String str, @Nullable @C9305OooO0oo ArrayList<MultipartBody.Part> arrayList, @NotNull @OooO HashMap<String, RequestBody> hashMap, @NotNull C9872eyd3OXAZgV<? super FeedbackResponse> eyd3oxazgv);

    @Nullable
    @OooO0OO
    @OooO0o("feedback/addFeedback")
    Object HISPj7KHQ7(@NotNull @OyIbF7L6XB("Accept-Language") String str, @NotNull @OooO HashMap<String, RequestBody> hashMap, @NotNull C9872eyd3OXAZgV<? super FeedbackResponse> eyd3oxazgv);

    @Nullable
    @R7N8DF4OVS
    Object Wja3o2vx62(@NotNull @C9307OooOOOo String str, @NotNull C9872eyd3OXAZgV<? super ItemUtcTime> eyd3oxazgv);

    @Nullable
    @R7N8DF4OVS("feedback/getFeedbackCategories")
    Object eyd3OXAZgV(@NotNull @OyIbF7L6XB("Accept-Language") String str, @NotNull C9872eyd3OXAZgV<? super FeedbackCategoryResponse> eyd3oxazgv);
}
