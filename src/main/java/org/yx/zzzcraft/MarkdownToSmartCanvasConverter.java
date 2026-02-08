package org.yx.zzzcraft;

import java.util.*;
import java.util.regex.*;
import java.util.stream.*;

public class MarkdownToSmartCanvasConverter {

    /**
     * 转换Markdown文本为SmartCanvas元素
     */
    public ConversionResult convert(String markdown) {
        ConversionResult result = new ConversionResult();
        // 统一换行符为 \n
        String normalizedMarkdown = markdown.replace("\r\n", "\n").replace('\r', '\n');
        String[] lines = normalizedMarkdown.split("\n");

        int i = 0;
        while (i < lines.length) {
            String line = lines[i];

            // 跳过空行
//            if (line.trim().isEmpty()) {
//                i++;
//                continue;
//            }

            // 标题 (# ## ### 等)
            if (line.startsWith("#")) {
                SmartCanvasElement element = parseHeading(line);
                if (element != null) {
                    result.addElement(element);
                }
                i++;
            }
            // 任务列表
            else if (line.trim().matches("^-\\s+\\[[ x]\\]\\s+.*")) {
                List<String> items = new ArrayList<>();
                List<Boolean> checked = new ArrayList<>();
                while (i < lines.length && lines[i].trim().matches("^-\\s+\\[[ x]\\]\\s+.*")) {
                    String trimmed = lines[i].trim();
                    items.add(trimmed.replaceFirst("^-\\s+\\[[ x]\\]\\s+", ""));
                    checked.add(trimmed.matches("^-\\s+\\[x\\]\\s+.*"));
                    i++;
                }
                for (int j = 0; j < items.size(); j++) {
                    result.addElement(parseTask(items.get(j), checked.get(j)));
                }
            }
            // 无序列表
            else if (line.trim().matches("^[-*+]\\s+.*")) {
                List<String> items = new ArrayList<>();
                while (i < lines.length && lines[i].trim().matches("^[-*+]\\s+.*")) {
                    items.add(lines[i].trim().substring(2));
                    i++;
                }
                result.addElement(parseUnorderedList(items));
                result.addWarning("列表转换为普通文本");
            }
            // 有序列表
            else if (line.trim().matches("^\\d+\\.\\s+.*")) {
                List<String> items = new ArrayList<>();
                int num = 1;
                while (i < lines.length && lines[i].trim().matches("^\\d+\\.\\s+.*")) {
                    items.add(lines[i].trim().replaceFirst("^\\d+\\.\\s+", ""));
                    i++;
                }
                result.addElement(parseOrderedList(items));
                result.addWarning("列表转换为普通文本");
            }
            // 代码块
            else if (line.trim().startsWith("```")) {
                StringBuilder code = new StringBuilder();
                i++;
                while (i < lines.length && !lines[i].trim().startsWith("```")) {
                    code.append(lines[i]).append("\n");
                    i++;
                }
                result.addElement(parseCodeBlock(code.toString()));
                result.addWarning("代码块转换为普通文本");
                i++;
            }
            // 引用
            else if (line.trim().startsWith(">")) {
                StringBuilder quote = new StringBuilder();
                while (i < lines.length && lines[i].trim().startsWith(">")) {
                    quote.append(lines[i].trim().substring(1).trim()).append(" ");
                    i++;
                }
                result.addElement(parseBlockquote(quote.toString().trim()));
                result.addWarning("引用块转换为普通文本");
            }
            // 分隔线 (忽略)
            else if (line.trim().matches("^(---|\\*\\*\\*|___)$")) {
                result.addWarning("分隔线已忽略");
                i++;
            }
            // 图片
            else if (line.contains("![") && line.contains("](")) {
                result.addElement(parseImage(line));
                result.addWarning("图片转换为普通文本");
                i++;
            }
            // 普通段落
            else {
                result.addElement(parseParagraph(line));
                i++;
            }
        }

        return result;
    }

