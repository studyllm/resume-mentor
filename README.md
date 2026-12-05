<h1 align="center">↗<br>Resume Mentor</h1>

<p align="center"><strong>你的 AI Java 工程师成长导师</strong></p>

<p align="center">
  <a href="https://agentskills.io/specification">Agent Skills</a> ·
  Java ·
  <a href="LICENSE">MIT License</a> ·
  <a href="CHANGELOG.md">v0.1.0</a>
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

## 做了几年 Java，下一步练什么？

**Resume Mentor 是 Resume Engineering 生态中的开源 AI Java 工程师成长导师。** 需求一项项交付，简历却仍是“负责接口开发”？

- 做过不少 CRUD 需求，却说不清哪些工作体现了工程能力。
- 学过缓存、并发和分布式，也想提高竞争力，但不知道哪些方法适合手头的业务。
- 缺少资深同事带你复盘，遇到成长瓶颈时，不知道下一步该练什么。

日常业务里就有值得深入的工程问题，例如订单状态怎样流转、两套账为什么对不上、查询改动节省了多少开销。Resume Mentor 带你从现有项目里选一个值得解决的问题，把业务规则、方案取舍和验证结果说清楚。

**从手头的项目开始，用更专业的方式把它做好。**

## Resume Mentor 能为你做什么

- **找成长瓶颈**　梳理一段真实经历，区分已经展现的能力、值得训练的环节和有待补充的证据。
- **找工程改善机会**　从日常业务中识别值得验证的正确性、性能或交付问题，先确认影响再选方向。
- **给一项实践任务**　结合你的职责、环境和权限，确定做什么、怎样验收、留什么证据。
- **复盘并沉淀价值**　用实际结果核对预期，说清个人贡献及可复用的条件，按需生成有据可查的简历表述。

## 实际诊断长什么样

**用户**　“我做了五年 Java，需求能独立完成，但感觉一直在重复做 CRUD。简历只写了‘负责订单模块开发’，我说不上来自己卡在哪里。”

**导师追问**　“订单模块里，有哪一次实际结果和业务预期不一致，而你亲自核查过？”

**用户补充**　一个订单只允许有一条待审批任务。他负责接口和验收，当时只测了正常提交。运营说页面卡顿时会再点一次，他确实看见同一订单在待办里出现两行，是否创建了两条任务还没查。现在可以在获准的测试环境重放请求、查看审批记录。

| 导师给出的判断 | 用户可以怎么做 |
| --- | --- |
| **成长方向**　现有材料指向一个具体的验收缺口：负责验收时，漏掉了重复提交场景。 | 把“一张订单只能有一条待审批任务”写成可核对的验收条件。 |
| **改善机会**　同一订单显示两行，可能是创建了两条任务，也可能是同一任务被重复展示。 | 用两张脱敏订单做对照：一张正常提交，一张重放两次，按任务 ID 核对实际创建记录。 |
| **怎样验收**　每张订单各有一条待审批任务才通过。 | 若重复提交产生两个任务 ID，记为规则未通过。若只有一个任务 ID 但界面仍显示两行，记录为显示异常。保留请求时序、任务 ID 和待办行数供复核。 |

一次说不清方向的成长困惑，落到了手头项目里一项能当天启动、能用证据复盘的练习。以上为虚构输入与真实模型回复的节选和归纳。 [查看两轮输入与原始回复](evals/runs/readme-demo.md)

<details>
<summary>另一个实际案例：核对“耗时下降约 30%”能不能写进简历</summary>

