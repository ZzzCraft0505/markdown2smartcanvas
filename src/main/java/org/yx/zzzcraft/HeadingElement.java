package org.yx.zzzcraft;

import java.util.List;

/**
 * Heading元素
 */
public class HeadingElement {
    private List<RichText> richTexts;
    private String level;  // LEVEL_1 到 LEVEL_6
    private String blockColor;  // 可选

    public HeadingElement(List<RichText> richTexts, String level) {
        this.richTexts = richTexts;
        this.level = level;
    }

    // Getters/Setters
    public List<RichText> getRichTexts() { return richTexts; }
    public String getLevel() { return level; }
    public String getBlockColor() { return blockColor; }
    public void setBlockColor(String blockColor) { this.blockColor = blockColor; }
}