    /**
     * 解析标题
     */
    private SmartCanvasElement parseHeading(String line) {
        int level = 0;
        while (level < line.length() && line.charAt(level) == '#') {
            level++;
        }

        if (level > 6) {
            level = 6;
        }

        String text = line.substring(level).trim();
        List<RichText> richTexts = parseRichTexts(text);

        String levelEnum = "LEVEL_" + level;
        HeadingElement heading = new HeadingElement(richTexts, levelEnum);

        return new SmartCanvasElement("heading", heading);
    }

    /**
     * 解析任务
     */
    private SmartCanvasElement parseTask(String text, boolean checked) {
        List<RichText> richTexts = parseRichTexts(text);
        TaskElement taskElement = new TaskElement(richTexts);

        return new SmartCanvasElement("task", taskElement);
    }

    /**
     * 解析无序列表（转为text）
     */
    private SmartCanvasElement parseUnorderedList(List<String> items) {
        String combined = items.stream()
                .map(item -> "• " + item)
                .collect(Collectors.joining("\n"));

        List<RichText> richTexts = parseRichTexts(combined);
        TextElement text = new TextElement(richTexts);

        return new SmartCanvasElement("text", text);
    }

    /**
     * 解析有序列表（转为text）
     */
    private SmartCanvasElement parseOrderedList(List<String> items) {
        StringBuilder combined = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            combined.append((i + 1)).append(". ").append(items.get(i));
            if (i < items.size() - 1) {
                combined.append("\n");
            }
        }

        List<RichText> richTexts = parseRichTexts(combined.toString());
        TextElement text = new TextElement(richTexts);

