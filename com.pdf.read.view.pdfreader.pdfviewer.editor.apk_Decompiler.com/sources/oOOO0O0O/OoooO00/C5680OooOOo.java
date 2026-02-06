package oOOO0O0O.oOOOo00;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOooo.C0570ooOO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0oOo.C3938Wja3o2vx62;
import oOOO0O0O.oOOOOooO.o00000;

/* renamed from: oOOO0O0O.oOOOo00.OooOOo  reason: case insensitive filesystem */
public final class C5680OooOOo extends C0570ooOO {
    private final int avatarRadius;
    private final o00000 avatarView;
    private final TextView commentText;
    private final Context context;
    private final C5681OooOOo0 listener;
    private final C3938Wja3o2vx62 picasso;
    private final TextView subjectText;
    private final TextView timeText;
    private final TextView userText;

    public C5680OooOOo(View view, C5681OooOOo0 oooOOo0, C3938Wja3o2vx62 wja3o2vx62) {
        super(view);
        this.listener = oooOOo0;
        this.picasso = wja3o2vx62;
        Context context2 = view.getContext();
        this.context = context2;
        C2371HISPj7KHQ7.OooOOo(view.findViewById(2131296759));
        this.timeText = (TextView) view.findViewById(2131296763);
        this.userText = (TextView) view.findViewById(2131296764);
        this.subjectText = (TextView) view.findViewById(2131296762);
        this.commentText = (TextView) view.findViewById(2131296760);
        this.avatarRadius = context2.getResources().getDimensionPixelOffset(R.dimen._379sdp);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x009c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.oOOOo00.C5668OooO0Oo r6) {
        /*
            r5 = this;
            android.widget.TextView r0 = r5.userText
            android.content.Context r1 = r5.context
            r2 = 2131624111(0x7f0e00af, float:1.8875392E38)
            java.lang.String r1 = r1.getString(r2)
            java.util.ArrayList r2 = r6.DxDJysLV5r()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r3.add(r1)
            java.lang.String r1 = ", "
            java.lang.String r1 = android.text.TextUtils.join(r1, r3)
            r0.setText(r1)
            android.widget.TextView r0 = r5.subjectText
            boolean r1 = r6.cWbN6pumKk()
            if (r1 == 0) goto L_0x003a
            android.content.Context r1 = r5.context
            java.lang.String r2 = r6.Wja3o2vx62()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 2131624112(0x7f0e00b0, float:1.8875395E38)
            java.lang.String r1 = r1.getString(r3, r2)
            goto L_0x003e
        L_0x003a:
            java.lang.String r1 = r6.Wja3o2vx62()
        L_0x003e:
            r0.setText(r1)
            boolean r0 = r6.SJowARcXwM()
            if (r0 == 0) goto L_0x004d
            android.widget.TextView r0 = r5.commentText
            r1 = 2131624113(0x7f0e00b1, float:1.8875397E38)
            goto L_0x0058
        L_0x004d:
            boolean r0 = r6.OyIbF7L6XB()
            if (r0 == 0) goto L_0x005c
            android.widget.TextView r0 = r5.commentText
            r1 = 2131623981(0x7f0e002d, float:1.8875129E38)
        L_0x0058:
            r0.setText(r1)
            goto L_0x0065
        L_0x005c:
            android.widget.TextView r0 = r5.commentText
            java.lang.String r1 = r6.BsUTWEAMAI()
            r0.setText(r1)
        L_0x0065:
            android.widget.TextView r0 = r5.timeText
            java.util.Date r1 = r6.R7N8DF4OVS()
            android.content.Context r2 = r5.context
            long r3 = r1.getTime()
            r1 = 0
            java.lang.CharSequence r2 = android.text.format.DateUtils.getRelativeTimeSpanString(r2, r3, r1)
            r0.setText(r2)
            boolean r0 = r6.cWbN6pumKk()
            java.util.ArrayList r2 = r6.DxDJysLV5r()
            java.lang.String r6 = r6.HISPj7KHQ7()
            r3 = 0
            if (r0 == 0) goto L_0x009c
            boolean r6 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r6)
            if (r6 == 0) goto L_0x0095
            java.lang.Object r6 = r2.get(r1)
            java.lang.String r6 = (java.lang.String) r6
            throw r3
        L_0x0095:
            java.lang.Object r6 = r2.get(r1)
            java.lang.String r6 = (java.lang.String) r6
            throw r3
        L_0x009c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOo00.C5680OooOOo.HISPj7KHQ7(oOOO0O0O.oOOOo00.OooO0Oo):void");
    }
}
