# Resume Mentor 输出说明

[English](#advanced-usage)

## 使用诊断报告

每份回复先给出一项优先建议，附上选择原因、第一步和完成条件。接着按经历列出已有证据和待确认事项。补充材料时，可指出对应的项目或记录编号，并补上个人行动、选择依据或验收结果，再提交更新后的简历。

## 读取简历 JSON

末尾的结构化数据符合 [v1 JSON Schema](../skills/resume-java-mentor/references/resume-v1.schema.json)。[完整示例](../skills/resume-java-mentor/assets/demos/sample-resume.v1.json)包含工作、项目、技能和教育记录。用项目等记录的 `id` 将诊断与解析数据对应，用 `source_ref` 回查原文。

- `complete` 表示已提供的材料均可读且无已知截断。未知字段仍可能为 `null`。
- `partial` 表示只覆盖可读的部分。查看 `parse_notes` 了解原因。
- `unavailable` 表示完全无可读内容。可以粘贴获准分享的脱敏简历文本后重新诊断。

## Advanced usage

The reply opens with one recommendation, its reason, a first step, and completion criteria. The assessment then lists evidence and open questions by experience. To request a new assessment with more evidence, provide the updated résumé and identify the relevant project or record ID.

The final JSON block follows the [v1 JSON Schema](../skills/resume-java-mentor/references/resume-v1.schema.json). The [complete example](../skills/resume-java-mentor/assets/demos/sample-resume.v1.json) includes work, project, skill, and education records. Use `id` to match assessment findings to parsed records and `source_ref` to find the relevant part of the résumé.

A `complete` response covers all supplied material with no known truncation. Missing fields can still be `null`. For `partial` and `unavailable` responses, `parse_notes` explains the read limitation. If the attachment is unreadable, paste authorized redacted text to request a new assessment.
