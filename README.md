<h1 align="center">Resume Mentor</h1>

<p align="center"><strong>从整份简历发现下一项值得练的 Java 工程能力</strong></p>

<p align="center"><a href="#快速体验">快速体验</a> · <a href="#安装">安装</a> · <a href="README_EN.md">English</a></p>

## 一次简历诊断长什么样

Resume Mentor 先给出一项可执行的建议，再展示简历依据，最后附上结构化数据。以下是虚构简历的输出示意。[虚构简历](skills/resume-java-mentor/assets/demos/sample-resume.md)

### 优先建议

先验证同一订单重复取消时，库存是否只恢复一次。

- **为什么** 取消接口需要同时更新订单和库存。现有材料只记录了正常取消和已发货订单无法取消。
- **第一步** 用一份获准的测试记录或合成样本，核对同一订单的两次取消请求。
- **完成条件** 记录两次请求前后的订单状态和库存变化，确认是否只恢复一次库存。

### 简历诊断

| 经历 | 已有证据 | 待确认 |
| --- | --- | --- |
| 订单系统 `project-1` | 本人实现取消接口并与库存同事确认恢复规则。测试同事验证了正常取消和已发货订单无法取消。 | 重复取消时的验收结果。 |
| 经营报表 `project-2` | 本人实现了 CSV 导出，并与运营核对三个样本的统计口径。 | 较大样本下的耗时和资源开销。 |

### 简历解析数据

下方仅节选部分字段。[完整 JSON](skills/resume-java-mentor/assets/demos/sample-resume.v1.json) · [JSON Schema](skills/resume-java-mentor/references/resume-v1.schema.json)

```json
{
  "schema_version": "1.0",
  "parse_status": "complete",
  "projects": [
    {"id": "project-1", "source_ref": "项目经历 / 企业订单系统", "name": "企业订单系统"},
    {"id": "project-2", "source_ref": "项目经历 / 经营报表", "name": "经营报表"}
  ]
}
```

## 快速体验

| 入口 | 怎么开始 |
| --- | --- |
| 诊断自己的简历 | 粘贴或上传获准分享的脱敏简历，输入「根据我的简历，找出下一步最值得提升的 Java 工程能力」。 |
| 试用 Demo | 输入「演示一下 Resume Mentor」。 |

报告中的记录编号可回查 JSON 和简历原文。附件读取失败时，Skill 会用已读内容继续。你也可以粘贴获准分享的脱敏文本。[首次体验](docs/first-experience.md) · [输出说明](docs/advanced-usage.md)

## 安装

把整个 `skills/resume-java-mentor/` 目录复制到支持 Agent Skills 的客户端安装位置，保留 `SKILL.md`、`references/` 和 `assets/`。在 Codex 的项目目录中可使用 `.agents/skills/`，然后选择 `$resume-java-mentor`。Claude Code 可使用 `.claude/skills/` 并输入 `/resume-java-mentor`。如果已打开本仓库，也可显式加载 [Skill 入口](skills/resume-java-mentor/SKILL.md)。移除安装副本并刷新技能列表即可卸载。

## 隐私与版本

请使用获准分享的脱敏材料。JSON 省略个人姓名、联系方式、精确住址和证件号。数据传输及保留由客户端和模型服务决定。[隐私说明](PRIVACY.md) · [产品范围](docs/product-scope.md)

`v0.3.0` 为本地候选版。历史评测记录标注了对应的 Skill 版本。[评测用例与记录](docs/evaluation/phase05.md) · [发布清单](RELEASE_CHECKLIST.md) · [变更日志](CHANGELOG.md)
