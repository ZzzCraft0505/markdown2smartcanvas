package org.yx.zzzcraft;

/**
 * 富文本
 */
public class RichText {
    private String text;
    private Formats formats;

    public RichText(String text) {
        this.text = text;
    }

    public RichText(String text, Formats formats) {
        this.text = text;
        this.formats = formats;
    }

    // Getters/Setters
    public String getText() { return text; }
    public Formats getFormats() { return formats; }
    public void setFormats(Formats formats) { this.formats = formats; }
}