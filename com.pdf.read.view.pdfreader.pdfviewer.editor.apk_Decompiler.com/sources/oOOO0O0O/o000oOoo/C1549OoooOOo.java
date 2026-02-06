package oOOO0O0O.o000Oooo;

import android.view.ContentInfo;
import android.view.View;

/* renamed from: oOOO0O0O.o000Oooo.OoooOOo  reason: case insensitive filesystem */
public abstract class C1549OoooOOo {
    public static String[] HISPj7KHQ7(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C1514OooO0Oo Wja3o2vx62(View view, C1514OooO0Oo oooO0Oo) {
        ContentInfo DxDJysLV5r = oooO0Oo.DxDJysLV5r();
        ContentInfo performReceiveContent = view.performReceiveContent(DxDJysLV5r);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == DxDJysLV5r ? oooO0Oo : new C1514OooO0Oo(new C1511OooO00o(performReceiveContent));
    }
}
