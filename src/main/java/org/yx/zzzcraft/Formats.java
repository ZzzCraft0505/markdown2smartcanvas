package org.yx.zzzcraft;

/**
 * 格式
 */
public class Formats {
    private Boolean bold;
    private Boolean italic;
    private Boolean underLine;
    private Boolean strike;
    private String textColor;  // COLOR_DEFAULT, COLOR_RED, etc.
    private String backgroundColor;  // BG_COLOR_DEFAULT, etc.
    private TextLink textLink;

    // Getters/Setters
    public Boolean getBold() { return bold; }
    public void setBold(Boolean bold) { this.bold = bold; }

    public Boolean getItalic() { return italic; }
    public void setItalic(Boolean italic) { this.italic = italic; }

    public Boolean getUnderLine() { return underLine; }
    public void setUnderLine(Boolean underLine) { this.underLine = underLine; }

    public Boolean getStrike() { return strike; }
    public void setStrike(Boolean strike) { this.strike = strike; }

    public String getTextColor() { return textColor; }
    public void setTextColor(String textColor) { this.textColor = textColor; }

    public String getBackgroundColor() { return backgroundColor; }
    public void setBackgroundColor(String backgroundColor) { this.backgroundColor = backgroundColor; }

    public TextLink getTextLink() { return textLink; }
    public void setTextLink(TextLink textLink) { this.textLink = textLink; }
}