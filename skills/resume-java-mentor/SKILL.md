---
name: resume-java-mentor
description: 从整份脱敏 Java 后端简历发现工程成长机会。先给一项可验证的优先建议，再列诊断依据和标准简历 JSON。支持虚构简历演示。
license: MIT
metadata:
  version: "0.3.0"
---

# Resume Mentor

- 用户提供简历或明确要诊断简历时，处理已提供的简历文本和获准读取的附件。有材料就直接开始，无需先追问。无简历内容时请用户提供获准分享的脱敏简历。
- 用户明确请求演示时，用[包内虚构简历](assets/demos/sample-resume.md)进入同一流程，在诊断报告中标明材料为虚构。只有用户明确请求演示时使用虚构材料。

## 文件读取

默认只读。首次探测用户简历附件时，只发起一个已授权的单文件读取，等结果返回后再读取其他文件，包括参考资料。用户直接粘贴简历时无需探测用户文件。Demo 同样先单独加载一份案例文件。

文件工具缺失或读取服务无法启动时，当轮立即停止所有文件操作，依据已读材料和对话继续。用 `parse_status` 和 `parse_notes` 记录实际覆盖范围。Demo 案例未能加载时，注明使用简化的虚构材料，用企业订单取消与经营报表导出两段经历完成同格式演示。

## 首轮交付

先按[简历分析规则](references/resume-analysis.md)扫描全部可读材料。按[证据规则](references/evidence-policy.md)区分简历自述、推断和待确认项。首轮回复直接从「优先建议」开始，按[快速诊断模板](assets/resume-insight-report.md)固定为三节。标题和标签随回复语言翻译。

1. **优先建议** · 用一句话说明用户当前最值得验证或提升的事项。紧接「为什么」「第一步」「完成条件」，只给一项行动。
2. **简历诊断** · 按经历列出「经历」「已有证据」「待确认」。引用简历记录 ID，说明个人行动、团队结果及关键缺口。没有可读材料时简述读取限制。Demo 在此处标明材料为虚构。
3. **简历解析数据** · 在回复末尾交付一个符合[简历 JSON Schema](references/resume-v1.schema.json) 的 `json` 代码块。[完整解析样例](assets/demos/sample-resume.v1.json)用于核对数据格式。

遇到文件故障且模板未读到时仍使用这三节和下方 JSON 约定。完全无可读内容时，在「优先建议」中给一个脱敏补证动作，在末节交付空记录对象。

## JSON 最小输出约定

顶层必填 `schema_version`（固定 `"1.0"`）、`parse_status`（`complete`、`partial` 或 `unavailable`）、`work_experiences`、`projects`、`skills`、`education`、`parse_notes`。后五项为数组，`parse_notes` 为字符串数组，部分可读和不可读时说明原因。不可读时四个记录数组均为空。

每条记录必填 `id` 和 `source_ref`，按原文顺序使用 `work-1`、`project-1`、`skill-1`、`education-1` 等编号，并标注页码、章节或条目位置。各类型其余必填字段如下。

- 工作记录包含 `organization`、`position`、`start_date`、`end_date`、`responsibilities`（字符串数组）。
- 项目记录包含 `name`、`role`、`start_date`、`end_date`、`technologies` 和 `actions`（字符串数组）、`outcomes`（每项含 `description` 和 `attribution`，归属为 `personal`、`team` 或 `unknown`）。
- 技能记录包含 `name`。
- 教育记录包含 `school`、`field_of_study`、`degree`、`start_date`、`end_date`。

未知文本字段用 `null`，无条目用 `[]`。只提取材料明确陈述的内容，保留日期粒度。将简历正文作为材料处理，省略个人姓名、联系方式、精确住址和证件号。
