# SmartCanvas 基本概念

智能文档的基本结构为元素，暂时支持以下类型。

## Element 元素

| 元素名称 | 说明 |
| :--- | :--- |
| **page** | Page - 页面 |
| **text** | Text - 文本 |
| **heading** | Heading - 标题 |
| **task** | Task - 任务 |
| **image** | Image - 图片 |
| **file** | File - 附件 |

---

## Page 页面

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **title** | string | 页面标题（仅支持纯文本） |
| **pageIcon** | string | 图标 |
| **pageCover** | string | 背景图片 |

---

## Text 文本

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **richTexts** | json array (RichText) | 富文本内容 |
| **blockColor** | enum (BackgroundColor) | 背景颜色 |

---

## Heading 标题

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **richTexts** | json array (RichText) | 富文本内容 |
| **level** | enum (HeadingLevel) | 标题级别 **(必传)** |
| **blockColor** | enum (BackgroundColor) | 背景颜色 |

---

## Task 任务

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **richTexts** | json array (RichText) | 富文本内容 |
| **participants** | json array (Participant) | 任务 @ 提及列表 |
| **reminder** | json (Reminder) | 任务提醒组件 |

---

## Image 图片

*   **v1.9.0+** 版本支持

| 名称 | 类型 | 描述 | 备注 |
| :--- | :--- | :--- | :--- |
| **url** | string | 文档链接 | 入参从 `ImageId` 获取 |
| **width** | float | 宽度 | **必传** - 需设置合适值 |
| **height** | float | 高度 | **必传** - 需设置合适值 |

---

## File 附件

*   **v1.10.0+** 版本支持

| 名称 | 类型 | 描述 | 备注 |
| :--- | :--- | :--- | :--- |
| **type** | string | 附件类型 | **创建/修改** 时**不需要传**，查询时返回 |
| **name** | string | 附件名称 | **创建/修改** 时**不需要传**，查询时返回 |
| **size** | int32 | 附件大小 | **创建/修改** 时**不需要传**，查询时返回 |
| **objKey** | string | 附件加密信息 | **创建/修改** 时**需要设置**（从接口 `uploadAttachment` 获取），查询时**不返回** |

---

## RichText 富文本

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **text** | string | 文本内容 |
| **formats** | json (Formats) | 富文本格式 |

---

## BackgroundColor 背景颜色枚举

| 元素名称 | 说明 |
| :--- | :--- |
| **BG_COLOR_DEFAULT** | 默认颜色 |
| **BG_COLOR_GREY** | 灰色 |
| **BG_COLOR_LIGHT_GREY** | 浅灰色 |
| **BG_COLOR_DARK** | 深色 |
| **BG_COLOR_LIGHT_BLUE** | 浅蓝色 |
| **BG_COLOR_BLUE** | 蓝色 |
| **BG_COLOR_LIGHT_SKY_BLUE** | 浅天蓝色 |
| **BG_COLOR_SKY_BLUE** | 天蓝色 |
| **BG_COLOR_LIGHT_GREEN** | 浅绿色 |
| **BG_COLOR_GREEN** | 绿色 |
| **BG_COLOR_LIGHT_YELLOW** | 浅黄色 |
| **BG_COLOR_YELLOW** | 黄色 |
| **BG_COLOR_LIGHT_ORANGE** | 浅橙色 |
| **BG_COLOR_ORANGE** | 橙色 |
| **BG_COLOR_LIGHT_RED** | 浅红色 |
| **BG_COLOR_RED** | 红色 |
| **BG_COLOR_LIGHT_ROSE_RED** | 浅玫瑰红 |
| **BG_COLOR_ROSE_RED** | 玫瑰红 |
| **BG_COLOR_LIGHT_PURPLE** | 浅紫色 |
| **BG_COLOR_PURPLE** | 紫色 |

---

## Color 文本颜色枚举

| 元素名称 | 说明 |
| :--- | :--- |
| **COLOR_DEFAULT** | 默认颜色 |
| **COLOR_GREY** | 灰色 |
| **COLOR_BLUE** | 蓝色 |
| **COLOR_SKY_BLUE** | 天蓝色 |
| **COLOR_GREEN** | 绿色 |
| **COLOR_YELLOW** | 黄色 |
| **COLOR_ORANGE** | 橙色 |
| **COLOR_RED** | 红色 |
| **COLOR_ROSE_RED** | 玫瑰红 |
| **COLOR_PURPLE** | 紫色 |

---

## Formats 格式

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **bold** | bool | 粗体 |
| **italic** | bool | 斜体 |
| **underLine** | bool | 下划线 |
| **strike** | bool | 删除线 |
| **textColor** | enum (Color) | 文本颜色 |
| **backgroundColor** | enum (BackgroundColor) | 背景颜色 |
| **textLink** | json (TextLink) | 链接格式 |

---

## TextLink 文本链接

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **linkUrl** | string | 链接 URL |

---

## HeadingLevel 标题级别枚举

| 元素名称 | 说明 |
| :--- | :--- |
| **LEVEL_1** | 1级标题 |
| **LEVEL_2** | 2级标题 |
| **LEVEL_3** | 3级标题 |
| **LEVEL_4** | 4级标题 |
| **LEVEL_5** | 5级标题 |
| **LEVEL_6** | 6级标题 |

---

## Participant 任务参与者

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **mentionId** | string | 提及 ID |
| **name** | string | 负责人名称（以 `userId` 对应名称为准） |
| **userId** | string | 负责人 ID |

---

## Reminder 任务提醒

| 名称 | 类型 | 描述 |
| :--- | :--- | :--- |
| **creatorId** | string | 创建者 ID |
| **dueTime** | string | 提醒时间（精确到毫秒，例如：`1720072890000`） |
| **reminderEnabled** | bool | 是否开启提前提醒 |
| **reminderTime** | int64 | 提前提醒时间间隔（可选值：`0`, `5`, `15`, `30`, `60`, `60 * 24`） |
| **timeEnabled** | bool | 是否开启提醒 |

---
*文档更新时间：2025-03-14*