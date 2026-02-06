package com.artifex.mupdfdemo;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;

class TextSelector {
    private final RectF mSelectBox;
    private final TextWord[][] mText;

    public TextSelector(TextWord[][] textWordArr, RectF rectF) {
        this.mText = textWordArr;
        this.mSelectBox = rectF;
    }

    public void select(TextProcessor textProcessor) {
        float f;
        float f2;
        float f3;
        if (this.mText != null && this.mSelectBox != null) {
            ArrayList arrayList = new ArrayList();
            for (TextWord[] textWordArr : this.mText) {
                TextWord textWord = textWordArr[0];
                float f4 = textWord.bottom;
                RectF rectF = this.mSelectBox;
                if (f4 > rectF.top && textWord.top < rectF.bottom) {
                    arrayList.add(textWordArr);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                TextWord[] textWordArr2 = (TextWord[]) it2.next();
                TextWord textWord2 = textWordArr2[0];
                float f5 = textWord2.top;
                RectF rectF2 = this.mSelectBox;
                boolean z = true;
                boolean z2 = f5 < rectF2.top;
                if (textWord2.bottom <= rectF2.bottom) {
                    z = false;
                }
                if (!z2 || !z) {
                    float f6 = Float.POSITIVE_INFINITY;
                    if (z2) {
                        f3 = rectF2.left;
                    } else {
                        f3 = Float.NEGATIVE_INFINITY;
                        if (z) {
                            f6 = rectF2.right;
                        }
                    }
                    float f7 = f3;
                    f = f6;
                    f2 = f7;
                } else {
                    f2 = Math.min(rectF2.left, rectF2.right);
                    RectF rectF3 = this.mSelectBox;
                    f = Math.max(rectF3.left, rectF3.right);
                }
                textProcessor.onStartLine();
                for (TextWord textWord3 : textWordArr2) {
                    if (textWord3.right > f2 && textWord3.left < f) {
                        textProcessor.onWord(textWord3);
                    }
                }
                textProcessor.onEndLine();
            }
        }
    }
}