C06 中，用户只补了两条测试，查询是同事改的，周会图表比较了不同请求和不同时段。模型把提速幅度与归因列为待确认，建议用同一请求和脱敏数据做前后对照。当前有据可写的表述是“为 Java 列表查询补充两条测试用例”。 [查看 C06 完整回复](evals/runs/phase04/C.md#c06)

</details>

## 简历优化与工程成长

| | 普通简历润色的常见目标 | Resume Mentor 的设计目标 |
| --- | --- | --- |
| 回看过去 | 把已有经历写得更清楚。 | 理清工程判断、个人动作和实际效果，找出下一步值得练的地方。 |
| 下一步交付 | 一份可用的项目描述。 | 一项能在当前项目完成的练习和验收标准，复盘后再总结有证据的成果。 |

Skill 把追问、证据判断和复盘串成可重复的流程。换一段项目经历时，可以沿用同一套方法。 [三组模型对照评测](evals/runs/phase04/report.md)

## 快速体验

1. **获取项目。** 已经有本地目录就直接使用。仓库公开后的克隆命令如下。

   ```sh
   git clone https://github.com/studyllm/resume-mentor.git
   cd resume-mentor
   ```

2. **打开目录。** 用能读取工作区文件的 AI 客户端打开 `resume-mentor` 根目录。客户端验证状态见下节。
3. **选一种输入。** 只分享获准使用的脱敏材料。不了解的字段可以写「待确认」。

| 体验方式 | 什么时候用 |
| --- | --- |
| [一句话快速体验](#一句话快速体验) | 还没有整理材料，想先打开话题。 |
| [项目经历诊断](#项目经历诊断) | 手头有一段项目经历，想选一个工程实践方向。 |
| [从简历条目开始](#从简历条目开始) | 想了解一条简历经历体现了什么能力、还有什么值得练。 |

### 一句话快速体验

> 请读取 `skills/resume-java-mentor/SKILL.md`。我做了三年 Java，主要做企业系统的 CRUD，想知道下一步该练什么。先问我一个关键问题。

[从一句困惑到实践任务的两轮实测](evals/runs/readme-demo.md)

### 项目经历诊断

复制下面的模板，围绕一段具体经历填写。

```text
请读取 skills/resume-java-mentor/SKILL.md，帮我复盘下面这段 Java 项目经历。

- Java 开发年限（可选）：
- 项目与业务目标：
- 我的职责与实际做过的事：
- 相关技术（可选）：
- 最近遇到的问题或观察到的现象：
- 可核对的证据、环境与权限：
- 当前的成长困惑：

请区分已有能力、候选成长瓶颈和待核实的事实，找出一个工程改善机会，
并给我一项权限内可执行的实践任务，写明步骤、验收标准和要保留的证据。
材料不足时，先问最关键的问题。
```

[填写示例和实际模型回复](evals/runs/readme-project-input.md) · [进阶案例](docs/examples.md)

### 从简历条目开始

> 请读取 `skills/resume-java-mentor/SKILL.md`。我的一条脱敏简历经历是「负责 Java 订单接口开发」。请判断这条经历目前能说明哪些工程能力、还需要什么证据，并给我一个可验证的下一步。缺少关键信息时，请先追问。

[低信息简历条目实测 C02](evals/runs/phase04/C.md#c02)

## 客户端兼容性与安装

| 客户端 | 手动加载实测 | 自动发现实测 | 项目级安装入口 |
| --- | --- | --- | --- |
| Codex CLI | 待验证 | 待验证 | `.agents/skills/` · [官方文档](https://learn.chatgpt.com/docs/build-skills) |
| Claude Code `2.1.196`（Windows） | 诊断待验证，复测时未登录 | 已验证安装后可发现、移除后消失 | `.claude/skills/` · [官方文档](https://code.claude.com/docs/en/skills) |
| Cursor | 待验证 | 待验证 | [官方 Agent Skills 说明](https://cursor.com/changelog/2-4) |
| OpenCode | 待验证 | 待验证 | `.opencode/skills/` · [官方文档](https://opencode.ai/docs/skills/) |

**安装**　把整个 `skills/resume-java-mentor/` 复制到客户端的项目级安装目录，保留 `SKILL.md`、`references/` 和 `assets/`。从目标项目打开客户端。Claude Code 输入 `/resume-java-mentor`，Codex 选择 `$resume-java-mentor`。刷新或重开会话后仍找不到时，可尝试快速体验中的文件读取方式。

**卸载**　移除客户端安装位置的 `resume-java-mentor` 目录副本，再刷新技能列表。已有对话、报告和简历内容通过各自产品管理。

Claude Code 的本地检查覆盖了复制、命令发现和移除。登录后的首次诊断和自动触发仍待验证。Phase 04 的显式加载在隔离代理会话中运行，具体模型 ID 和版本未暴露。SkillHub 发布侧 CLI `2026.8.5` 已通过本地预检，用户侧安装待验证。 [评测配置](evals/runs/phase04/report.md) · [SkillHub 预检记录](docs/skillhub-release.md)

## 工作流程

<div align="center">
  <p><strong>理解真实项目经历</strong><br>梳理已知事实和当前困惑</p>
  <p>↓</p>
  <p><strong>发现成长瓶颈</strong><br>核对能力证据，找出一个值得验证的改善机会</p>
  <p>↓</p>
  <p><strong>确定实践任务</strong><br>明确一项可执行的行动及其验收标准</p>
  <p>↓</p>
  <p><strong>验证与总结</strong><br>对照证据复盘成果，提炼可复用的经验</p>
</div>

[三项核心诊断能力的定义](skills/resume-java-mentor/references/competency-model.md) · [完整专业案例](docs/examples.md)

## Resume Engineering 生态协同

- **Resume Mentor** 帮你找到成长机会、做工程实践、复盘并总结真实贡献。
- **Resume Preview** 帮你把确认过的贡献整理为结构化简历，在浏览器中实时预览并导出。 [Resume Preview GitHub](https://github.com/studyllm/resume-preview)

Resume Mentor 可独立使用，也能在对话中交付简历草稿。自动同步需要实际可用的 Resume Preview 工具、已确认的成果与文案，以及你对指定简历条目的明确授权。真实写入与失败恢复待验证。

## 适用范围、隐私与局限

每次聚焦一段真实 Java 后端经历。简历缺项、年限和缺少高并发或分布式经验不能单独支持能力判断。材料不足时允许给出“无法判断”。请只分享有权使用的脱敏材料。数据传输和保留取决于客户端和模型服务。 [产品范围](docs/product-scope.md) · [隐私说明](PRIVACY.md)

## 评测与项目状态

`v0.1.0` 处于发布准备阶段。我们正在验证，结构化的成长诊断能否帮助 Java 后端开发者获得更可执行、可验收的实践指导。

Phase 04 使用同一组 8 个虚构案例进行三组对照，取得 24 条实际模型回复。评审模型采用同一评分标准，评分时知道回复所属组别。

| 实验方式 | 探索性模型初审均分（满分 100） |
| --- | ---: |
| 通用 AI | 86.09 |
| 资深工程师角色 Prompt | 82.03 |
| Resume Mentor Skill | 97.34 |

**解读范围。** 三组沿用同一模型配置，但具体模型 ID、版本、采样参数和随机种子未暴露。每组在一个独立会话中一次批量回答八例，未逐案重开会话或重复运行。部分案例与 Skill 内示例主题相近，独立留出案例仍待验证。分数仅描述本轮样本在该评分标准下的表现，不能据此判断 Skill 普遍优于通用 AI，也无法确认角色 Prompt 分数较低的原因。

人工盲评、逐案例复跑、已知问题回归和客户端端到端验证仍待完成。 [完整报告与原始回复](evals/runs/phase04/report.md) · [评测方法](evals/README.md) · [回归案例](evals/regressions.md) · [发布清单](RELEASE_CHECKLIST.md) · [变更日志](CHANGELOG.md)

## 一起探索工程师成长

欢迎长期做 Java 业务开发的同学，用一段经历参与首批试用。我们想知道：**哪条判断带来了新认识，哪条缺少依据，哪项建议值得你动手，下一步又卡在哪里？** 反馈时请注明客户端和版本、安装后是否能找到 Skill，以及首次诊断是否给出了你能执行的下一步。我们会重点用这些反馈了解安装和首次诊断的完成情况。

仓库启用 Issues 后，可在 [GitHub Issues](https://github.com/studyllm/resume-mentor/issues/new/choose)提交诊断反馈或申请参与案例试用。可先用[问题报告](.github/ISSUE_TEMPLATE/01-bug.md)或[改善建议](.github/ISSUE_TEMPLATE/02-improvement.md)整理复现步骤。公开材料请使用虚构或获准公开的脱敏信息。 [贡献指南](CONTRIBUTING.md)