        return new SmartCanvasElement("text", text);
    }

    /**
     * 解析代码块（转为text）
     */
    private SmartCanvasElement parseCodeBlock(String code) {
        List<RichText> richTexts = Arrays.asList(new RichText(code));
        TextElement text = new TextElement(richTexts);

        return new SmartCanvasElement("text", text);
    }

    /**
     * 解析引用块（转为text）
     */
    private SmartCanvasElement parseBlockquote(String content) {
        List<RichText> richTexts = parseRichTexts(content);
        TextElement text = new TextElement(richTexts);

        return new SmartCanvasElement("text", text);
    }

    /**
     * 解析图片
     */
    private SmartCanvasElement parseImage(String line) {
        Pattern pattern = Pattern.compile("!\\[([^\\]]*)\\]\\(([^\\)]+)\\)");
        Matcher matcher = pattern.matcher(line);

        if (matcher.find()) {
            String url = matcher.group(2);
            // 使用默认尺寸
            ImageElement imageElement = new ImageElement(url, 640, 360);
            return new SmartCanvasElement("image", imageElement);
        }

        // 如果解析失败，返回普通文本
        List<RichText> richTexts = Arrays.asList(new RichText(line));
        TextElement textElement = new TextElement(richTexts);
        return new SmartCanvasElement("text", textElement);
    }

    /**
     * 解析普通段落
     */
    private SmartCanvasElement parseParagraph(String line) {
        List<RichText> richTexts = parseRichTexts(line);
        TextElement text = new TextElement(richTexts);

        return new SmartCanvasElement("text", text);
    }

    /**
     * 解析富文本（处理粗体、斜体、删除线、链接）
     */
    private List<RichText> parseRichTexts(String text) {
        List<RichText> richTexts = new ArrayList<>();

        // 检测是否包含任何格式
        boolean hasBold = text.contains("**") || text.contains("__");
        boolean hasItalic = text.contains("*") || text.contains("_");
        boolean hasStrike = text.contains("~~");
        boolean hasLink = text.contains("[") && text.contains("](");
        boolean hasUnderline = text.contains("<u>");

        if (!hasBold && !hasItalic && !hasStrike && !hasLink && !hasUnderline) {
            // 纯文本，无格式
            richTexts.add(new RichText(text));
        } else {
            // 包含格式，需要解析
            richTexts.addAll(parseFormattedText(text));
        }

        return richTexts;
    }

    /**
     * 解析包含格式的文本，拆分为多个RichText片段
     */
    private List<RichText> parseFormattedText(String text) {
        List<RichText> richTexts = new ArrayList<>();

        // 删除线 ~~text~~
        Pattern strikePattern = Pattern.compile("~~(.+?)~~");
        Matcher strikeMatcher = strikePattern.matcher(text);

        int lastEnd = 0;
        while (strikeMatcher.find()) {
            // 前面的普通文本
            if (strikeMatcher.start() > lastEnd) {
                String plainText = text.substring(lastEnd, strikeMatcher.start());
                parseUnderlineAndNested(plainText, richTexts);
            }

            // 删除线文本
            String strikeText = strikeMatcher.group(1);
            Formats formats = new Formats();
            formats.setStrike(true);
            richTexts.add(new RichText(strikeText, formats));

            lastEnd = strikeMatcher.end();
        }

        // 剩余文本
        if (lastEnd < text.length()) {
            parseUnderlineAndNested(text.substring(lastEnd), richTexts);
        }

        // 如果没有匹配到任何格式，返回原文本
        if (richTexts.isEmpty()) {
            parseUnderlineAndNested(text, richTexts);
        }

        return richTexts;
    }

    /**
     * 解析下划线和嵌套格式
     */
    private void parseUnderlineAndNested(String text, List<RichText> richTexts) {
        // 下划线 <u>text</u>
        Pattern underlinePattern = Pattern.compile("<u>(.+?)</u>");
        Matcher underlineMatcher = underlinePattern.matcher(text);

        int lastEnd = 0;
        while (underlineMatcher.find()) {
            // 前面的普通文本
            if (underlineMatcher.start() > lastEnd) {
                String plainText = text.substring(lastEnd, underlineMatcher.start());
                parseNestedFormats(plainText, richTexts);
            }

            // 下划线文本
            String underlineText = underlineMatcher.group(1);
            Formats formats = new Formats();
            formats.setUnderLine(true);
            richTexts.add(new RichText(underlineText, formats));

            lastEnd = underlineMatcher.end();
        }

        // 剩余文本
        if (lastEnd < text.length()) {
            parseNestedFormats(text.substring(lastEnd), richTexts);
        }

        // 如果没有匹配到任何格式
        if (richTexts.isEmpty()) {
            parseNestedFormats(text, richTexts);
        }
    }

    /**
     * 解析嵌套格式（粗体、斜体、链接）
     */
    private void parseNestedFormats(String text, List<RichText> richTexts) {
        // 链接 [text](url)
        Pattern linkPattern = Pattern.compile("\\[([^\\]]+)\\]\\(([^\\)]+)\\)");
        Matcher linkMatcher = linkPattern.matcher(text);

        int lastEnd = 0;
        while (linkMatcher.find()) {
            // 前面的文本（可能包含粗体或斜体）
            if (linkMatcher.start() > lastEnd) {
                String beforeText = text.substring(lastEnd, linkMatcher.start());
                parseBoldAndItalic(beforeText, richTexts);
            }

            // 链接文本
            String linkText = linkMatcher.group(1);
            String linkUrl = linkMatcher.group(2);
            Formats formats = new Formats();
            TextLink textLink = new TextLink();
            textLink.setLinkUrl(linkUrl);
            formats.setTextLink(textLink);
            richTexts.add(new RichText(linkText, formats));

            lastEnd = linkMatcher.end();
        }

        // 剩余文本
        if (lastEnd < text.length()) {
            parseBoldAndItalic(text.substring(lastEnd), richTexts);
        }

        // 如果没有匹配到任何格式
        if (richTexts.isEmpty() && !text.isEmpty()) {
            parseBoldAndItalic(text, richTexts);
        }
    }

    /**
     * 解析粗体和斜体
     */
    private void parseBoldAndItalic(String text, List<RichText> richTexts) {
        // 粗斜体 ***text***
        Pattern boldItalicPattern = Pattern.compile("\\*\\*\\*(.+?)\\*\\*\\*");
        Matcher boldItalicMatcher = boldItalicPattern.matcher(text);

        int lastEnd = 0;
        while (boldItalicMatcher.find()) {
            // 前面的文本（可能包含粗体或斜体）
            if (boldItalicMatcher.start() > lastEnd) {
                String beforeText = text.substring(lastEnd, boldItalicMatcher.start());
                parseBoldOrItalic(beforeText, richTexts);
            }

            // 粗斜体文本
            String boldItalicText = boldItalicMatcher.group(1);
            Formats formats = new Formats();
            formats.setBold(true);
            formats.setItalic(true);
            richTexts.add(new RichText(boldItalicText, formats));

            lastEnd = boldItalicMatcher.end();
        }

        // 剩余文本
        if (lastEnd < text.length()) {
            parseBoldOrItalic(text.substring(lastEnd), richTexts);
        }

        // 如果没有匹配到任何格式
        if (richTexts.isEmpty() && !text.isEmpty()) {
            parseBoldOrItalic(text, richTexts);
        }
    }

    /**
     * 解析粗体或斜体（非粗斜体）
     */
    private void parseBoldOrItalic(String text, List<RichText> richTexts) {
        // 粗体 **text** 或 __text__
        Pattern boldPattern = Pattern.compile("(\\*\\*|__)(.+?)\\1");
        Matcher boldMatcher = boldPattern.matcher(text);

        int lastEnd = 0;
        while (boldMatcher.find()) {
            // 前面的文本（可能包含斜体）
            if (boldMatcher.start() > lastEnd) {
                String beforeText = text.substring(lastEnd, boldMatcher.start());
                parseItalicOnly(beforeText, richTexts);
            }

            // 粗体文本
            String boldText = boldMatcher.group(2);
            Formats formats = new Formats();
            formats.setBold(true);
            richTexts.add(new RichText(boldText, formats));

            lastEnd = boldMatcher.end();
        }

        // 剩余文本
        if (lastEnd < text.length()) {
            parseItalicOnly(text.substring(lastEnd), richTexts);
        }

        // 如果没有匹配到任何格式
        if (richTexts.isEmpty() && !text.isEmpty()) {
            parseItalicOnly(text, richTexts);
        }
    }

    /**
     * 只解析斜体（非粗体的）
     */
    private void parseItalicOnly(String text, List<RichText> richTexts) {
        // 斜体 *text* 或 _text_ (排除 **text** 和 __text__ 的情况)
        Pattern italicPattern = Pattern.compile("(?<!\\*|_)(\\*|_)([^*_]+?)\\1(?!\\*|_)");
        Matcher italicMatcher = italicPattern.matcher(text);

        int lastEnd = 0;
        while (italicMatcher.find()) {
            // 前面的普通文本
            if (italicMatcher.start() > lastEnd) {
                String plainText = text.substring(lastEnd, italicMatcher.start());
                if (!plainText.isEmpty()) {
                    richTexts.add(new RichText(plainText));
                }
            }

            // 斜体文本
            String italicText = italicMatcher.group(2);
            Formats formats = new Formats();
            formats.setItalic(true);
            richTexts.add(new RichText(italicText, formats));

            lastEnd = italicMatcher.end();
        }

        // 剩余文本
        if (lastEnd < text.length()) {
            String remaining = text.substring(lastEnd);
            if (!remaining.isEmpty()) {
                richTexts.add(new RichText(remaining));
            }
        }

        // 如果没有匹配到任何格式
        if (richTexts.isEmpty() && !text.isEmpty()) {
            richTexts.add(new RichText(text));
        }
    }
}