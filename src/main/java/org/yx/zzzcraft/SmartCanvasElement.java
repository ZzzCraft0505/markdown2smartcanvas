package org.yx.zzzcraft;

import java.util.Map;

/**
 * SmartCanvas元素包装器
 */
public class SmartCanvasElement {
    private Map<String, Object> element;  // 例如 {"text": TextElement} 或 {"heading": HeadingElement}

    public SmartCanvasElement(String type, Object elementObj) {
        this.element = new java.util.HashMap<>();
        this.element.put(type, elementObj);
    }

    // Getters
    public Map<String, Object> getElement() { return element; }
}