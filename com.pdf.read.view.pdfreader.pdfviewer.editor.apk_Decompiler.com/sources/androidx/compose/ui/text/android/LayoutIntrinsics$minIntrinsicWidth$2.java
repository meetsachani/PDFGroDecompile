package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextPaint;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.PriorityQueue;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0o.C1308HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LayoutIntrinsics$minIntrinsicWidth$2 extends Lambda implements Function0<Float> {
    final /* synthetic */ CharSequence $charSequence;
    final /* synthetic */ TextPaint $textPaint;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutIntrinsics$minIntrinsicWidth$2(CharSequence charSequence, TextPaint textPaint) {
        super(0);
        this.$charSequence = charSequence;
        this.$textPaint = textPaint;
    }

    public final Float invoke() {
        CharSequence charSequence = this.$charSequence;
        TextPaint textPaint = this.$textPaint;
        C8255OooO0o0.OooOOO0(charSequence, "text");
        C8255OooO0o0.OooOOO0(textPaint, "paint");
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        lineInstance.setText(new C1308HISPj7KHQ7(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new C6937OooO0Oo(3));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        Iterator it2 = priorityQueue.iterator();
        float f = 0.0f;
        while (it2.hasNext()) {
            Pair pair2 = (Pair) it2.next();
            f = Math.max(f, Layout.getDesiredWidth(charSequence, ((Number) pair2.component1()).intValue(), ((Number) pair2.component2()).intValue(), textPaint));
        }
        return Float.valueOf(f);
    }
}
