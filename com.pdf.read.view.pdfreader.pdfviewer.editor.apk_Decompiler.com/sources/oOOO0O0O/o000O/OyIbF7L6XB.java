package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

public final class OyIbF7L6XB {
    public final int BsUTWEAMAI = -1;
    public final float DxDJysLV5r = Float.NaN;
    public final float HISPj7KHQ7 = Float.NaN;
    public final float Wja3o2vx62 = Float.NaN;
    public final float eyd3OXAZgV = Float.NaN;

    public OyIbF7L6XB(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), OooOO0O.OooO00o);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.BsUTWEAMAI);
                this.BsUTWEAMAI = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                    new C1403OooO0oo().eyd3OXAZgV((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.DxDJysLV5r = obtainStyledAttributes.getDimension(index, this.DxDJysLV5r);
            } else if (index == 2) {
                this.Wja3o2vx62 = obtainStyledAttributes.getDimension(index, this.Wja3o2vx62);
            } else if (index == 3) {
                this.eyd3OXAZgV = obtainStyledAttributes.getDimension(index, this.eyd3OXAZgV);
            } else if (index == 4) {
                this.HISPj7KHQ7 = obtainStyledAttributes.getDimension(index, this.HISPj7KHQ7);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        obtainStyledAttributes.recycle();
    }
}
