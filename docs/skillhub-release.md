# SkillHub 提交资料

## v0.3.0 候选版

沿用候选 slug `studyllm-resume-java-mentor`。摘要聚焦整份 Java 后端简历、结构化数据和快速诊断。

```sh
python scripts/stage_skillhub.py dist/v0.3.0
```

暂存后核对两个版本字段、MIT 许可证、[简历 Schema](../skills/resume-java-mentor/references/resume-v1.schema.json)、[虚构简历](../skills/resume-java-mentor/assets/demos/sample-resume.md)和[完整 JSON](../skills/resume-java-mentor/assets/demos/sample-resume.v1.json)。平台预检和提交状态见[发布清单](../RELEASE_CHECKLIST.md)。

## v0.2.0 候选版

候选 slug 沿用 `studyllm-resume-java-mentor`。上架摘要描述从 Java 简历、项目代码或成长困惑发现可验证的工程实践机会，安装包内提供零材料演示。

```sh
python scripts/stage_skillhub.py dist/v0.2.0
```

预检前核对 `SKILL.md` 的两个版本字段、完整 `references/`、`assets/demos/crud-developer.md` 与许可证。单独安装暂存包后验证 Demo，再按发布时的官方规范运行 CLI 预检。平台实际 slug、维护者提交权限及审核状态分别核对。[发布检查清单](../RELEASE_CHECKLIST.md)

2026-12-06 用 SkillHub CLI `2026.8.5` 对最终本地候选包运行 `--dry-run`，`studyllm-resume-java-mentor@0.2.0` 预检通过。实际平台提交与审核待发布验收。

## v0.1.0 历史记录

本清单按腾讯 SkillHub（`skillhub.cn`）在 2026-12-05 提供的 CLI 发布说明准备。官方要求提交目录根部有合法的 `SKILL.md`，头部包含 `slug`、`version`、`displayName`。`slug` 为 2–128 字符的 kebab-case，版本使用 SemVer。建议同时填写摘要、描述、标签、许可证和主页。平台公开前还会审核。 [官方发布规范](https://skillhub.cn/ai/release.md) · [官方使用指南](https://skillhub.cn/tutorials)

| 上架信息 | 建议内容 |
| --- | --- |
| Slug | `studyllm-resume-java-mentor`（候选，提交前确认未占用） |
| Skill 名称 | `resume-java-mentor` |
| 展示名 | Resume Mentor · AI Java 工程师成长导师 |
| 版本 | `0.1.0` |
| 摘要 | 从真实 Java 后端经历出发，诊断工程成长瓶颈并制定一项可验证的实践任务。 |
| 口号 | 从发现简历问题，到提升真实技术能力。 |
| 标签 | `java`、`backend`、`career-development` |
| 许可证 | MIT |
| 主页 | [studyllm/resume-mentor](https://github.com/studyllm/resume-mentor)（预定仓库地址） |
| 首版说明 | 从一段脱敏 Java 后端经历识别有证据的工程成长机会，交付一项实践任务和证据复盘。 |

### 详情页文案

适合有真实 Java 后端项目经历、希望改进问题发现、分析与改善、技术价值总结与迁移能力的开发者。提供一段脱敏经历，获得一份证据约束下的诊断和一个可执行的工程任务。完成实践后可用原标准复盘。简历协同为可选操作，需要可用工具、成果及文案确认和明确授权。证据不足时可能给出“无法判断”。

演示材料采用三个[虚构体验案例](examples.md)。实测记录和适用边界见[发布检查清单](../RELEASE_CHECKLIST.md)。

### 本地生成与验证

在仓库根目录用 Python 3.10 或更新版本运行如下命令。指定一个未纳入源码管理的暂存目录，脚本会创建 `resume-java-mentor/` 并打印其绝对路径。也可以用 `--slug` 覆盖候选 slug。

```text
python scripts/stage_skillhub.py <暂存目录>
```

暂存目录包含上架版 `SKILL.md`、完整 `references/`、`assets/` 和 MIT `LICENSE`。上架版仅添加平台字段，保留原始 Skill 内容。仓库版本用作 Agent Skills 兼容格式的来源。启动发布前，对照两个版本、确认平台字段与文件清单。

在安装了当前官方 CLI 的受支持环境，按官方文档对打印出的目录运行本地预检。Windows 用户可按官方指南使用 WSL，以 WSL 可访问路径替换下列占位值。

```sh
skillhub publish <staged-skill-directory> --host https://api.skillhub.cn --dry-run
```

本次以 SkillHub CLI `2026.8.5` 本地验证候选 `studyllm-resume-java-mentor@0.1.0`，预检通过。候选 slug 的可用性、账户权限与审核结果仍需在平台确认。

### 获授权后的人工步骤

1. 按[发布检查清单](../RELEASE_CHECKLIST.md)完成正式评测并确认发布内容，选择最终未占用的 slug。
2. 由维护者完成 SkillHub 实名认证。选择官方网页发布，或使用本人 API key 登录 CLI。凭据仅保存在客户端或受控的凭据存储中。
3. 使用已确认的暂存目录提交，填写首版说明。记录版本、审核状态和返回的地址。审核通过后再检查公开页、源码链接和实际可下载的包。提交进入审核和正式上架是不同状态。
