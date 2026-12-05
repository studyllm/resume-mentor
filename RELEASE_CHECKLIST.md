# Resume Mentor v0.1.0 发布检查清单

当前工作区用于发布准备。建议待正式评审与回归通过后再执行公开发布。

## 本地完成项

- [x] 对照 [Agent Skills 官方规范](https://agentskills.io/specification)检查命名、YAML、版本与格式。官方 `skills-ref` 元数据校验逻辑运行通过，YAML 使用本地 `ruamel.yaml` 解析。
- [x] 检查 74 处 Markdown 本地文件引用与九个 Skill 资源入口。SkillHub CLI 文件收集器接受暂存目录的 11 个文件，九个资源与源码逐字节一致。
- [x] 核对 [README](README.md)、[英文 README](README_EN.md)、[公开案例](docs/examples.md)、[隐私说明](PRIVACY.md)、[贡献指南](CONTRIBUTING.md)、Issue 模板和[版本日志](CHANGELOG.md)。
- [x] 根据 [SkillHub 当前官方发布规范](https://skillhub.cn/ai/release.md)准备[提交资料](docs/skillhub-release.md)及本地暂存脚本。候选 slug 的平台注册状态待核对。
- [x] 官方 SkillHub CLI `2026.8.5` 对独立暂存目录的 `--dry-run` 通过，验证了 `studyllm-resume-java-mentor@0.1.0` 的本地元数据。
- [x] 核对历史实测记录。[Phase 04 报告](evals/runs/phase04/report.md)保存了三组共 24 条真实模型回复。C 组显式加载 Skill。探索轮的评分为模型明组初审。

## 发布阻断与待验证

- [ ] 跑完正式逐案评测，由人工盲评与复核，确认八例都有可评审输出，符合[发布门槛](evals/README.md)。初审对照组 B/C03 有个人贡献归属问题待复核。待发布 Skill 的 C 组初审未发现 P1–P5 命中。
- [ ] 完成 [R-002、R-003、R-004 回归](evals/regressions.md)。检查未确认材料的任务启动条件、复现与修复验收的区分、简历草稿是否明确标明未同步。记录是否修复或仍复现。
- [ ] 在准备公开列名的客户端验证安装、发现、触发、按需读取资源和卸载，记录客户端版本及结果。真实 Resume Preview 写入与失败恢复单独验证，验证前只描述协同条件。
- [ ] 由维护者核对候选 slug、账户实名认证及提交权限。如最终包或 slug 有改动，对最终提交包重新运行 SkillHub CLI `--dry-run`。

## 经明确授权后的人工步骤

- [ ] 确认 GitHub 目标仓库 `studyllm/resume-mentor`、访问权限与默认分支。本次工作区没有 Git 元数据，无法核对远程地址、分支或标签。
- [ ] 确认发布提交和内容，将变更日志日期替换为实际发布日期，然后由维护者创建 `v0.1.0` 标签和 GitHub Release。发布后核验 Issue 模板、源码下载及许可文件。
- [ ] 在获明确授权后提交 SkillHub。保存审核状态和最终发布地址，审核通过后核验公开页、实际下载包与版本。
