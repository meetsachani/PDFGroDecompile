package oOOO0O0O.o0OoO0;

import android.util.Property;
import android.view.ViewGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

public final class Wja3o2vx62 extends Property {
    public static final Wja3o2vx62 HISPj7KHQ7 = new Property(Float.class, "childrenAlpha");

    public final Object get(Object obj) {
        Float f = (Float) ((ViewGroup) obj).getTag(R.id.mtrl_internal_children_alpha_tag);
        return f != null ? f : Float.valueOf(1.0f);
    }

    public final void set(Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        Float f = (Float) obj2;
        float floatValue = f.floatValue();
        viewGroup.setTag(R.id.mtrl_internal_children_alpha_tag, f);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroup.getChildAt(i).setAlpha(floatValue);
        }
    }
}
