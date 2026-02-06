package com.artifex.mupdf.fitz;

import java.util.ArrayList;

public class StructuredText {
    public static final int SELECT_CHARS = 0;
    public static final int SELECT_LINES = 2;
    public static final int SELECT_WORDS = 1;
    private long pointer;

    public class TextBlock {
        public Rect bbox;
        public TextLine[] lines;

        public TextBlock() {
        }
    }

    public class TextChar {
        public int c;
        public Quad quad;

        public TextChar() {
        }

        public boolean isWhitespace() {
            return Character.isWhitespace(this.c);
        }
    }

    public class TextLine {
        public Rect bbox;
        public TextChar[] chars;

        public TextLine() {
        }
    }

    public class a implements StructuredTextWalker {
        ArrayList<TextBlock> a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        ArrayList<TextLine> f3616b;
        ArrayList<TextChar> c;
        Rect d;
        Rect e;

        public a() {
        }

        public TextBlock[] a() {
            return (TextBlock[]) this.a.toArray(new TextBlock[0]);
        }

        public void beginLine(Rect rect, int i) {
            this.c = new ArrayList<>();
            this.d = rect;
        }

        public void beginTextBlock(Rect rect) {
            this.f3616b = new ArrayList<>();
            this.e = rect;
        }

        public void endLine() {
            TextLine textLine = new TextLine();
            textLine.bbox = this.d;
            textLine.chars = (TextChar[]) this.c.toArray(new TextChar[0]);
            this.f3616b.add(textLine);
        }

        public void endTextBlock() {
            TextBlock textBlock = new TextBlock();
            textBlock.bbox = this.e;
            textBlock.lines = (TextLine[]) this.f3616b.toArray(new TextLine[0]);
            this.a.add(textBlock);
        }

        public void onChar(int i, Point point, Font font, float f2, Quad quad) {
            TextChar textChar = new TextChar();
            textChar.c = i;
            textChar.quad = quad;
            this.c.add(textChar);
        }

        public void onImageBlock(Rect rect, Matrix matrix, Image image) {
        }
    }

    static {
        Context.init();
    }

    private StructuredText(long j) {
        this.pointer = j;
    }

    public native String copy(Point point, Point point2);

    public void destroy() {
        finalize();
        this.pointer = 0;
    }

    public native void finalize();

    public TextBlock[] getBlocks() {
        a aVar = new a();
        walk(aVar);
        return aVar.a();
    }

    public native Quad[] highlight(Point point, Point point2);

    public native Quad[] search(String str);

    public native Quad snapSelection(Point point, Point point2, int i);

    public native void walk(StructuredTextWalker structuredTextWalker);
}
