<h1 align="center">↗<br>Resume Mentor</h1>

<p align="center"><strong>你的 AI Java 工程师成长导师</strong></p>

<p align="center">
  <a href="https://agentskills.io/specification">Agent Skills</a> ·
  Java ·
  <a href="LICENSE">MIT License</a> ·
  <a href="CHANGELOG.md">v0.2.0 候选版</a>
</p>

---

<h3 align="center">从发现简历问题，到提升真实技术能力。</h3>

<p align="center">帮助长期从事普通业务开发的 Java 程序员发现成长瓶颈，利用现有项目积累真实工程能力。</p>

<table align="center" width="100%">
  <tbody>
    <tr>
      <td align="center" width="33%">⌕<br><strong>发现瓶颈</strong></td>
      <td align="center" width="34%">⚒︎<br><strong>指导实践</strong></td>
      <td align="center" width="33%">✓<br><strong>验证成长</strong></td>
    </tr>
  </tbody>
</table>

<p align="center">
  <a href="#快速体验">快速体验</a> ·
  <a href="#实际诊断长什么样">诊断示例</a> ·
  <a href="#客户端兼容性与安装">安装指南</a> ·
  <a href="README_EN.md">English</a>
</p>

## 实际诊断长什么样

在一轮使用虚构订单案例的实际模型测试中，Resume Mentor 首轮就从日常业务找出了四条成长方向。

| 日常工作 | 可验证的成长机会 |
| --- | --- |
| 订单取消 | 用成功与故障样本核对订单和库存状态的一致性 |
| Excel 导出 | 比较全量与分批读取的耗时、内存和输出 |
| 多条件查询 | 查看不同筛选组合的执行计划和扫描量 |
| 每日统计 | 固定业务日边界，核对重复执行和失败恢复 |

模型推荐先做订单取消的验收练习，明确失败时的状态约定，再核对失败路径和正常路径的结果。这是候选版在提供 Skill 快照与虚构材料的会话中的实际输出归纳。[更多实测示例](docs/examples.md)

## 快速体验

安装 Skill 后，任选一种方式开始。第一次使用可以直接输入一句话。

| 方式 | 输入 |
| --- | --- |
| 零材料演示 | 「演示一下 Resume Mentor 能做什么。」 |
| 分析简历 | 上传获准分享的脱敏简历，输入「根据我的简历，帮我找出下一步最值得提升的工程能力」。也可先用[示例简历](examples/resumes/sample-java-resume.md)。 |
| 分析 Java 项目 | 在能读取工作区的客户端打开项目，输入「分析当前 Java 项目，找出三个最值得提升我工程能力的实践机会」。也可用[示例项目](examples/java-crud-demo/README.md)。 |

如果已打开本仓库，可以先让客户端读取 `skills/resume-java-mentor/SKILL.md`。分析项目默认仅限获准的文件读取。[首次体验指南](docs/first-experience.md) · [深度诊断和复盘](docs/advanced-usage.md)

## 客户端兼容性与安装

| 客户端 | 手动加载实测 | 自动发现实测 | 项目级安装入口 |
| --- | --- | --- | --- |
| Codex CLI | 显式调用已生成诊断 | 隔离项目已验证可发现 | `.agents/skills/` · [官方文档](https://learn.chatgpt.com/docs/build-skills) |
| Claude Code `2.1.196`（Windows） | 诊断待验证，复测时未登录 | 已验证安装后可发现、移除后消失 | `.claude/skills/` · [官方文档](https://code.claude.com/docs/en/skills) |
| Cursor | 待验证 | 待验证 | [官方 Agent Skills 说明](https://cursor.com/changelog/2-4) |
| OpenCode | 待验证 | 待验证 | `.opencode/skills/` · [官方文档](https://opencode.ai/docs/skills/) |

Codex CLI 在本次 Windows 试跑中无法启动本地文件工具，可以在对话中保存和接续 Markdown 摘要。 [文件故障时如何继续](docs/growth-journal.md#文件工具无法启动时)

**安装**　把整个 `skills/resume-java-mentor/` 复制到客户端的项目级安装目录，保留 `SKILL.md`、`references/` 和 `assets/`。从目标项目打开客户端。Claude Code 输入 `/resume-java-mentor`，Codex 选择 `$resume-java-mentor`。刷新或重开会话后仍找不到时，可尝试快速体验中的文件读取方式。

**卸载**　移除客户端安装位置的 `resume-java-mentor` 目录副本，再刷新技能列表。已有对话、报告和简历内容通过各自产品管理。

Claude Code 的本地检查覆盖了复制、命令发现和移除。登录后的首次诊断和自动触发仍待验证。SkillHub CLI `2026.8.5` 的 v0.2.0 候选包本地预检已通过，用户侧安装待验证。[SkillHub 预检记录](docs/skillhub-release.md)

## 工作流程

Skill 会按用户意图选择演示、即时洞察、深度诊断或实践复盘。首次体验先给成长方向、依据和一项验证动作。深入时聚焦一段经历，按工程问题发现、分析与改善、技术价值总结与迁移三项能力核对个人行为和结果。[诊断标准](skills/resume-java-mentor/references/competency-model.md) · [本地成长档案](docs/growth-journal.md)

## Resume Engineering 生态协同

- **Resume Mentor** 帮你找到成长机会、做工程实践、复盘并总结真实贡献。
- **Resume Preview** 帮你把确认过的贡献整理为结构化简历，在浏览器中实时预览并导出。 [Resume Preview GitHub](https://github.com/studyllm/resume-preview)

Resume Mentor 可独立使用，也能在对话中交付简历草稿。自动同步需要实际可用的 Resume Preview 工具、已确认的成果与文案，以及你对指定简历条目的明确授权。真实写入与失败恢复待验证。

## 适用范围、隐私与局限

即时洞察可浏览整份简历及获准读取的 Java 项目。深度诊断聚焦一段真实经历，结合用户目标和本人行为选择实践。长期的个人级诊断需要不同事件中的可比证据。简历缺项、年限和缺少高并发或分布式经验不能单独支持能力判断。材料不足时允许给出“无法判断”。请只分享有权使用的脱敏材料。数据传输和保留取决于客户端和模型服务。 [产品范围](docs/product-scope.md) · [隐私说明](PRIVACY.md)

## 评测与项目状态

`v0.2.0` 为发布候选版。已完成 15 个虚构场景的 A/B/C/D 文本对照、候选版复跑和十二条旧用例的回复初审。候选版可以从文本材料给出有依据的首轮建议及验证动作。Windows Codex CLI 原生文件加载、公开渠道安装和真实用户盲评仍待完成。原始输出保存在维护者的本地 `evals/` 目录。[评测摘要与用例](docs/evaluation/phase05.md) · [发布清单](RELEASE_CHECKLIST.md) · [变更日志](CHANGELOG.md)

## 一起探索工程师成长

欢迎长期做 Java 业务开发的同学，带一段脱敏经历试用。可以只反馈首次体验，也可以选做一项工程练习，带着结果和遇到的障碍回来复盘。报名时只需表达意愿，项目材料留在私有工作区。 [试点参与方式](docs/growth-outcomes-pilot.md#如何参与)

仓库启用 Issues 后，可在 [GitHub Issues](https://github.com/studyllm/resume-mentor/issues/new/choose)提交诊断反馈或申请参与案例试用。可先用[问题报告](.github/ISSUE_TEMPLATE/01-bug.md)或[改善建议](.github/ISSUE_TEMPLATE/02-improvement.md)整理复现步骤。公开材料请使用虚构或获准公开的脱敏信息。 [贡献指南](CONTRIBUTING.md)
