package oOOO0O0O.oO00Ooo;

import android.util.Log;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tom_roush.harmony.awt.geom.AffineTransform;
import com.tom_roush.pdfbox.pdmodel.PDPageContentStream$AppendMode;
import java.io.Closeable;
import java.io.OutputStream;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Stack;
import oOOO0O0O.oO00OooO.C7395SJowARcXwM;
import oOOO0O0O.oO00o0.HISPj7KHQ7;
import oOOO0O0O.oO00o00o.Wja3o2vx62;
import oOOO0O0O.oO00o0Oo.C7420DxDJysLV5r;
import oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7;
import oOOO0O0O.oO00o0Oo.C7424eyd3OXAZgV;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00Ooo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7384R7N8DF4OVS implements Closeable {
    private final C7386Wja3o2vx62 document;
    private final Stack<Object> fontStack = new Stack<>();
    private final byte[] formatBuffer;
    private final NumberFormat formatDecimal;
    private boolean inTextMode = false;
    private final Stack<Wja3o2vx62> nonStrokingColorSpaceStack = new Stack<>();
    private OutputStream output;
    private C7383OyIbF7L6XB resources;
    private boolean sourcePageHadContents;
    private final Stack<Wja3o2vx62> strokingColorSpaceStack = new Stack<>();

    public C7384R7N8DF4OVS(C7386Wja3o2vx62 wja3o2vx62, C7378BsUTWEAMAI bsUTWEAMAI, PDPageContentStream$AppendMode pDPageContentStream$AppendMode) {
        C9557HISPj7KHQ7 hISPj7KHQ7;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
        this.formatDecimal = numberInstance;
        this.formatBuffer = new byte[32];
        this.sourcePageHadContents = false;
        this.document = wja3o2vx62;
        C9559OooO00o oooO00o = C9559OooO00o.o000o00o;
        if (pDPageContentStream$AppendMode.isOverwrite() || !bsUTWEAMAI.eyd3OXAZgV()) {
            this.sourcePageHadContents = bsUTWEAMAI.eyd3OXAZgV();
            C7395SJowARcXwM sJowARcXwM = new C7395SJowARcXwM(wja3o2vx62);
            bsUTWEAMAI.BsUTWEAMAI(sJowARcXwM);
            this.output = sJowARcXwM.Wja3o2vx62(oooO00o);
        } else {
            C7395SJowARcXwM sJowARcXwM2 = new C7395SJowARcXwM(wja3o2vx62);
            C9556DxDJysLV5r HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7();
            C9559OooO00o oooO00o2 = C9559OooO00o.o000O0Oo;
            C9574Wja3o2vx62 o000oOoO = HISPj7KHQ7.o000oOoO(oooO00o2);
            if (o000oOoO instanceof C9557HISPj7KHQ7) {
                hISPj7KHQ7 = (C9557HISPj7KHQ7) o000oOoO;
            } else {
                C9557HISPj7KHQ7 hISPj7KHQ72 = new C9557HISPj7KHQ7();
                hISPj7KHQ72.OooOoOO(o000oOoO);
                hISPj7KHQ7 = hISPj7KHQ72;
            }
            if (pDPageContentStream$AppendMode.isPrepend()) {
                hISPj7KHQ7.OooOOOo(0, sJowARcXwM2.eyd3OXAZgV());
            } else {
                hISPj7KHQ7.OooOo0o(sJowARcXwM2);
            }
            bsUTWEAMAI.HISPj7KHQ7().o000OO(oooO00o2, hISPj7KHQ7);
            this.output = sJowARcXwM2.Wja3o2vx62(oooO00o);
        }
        C7383OyIbF7L6XB Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
        this.resources = Wja3o2vx62;
        if (Wja3o2vx62 == null) {
            C7383OyIbF7L6XB oyIbF7L6XB = new C7383OyIbF7L6XB();
            this.resources = oyIbF7L6XB;
            bsUTWEAMAI.R7N8DF4OVS(oyIbF7L6XB);
        }
        numberInstance.setMaximumFractionDigits(5);
        numberInstance.setGroupingUsed(false);
    }

    public final void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, float f, float f2) {
        boolean z = this.inTextMode;
        if (!z) {
            if (z) {
                Log.w("PdfBox-Android", "Saving the graphics state is not allowed within text objects.");
            }
            if (!this.fontStack.isEmpty()) {
                Stack<Object> stack = this.fontStack;
                stack.push(stack.peek());
            }
            if (!this.strokingColorSpaceStack.isEmpty()) {
                Stack<Wja3o2vx62> stack2 = this.strokingColorSpaceStack;
                stack2.push(stack2.peek());
            }
            if (!this.nonStrokingColorSpaceStack.isEmpty()) {
                Stack<Wja3o2vx62> stack3 = this.nonStrokingColorSpaceStack;
                stack3.push(stack3.peek());
            }
            eyd3OXAZgV(CampaignEx.JSON_KEY_AD_Q);
            C7424eyd3OXAZgV eyd3oxazgv = new C7424eyd3OXAZgV(new AffineTransform(f, 0.0f, 0.0f, f2, 0.0f, 0.0f));
            if (this.inTextMode) {
                Log.w("PdfBox-Android", "Modifying the current transformation matrix is not allowed within text objects.");
            }
            double[] dArr = new double[6];
            eyd3oxazgv.HISPj7KHQ7().getMatrix(dArr);
            for (int i = 0; i < 6; i++) {
                float f3 = (float) dArr[i];
                if (Float.isInfinite(f3) || Float.isNaN(f3)) {
                    throw new IllegalArgumentException(f3 + " is not a finite number");
                }
                int HISPj7KHQ7 = C7420DxDJysLV5r.HISPj7KHQ7(f3, this.formatDecimal.getMaximumFractionDigits(), this.formatBuffer);
                if (HISPj7KHQ7 == -1) {
                    this.output.write(this.formatDecimal.format((double) f3).getBytes(C7421HISPj7KHQ7.HISPj7KHQ7));
                } else {
                    this.output.write(this.formatBuffer, 0, HISPj7KHQ7);
                }
                this.output.write(32);
            }
            eyd3OXAZgV("cm");
            this.resources.HISPj7KHQ7(hISPj7KHQ7).OooOoOO(this.output);
            this.output.write(32);
            eyd3OXAZgV("Do");
            if (this.inTextMode) {
                Log.w("PdfBox-Android", "Restoring the graphics state is not allowed within text objects.");
            }
            if (!this.fontStack.isEmpty()) {
                this.fontStack.pop();
            }
            if (!this.strokingColorSpaceStack.isEmpty()) {
                this.strokingColorSpaceStack.pop();
            }
            if (!this.nonStrokingColorSpaceStack.isEmpty()) {
                this.nonStrokingColorSpaceStack.pop();
            }
            eyd3OXAZgV("Q");
            return;
        }
        throw new IllegalStateException("Error: drawImage is not allowed within a text block.");
    }

    public final void close() {
        if (this.inTextMode) {
            Log.w("PdfBox-Android", "You did not call endText(), some viewers won't display your text");
        }
        OutputStream outputStream = this.output;
        if (outputStream != null) {
            outputStream.close();
            this.output = null;
        }
    }

    public final void eyd3OXAZgV(String str) {
        this.output.write(str.getBytes(C7421HISPj7KHQ7.HISPj7KHQ7));
        this.output.write(10);
    }
}
