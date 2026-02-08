package org.yx.zzzcraft;

import java.util.ArrayList;
import java.util.List;

/**
 * 转换结果
 */
public class ConversionResult {
    private List<SmartCanvasElement> elements;
    private List<String> warnings;  // 不支持的元素警告
    private String parentId;  // 父节点ID

    public ConversionResult() {
        this.elements = new ArrayList<>();
        this.warnings = new ArrayList<>();
        this.parentId = "";
    }

    public void addElement(SmartCanvasElement element) {
        this.elements.add(element);
    }

    public void addWarning(String warning) {
        this.warnings.add(warning);
    }

    // Getters/Setters
    public List<SmartCanvasElement> getElements() { return elements; }
    public List<String> getWarnings() { return warnings; }
    public String getParentId() { return parentId; }
    public void setParentId(String parentId) { this.parentId = parentId; }
}