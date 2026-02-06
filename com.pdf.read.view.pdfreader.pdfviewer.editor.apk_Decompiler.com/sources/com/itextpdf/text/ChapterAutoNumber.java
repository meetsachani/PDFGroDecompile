package com.itextpdf.text;

import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

public class ChapterAutoNumber extends Chapter {
    private static final long serialVersionUID = -9217457637987854167L;
    protected boolean numberSet = false;

    public ChapterAutoNumber(Paragraph paragraph) {
        super(paragraph, 0);
    }

    public Section addSection(String str) {
        if (!isAddedCompletely()) {
            return addSection(str, 2);
        }
        throw new IllegalStateException(C6665HISPj7KHQ7.Wja3o2vx62("this.largeelement.has.already.been.added.to.the.document", new Object[0]));
    }

    public int setAutomaticNumber(int i) {
        if (this.numberSet) {
            return i;
        }
        int i2 = i + 1;
        super.setChapterNumber(i2);
        this.numberSet = true;
        return i2;
    }

    public ChapterAutoNumber(String str) {
        super(str, 0);
    }

    public Section addSection(Paragraph paragraph) {
        if (!isAddedCompletely()) {
            return addSection(paragraph, 2);
        }
        throw new IllegalStateException(C6665HISPj7KHQ7.Wja3o2vx62("this.largeelement.has.already.been.added.to.the.document", new Object[0]));
    }
}
