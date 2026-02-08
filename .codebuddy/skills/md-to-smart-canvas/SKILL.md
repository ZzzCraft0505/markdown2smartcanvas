---
name: md-to-smart-canvas
description: This skill is used when converting Markdown documents to SmartCanvas JSON format. It handles parsing Markdown elements (headings, text, task lists, images, links) and mapping them to SmartCanvas element types (page, heading, text, task, image) with proper rich text formatting including bold, italic, strikethrough, and underline styles.
---

# Markdown to SmartCanvas Converter

## Overview

Convert Markdown documents into SmartCanvas JSON format, transforming Markdown elements into corresponding SmartCanvas elements with proper rich text formatting and structure.

## Supported Markdown Elements

### Headings (`#` to `######`)
- Map to SmartCanvas `heading` elements
- `level` mapped to `LEVEL_1` through `LEVEL_6`
- Text content extracted as rich text

### Text Paragraphs
- Map to SmartCanvas `text` elements
- Supported inline formatting:
  - `**bold**` and `__bold__` → `formats.bold = true`
  - `*italic*` and `_italic_` → `formats.italic = true`
  - `***bold italic***` → `formats.bold = true` and `formats.italic = true`
  - `~~strikethrough~~` → `formats.strike = true`
  - `<u>underline</u>` → `formats.underLine = true`
  - `[link text](url)` → `formats.textLink.linkUrl`

### Task Lists (`- [ ]` and `- [x]`)
- Map to SmartCanvas `task` elements
- Checkbox state preserved in task completion status
- Participants and reminder fields set to null by default

### Images (`![alt](url)`)
- Map to SmartCanvas `image` elements
- Default dimensions: width=640, height=360 (adjust as needed)

## Conversion Process

To convert Markdown to SmartCanvas:

1. Parse the Markdown document line by line or using a Markdown parser
2. For each element, determine the corresponding SmartCanvas element type
3. Extract content and apply formatting based on Markdown syntax
4. Build the elements array with proper structure
5. Wrap in final JSON with `elements` and `parentId` fields

## Line Ending Normalization

All line endings are normalized to `\n` during conversion to ensure consistent output regardless of input format (`\r\n`, `\r`, or `\n`).

## Output Format

```json
{
  "elements": [
    // Array of SmartCanvas elements
  ],
  "parentId": "parent-id"
}
```

## Resources

### references/smart_canvas_format.md
Complete reference for SmartCanvas JSON structure, including:
- Full JSON output example
- Markdown to SmartCanvas mapping rules
- Enum values for HeadingLevel, BackgroundColor, and Color
- Detailed field descriptions for all element types

Refer to this file when implementing specific element conversions or when clarification is needed about field requirements.

