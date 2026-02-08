package org.yx.zzzcraft;

/**
 * Image元素
 */
public class ImageElement {
    private String url;
    private float width;
    private float height;

    public ImageElement(String url, float width, float height) {
        this.url = url;
        this.width = width;
        this.height = height;
    }

    // Getters
    public String getUrl() { return url; }
    public float getWidth() { return width; }
    public float getHeight() { return height; }
}
