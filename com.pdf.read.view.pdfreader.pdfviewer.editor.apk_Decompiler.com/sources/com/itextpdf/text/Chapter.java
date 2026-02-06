package com.itextpdf.text;

import java.util.ArrayList;

public class Chapter extends Section {
    private static final long serialVersionUID = 1791000695779357361L;

    public Chapter(int i) {
        super((Paragraph) null, 1);
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.numbers = arrayList;
        arrayList.add(Integer.valueOf(i));
        this.triggerNewPage = true;
    }

    public boolean isNestable() {
        return false;
    }

    public int type() {
        return 16;
    }

    public Chapter(Paragraph paragraph, int i) {
        super(paragraph, 1);
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.numbers = arrayList;
        arrayList.add(Integer.valueOf(i));
        this.triggerNewPage = true;
    }

    public Chapter(String str, int i) {
        this(new Paragraph(str), i);
    }
}
