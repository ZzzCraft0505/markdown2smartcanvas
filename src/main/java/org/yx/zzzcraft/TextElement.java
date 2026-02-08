package org.yx.zzzcraft;

import java.util.List;

/**
 * Text元素
 */
public class TextElement {
    private List<RichText> richTexts;
    private String blockColor;  // 可选

    public TextElement(List<RichText> richTexts) {
        this.richTexts = richTexts;
    }

    // Getters/Setters
    public List<RichText> getRichTexts() { return richTexts; }
    public String getBlockColor() { return blockColor; }
    public void setBlockColor(String blockColor) { this.blockColor = blockColor; }
}