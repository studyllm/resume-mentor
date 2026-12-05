# 贡献指南

欢迎贡献有证据的 Java 后端诊断案例、清晰的任务验收方式、回归用例和文档修正。先阅读[产品范围](docs/product-scope.md)与[隐私说明](PRIVACY.md)。

1. 选择仓库 Issue 模板，写下预期行为、实际结果和一个最小可复现输入。无法公开的材料请替换为虚构用例。注明运行方式、Skill 版本及案例来源。
2. 将改动限定在一个问题。更改诊断规则时说明依据、可接受的反证、适用范围和停止条件。新增实践任务时说明权限、取舍、验收和证据。
3. 检查 `SKILL.md` 的 YAML 元数据以及 `references/`、`assets/` 文件链接。行为改动可用[公开案例](docs/examples.md)复现，在 PR 中区分静态检查、实际模型输出和人工推演。维护者的评测原始材料和回归记录保留在本地 `evals/`。
4. 提交 PR 时提供简短摘要、复现方式、实际测试结果、尚未验证的事项和对应回归编号。贡献应可按项目的 [MIT 许可证](LICENSE)分发。使用第三方材料时注明许可和出处。

Issue 模板存放在 `.github/ISSUE_TEMPLATE/`。提交公开 Issue 前检查文本、截图及附件是否包含敏感内容。 [GitHub Issue 模板文档](https://docs.github.com/en/communities/using-templates-to-encourage-useful-issues-and-pull-requests/configuring-issue-templates-for-your-repository)
