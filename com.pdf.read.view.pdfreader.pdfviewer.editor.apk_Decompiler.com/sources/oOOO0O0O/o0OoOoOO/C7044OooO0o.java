package oOOO0O0O.o0oooOoO;

import android.view.View;
import androidx.activity.result.ActivityResult;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingAllSetActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.OnBoardingFullScreenAdActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.PermissionActivity;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.InputStream;
import java.io.ObjectInputStream;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.oO0OO00O.OooO00o;
import oOOO0O0O.oO0OO00O.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oo00o.C3528OooOOoo;
import oOOO0O0O.oo00o.OooOO0O;

/* renamed from: oOOO0O0O.o0oooOoO.OooO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C7044OooO0o implements HISPj7KHQ7, C1526OooOo0o, OyIbF7L6XB, OooOO0O, C3528OooOOoo {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7044OooO0o(int i) {
        this.o0000OO0 = i;
    }

    public void HISPj7KHQ7(Object obj) {
        int i = HomeActivity.o0000OOO;
        C8255OooO0o0.OooOOO0((ActivityResult) obj, "result");
    }

    public oo0o0Oo OooO0o(View view, oo0o0Oo oo0o0oo) {
        switch (this.o0000OO0) {
            case 1:
                int i = OnBoardingAllSetActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "view");
                eyd3OXAZgV R7N8DF4OVS = oo0o0oo.R7N8DF4OVS(7);
                C8255OooO0o0.OooOO0o(R7N8DF4OVS, "getInsets(...)");
                view.setPadding(view.getPaddingLeft(), R7N8DF4OVS.Wja3o2vx62, view.getPaddingRight(), R7N8DF4OVS.DxDJysLV5r);
                return oo0o0Oo.HISPj7KHQ7;
            case 2:
                int i2 = OnBoardingFullScreenAdActivity.o0000OO;
                C8255OooO0o0.OooOOO0(view, "v");
                eyd3OXAZgV R7N8DF4OVS2 = oo0o0oo.R7N8DF4OVS(7);
                C8255OooO0o0.OooOO0o(R7N8DF4OVS2, "getInsets(...)");
                view.setPadding(R7N8DF4OVS2.HISPj7KHQ7, R7N8DF4OVS2.Wja3o2vx62, R7N8DF4OVS2.eyd3OXAZgV, R7N8DF4OVS2.DxDJysLV5r);
                return oo0o0oo;
            case 3:
                int i3 = PermissionActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "view");
                eyd3OXAZgV R7N8DF4OVS3 = oo0o0oo.R7N8DF4OVS(7);
                C8255OooO0o0.OooOO0o(R7N8DF4OVS3, "getInsets(...)");
                view.setPadding(view.getPaddingLeft(), R7N8DF4OVS3.Wja3o2vx62, view.getPaddingRight(), R7N8DF4OVS3.DxDJysLV5r);
                return oo0o0Oo.HISPj7KHQ7;
            default:
                return AdActivity.m4389onCreate$lambda7(view, oo0o0oo);
        }
    }

    public ObjectInputStream provideObjectInputStream(InputStream inputStream) {
        return OooO00o.m4414objectInputStreamProvider$lambda0(inputStream);
    }

    public void release() {
    }
}
