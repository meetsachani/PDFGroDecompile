package com.itextpdf.text;

public enum Font$FontStyle {
    NORMAL("normal"),
    BOLD(TtmlNode.BOLD),
    ITALIC(TtmlNode.ITALIC),
    OBLIQUE("oblique"),
    UNDERLINE(TtmlNode.UNDERLINE),
    LINETHROUGH("line-through");
    
    private String code;

    private Font$FontStyle(String str) {
        this.code = str;
    }

    public String getValue() {
        return this.code;
    }
}
