package oOOO0O0O.o0000o0o;

import android.graphics.Rect;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import androidx.compose.ui.text.android.Wja3o2vx62;
import kotlin.Pair;
import oOOO0O0O.o0000oO0.C1326R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o0000o0o.OooO0OO  reason: case insensitive filesystem */
public abstract class C1311OooO0OO {
    private static final Pair<Integer, Integer> EmptyPair = new Pair<>(0, 0);

    public static final Pair HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        C1326R7N8DF4OVS[] r7n8df4ovsArr;
        if (!(wja3o2vx62.OooOOO() instanceof Spanned)) {
            r7n8df4ovsArr = new C1326R7N8DF4OVS[0];
        } else {
            r7n8df4ovsArr = (C1326R7N8DF4OVS[]) ((Spanned) wja3o2vx62.OooOOO()).getSpans(0, wja3o2vx62.OooOOO().length(), C1326R7N8DF4OVS.class);
            C8255OooO0o0.OooOO0o(r7n8df4ovsArr, "lineHeightStyleSpans");
            if (r7n8df4ovsArr.length == 0) {
                r7n8df4ovsArr = new C1326R7N8DF4OVS[0];
            }
        }
        int i = 0;
        int i2 = 0;
        for (C1326R7N8DF4OVS r7n8df4ovs : r7n8df4ovsArr) {
            if (r7n8df4ovs.HISPj7KHQ7() < 0) {
                i = Math.max(i, Math.abs(r7n8df4ovs.HISPj7KHQ7()));
            }
            if (r7n8df4ovs.Wja3o2vx62() < 0) {
                i2 = Math.max(i, Math.abs(r7n8df4ovs.Wja3o2vx62()));
            }
        }
        return (i == 0 && i2 == 0) ? EmptyPair : new Pair(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static final Pair Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62.eyd3OXAZgV() || wja3o2vx62.OooOOOO()) {
            return new Pair(0, 0);
        }
        TextPaint paint = wja3o2vx62.DxDJysLV5r().getPaint();
        CharSequence text = wja3o2vx62.DxDJysLV5r().getText();
        C8255OooO0o0.OooOO0o(paint, "paint");
        C8255OooO0o0.OooOO0o(text, "text");
        Rect OooOOO0 = C9591OooOO0o.OooOOO0(paint, text, wja3o2vx62.DxDJysLV5r().getLineStart(0), wja3o2vx62.DxDJysLV5r().getLineEnd(0));
        int lineAscent = wja3o2vx62.DxDJysLV5r().getLineAscent(0);
        int i = OooOOO0.top;
        int topPadding = i < lineAscent ? lineAscent - i : wja3o2vx62.DxDJysLV5r().getTopPadding();
        if (wja3o2vx62.SJowARcXwM() != 1) {
            int lineCount = wja3o2vx62.DxDJysLV5r().getLineCount() - 1;
            OooOOO0 = C9591OooOO0o.OooOOO0(paint, text, wja3o2vx62.DxDJysLV5r().getLineStart(lineCount), wja3o2vx62.DxDJysLV5r().getLineEnd(lineCount));
        }
        int lineDescent = wja3o2vx62.DxDJysLV5r().getLineDescent(wja3o2vx62.DxDJysLV5r().getLineCount() - 1);
        int i2 = OooOOO0.bottom;
        int bottomPadding = i2 > lineDescent ? i2 - lineDescent : wja3o2vx62.DxDJysLV5r().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? EmptyPair : new Pair(Integer.valueOf(topPadding), Integer.valueOf(bottomPadding));
    }

    public static final TextDirectionHeuristic eyd3OXAZgV(int i) {
        if (i == 0) {
            TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.LTR;
            C8255OooO0o0.OooOO0o(textDirectionHeuristic, "LTR");
            return textDirectionHeuristic;
        } else if (i == 1) {
            TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.RTL;
            C8255OooO0o0.OooOO0o(textDirectionHeuristic2, "RTL");
            return textDirectionHeuristic2;
        } else if (i == 2) {
            TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            C8255OooO0o0.OooOO0o(textDirectionHeuristic3, "FIRSTSTRONG_LTR");
            return textDirectionHeuristic3;
        } else if (i == 3) {
            TextDirectionHeuristic textDirectionHeuristic4 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
            C8255OooO0o0.OooOO0o(textDirectionHeuristic4, "FIRSTSTRONG_RTL");
            return textDirectionHeuristic4;
        } else if (i == 4) {
            TextDirectionHeuristic textDirectionHeuristic5 = TextDirectionHeuristics.ANYRTL_LTR;
            C8255OooO0o0.OooOO0o(textDirectionHeuristic5, "ANYRTL_LTR");
            return textDirectionHeuristic5;
        } else if (i != 5) {
            TextDirectionHeuristic textDirectionHeuristic6 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            C8255OooO0o0.OooOO0o(textDirectionHeuristic6, "FIRSTSTRONG_LTR");
            return textDirectionHeuristic6;
        } else {
            TextDirectionHeuristic textDirectionHeuristic7 = TextDirectionHeuristics.LOCALE;
            C8255OooO0o0.OooOO0o(textDirectionHeuristic7, "LOCALE");
            return textDirectionHeuristic7;
        }
    }
}
