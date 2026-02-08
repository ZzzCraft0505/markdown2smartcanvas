# SmartCanvas 格式参考

## 输出JSON结构

```json
{
  "elements": [
    {
      "page": {
        "title": "页面标题",
        "pageIcon": "📄",
        "pageCover": "背景图片URL"
      }
    },
    {
      "heading": {
        "richTexts": [
          {
            "text": "标题文本",
            "formats": {
              "bold": false,
              "italic": false,
              "underLine": false,
              "strike": false,
              "textColor": "COLOR_DEFAULT",
              "backgroundColor": null
            }
          }
        ],
        "level": "LEVEL_1",
        "blockColor": "BG_COLOR_DEFAULT"
      }
    },
    {
      "text": {
        "richTexts": [
          {
            "text": "文本内容",
            "formats": {
              "bold": false,
              "italic": false,
              "underLine": false,
              "strike": false,
              "textColor": "COLOR_DEFAULT",
              "backgroundColor": null,
              "textLink": {
                "linkUrl": "https://example.com"
              }
            }
          }
        ],
        "blockColor": "BG_COLOR_DEFAULT"
      }
    },
    {
      "task": {
        "richTexts": [
          {
            "text": "任务内容",
            "formats": null
          }
        ],
        "participants": [
          {
            "mentionId": "mention-id",
            "name": "负责人名称",
            "userId": "user-id"
          }
        ],
        "reminder": {
          "creatorId": "creator-id",
          "dueTime": 1720072800,
          "reminderEnabled": true,
          "timeEnabled": true,
          "reminderTime": 1720072800
        }
      }
    },
    {
      "image": {
        "url": "图片URL",
        "width": 640,
        "height": 360
      }
    }
  ],
  "parentId": "parent-id"
}
```

## Markdown到SmartCanvas映射规则

### 标题 (# ## ### #### ##### ######)
- 映射到 `heading` 元素
- `level`: `LEVEL_1` 到 `LEVEL_6`
- 内容作为 `richTexts[0].text`

### 文本段落
- 映射到 `text` 元素
- 支持格式：
  - `**粗体**` → `bold: true`
  - `*斜体*` → `italic: true`
  - `~~删除线~~` → `strike: true`
  - `[链接文本](URL)` → `textLink.linkUrl`

### 任务列表 (- [ ] / - [x])
- 映射到 `task` 元素
- `[x]` 为已完成状态

### 图片 (![alt](url))
- 映射到 `image` 元素
- 需要设置合适的 width 和 height

## 枚举值

### HeadingLevel
- `LEVEL_1` 到 `LEVEL_6`

### BackgroundColor
- `BG_COLOR_DEFAULT` / `BG_COLOR_GREY` / `BG_COLOR_LIGHT_GREY` / `BG_COLOR_DARK` / `BG_COLOR_LIGHT_BLUE` / `BG_COLOR_BLUE` / `BG_COLOR_LIGHT_SKY_BLUE` / `BG_COLOR_SKY_BLUE` / `BG_COLOR_LIGHT_GREEN` / `BG_COLOR_GREEN` / `BG_COLOR_LIGHT_YELLOW` / `BG_COLOR_YELLOW` / `BG_COLOR_LIGHT_ORANGE` / `BG_COLOR_ORANGE` / `BG_COLOR_LIGHT_RED` / `BG_COLOR_RED` / `BG_COLOR_LIGHT_ROSE_RED` / `BG_COLOR_ROSE_RED` / `BG_COLOR_LIGHT_PURPLE` / `BG_COLOR_PURPLE`

### Color
- `COLOR_DEFAULT` / `COLOR_GREY` / `COLOR_BLUE` / `COLOR_SKY_BLUE` / `COLOR_GREEN` / `COLOR_YELLOW` / `COLOR_ORANGE` / `COLOR_RED` / `COLOR_ROSE_RED` / `COLOR_PURPLE`
