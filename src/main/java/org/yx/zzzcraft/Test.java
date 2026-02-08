package org.yx.zzzcraft;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {
    public static void main(String[] args) throws Exception {
        String markdown = new String(Files.readAllBytes(Paths.get("src/main/resources/example2.txt")), "UTF-8");

        MarkdownToSmartCanvasConverter converter = new MarkdownToSmartCanvasConverter();
        ConversionResult result = converter.convert(markdown);

        // 构建符合SmartCanvas格式的输出
        List<Map<String, Object>> elementsList = new ArrayList<>();
        for (SmartCanvasElement elem : result.getElements()) {
            elementsList.add(elem.getElement());
        }

        Map<String, Object> output = new HashMap<>();
        output.put("elements", elementsList);
        output.put("parentId", "parent-id");

        String json = JSON.toJSONString(output, JSONWriter.Feature.PrettyFormat);
        System.out.println(json);
    }
}
