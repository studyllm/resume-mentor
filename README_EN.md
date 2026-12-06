<h1 align="center">↗<br>Resume Mentor</h1>

<p align="center"><strong>Your AI mentor for Java backend engineering</strong></p>

<p align="center">
  <a href="https://agentskills.io/specification">Agent Skills</a> ·
  Java ·
  <a href="LICENSE">MIT License</a> ·
  <a href="CHANGELOG.md">v0.2.0 candidate</a>
</p>

---

<h3 align="center">From spotting gaps in your résumé to building real engineering skills.</h3>

<p align="center">Find what is holding you back and build engineering skills through the Java business projects you already work on.</p>

<table align="center" width="100%">
  <tbody>
    <tr>
      <td align="center" width="33%">⌕<br><strong>Find bottlenecks</strong></td>
      <td align="center" width="34%">⚒︎<br><strong>Plan your practice</strong></td>
      <td align="center" width="33%">✓<br><strong>Verify your progress</strong></td>
    </tr>
  </tbody>
</table>

<p align="center">
  <a href="#quick-start">Quick start</a> ·
  <a href="#what-an-actual-assessment-looks-like">Example assessment</a> ·
  <a href="#clients-and-installation">Installation</a> ·
  <a href="README.md">简体中文</a>
</p>

## What an actual assessment looks like

In a model run using a fictional order management case, Resume Mentor found four ways to build engineering skills through everyday work.

| Everyday work | What you can practice |
| --- | --- |
| Order cancellation | Check whether order and inventory state stay consistent in successful and failed cases |
| Excel export | Compare time, memory, and output for full and batched reads |
| Multi-condition searches | Inspect execution plans and scan volume across filter combinations |
| Daily statistics | Set a business-day boundary and check reruns and failure recovery |

The model recommended starting with order cancellation. Establish the expected state on failure, then check it against both a failed and a successful run. This is a summary of a candidate run with the Skill snapshot and fictional materials provided as text. [More examples](docs/examples.md)

## Quick start

After installing the Skill, try any of these prompts.

| Option | Prompt |
| --- | --- |
| Try the demo | “Show me what Resume Mentor can do.” |
| Analyze a résumé | Share a redacted résumé you are authorized to use and ask “Based on my résumé, what engineering skill should I practice next?” You can also use the [sample résumé](examples/resumes/sample-java-resume.md). |
| Analyze a Java project | Open a project in a client with workspace file access and ask “Find three opportunities in this Java project to build my engineering skills.” You can also use the [sample project](examples/java-crud-demo/README.md). |

If this repository is already open, ask the client to load `skills/resume-java-mentor/SKILL.md`. Project analysis uses authorized file reads by default. [First use guide](docs/first-experience.md#first-use-guide) · [Advanced assessment and review](docs/advanced-usage.md#advanced-usage)

## Clients and installation

| Client | Manual loading tested | Automatic discovery tested | Project installation entry point |
| --- | --- | --- | --- |
| Codex CLI | Explicit invocation produced an assessment | Discovered in an isolated project | `.agents/skills/` · [Official guide](https://learn.chatgpt.com/docs/build-skills) |
| Claude Code `2.1.196` (Windows) | Model response pending sign-in | Detected after install and absent after removal | `.claude/skills/` · [Official guide](https://code.claude.com/docs/en/skills) |
| Cursor | Pending | Pending | [Official Agent Skills announcement](https://cursor.com/changelog/2-4) |
| OpenCode | Pending | Pending | `.opencode/skills/` · [Official guide](https://opencode.ai/docs/skills/) |

Codex CLI could not start its local file tools in the Windows trial. You can save a Markdown summary and paste it into a later chat to continue. [File-tool fallback (Chinese)](docs/growth-journal.md#文件工具无法启动时)

**Install.** Copy the entire `skills/resume-java-mentor/` folder into the client's project skill directory with `SKILL.md`, `references/`, and `assets/` together. Open your client from the target project. Enter `/resume-java-mentor` in Claude Code or select `$resume-java-mentor` in Codex. If it does not appear after reloading or reopening the session, try direct file loading as shown above.

**Uninstall.** Remove the installed `resume-java-mentor` folder and refresh the skill list. Manage saved conversations, reports, and résumé entries through the products that store them.

The local Claude Code check covered copying the skill, command discovery, and removal. The first signed-in assessment and automatic invocation remain unverified. Phase 04 used explicit loading in isolated agent sessions. The exact model ID and version were unavailable. The SkillHub publishing CLI `2026.8.5` passed a local dry run. End-user installation through SkillHub remains unverified. [SkillHub dry run](docs/skillhub-release.md)

## How it works

The Skill selects a demo, quick insight, deeper assessment, or practice review based on what you ask for. A first-use reply gives a direction, its evidence, and one validation step. A deeper assessment focuses on one experience and uses three engineering competencies to review your actual work. [Assessment criteria](skills/resume-java-mentor/references/competency-model.md) · [Local growth journal guide](docs/growth-journal.md)

## Resume Engineering ecosystem

- **Resume Mentor** helps you find a growth opportunity, practice, and explain what you actually contributed.
- **Resume Preview** turns confirmed contributions into a structured résumé with live browser preview and export. [Resume Preview on GitHub](https://github.com/studyllm/resume-preview)

Resume Mentor works independently and can draft résumé text in the conversation. Automatic sync requires an available Resume Preview tool, confirmed results and wording, and explicit permission to write to a specified entry. Actual writes and failure recovery remain unverified.

## Scope, privacy, and limits

A quick assessment can use a full résumé or an authorized Java workspace. A deeper assessment uses one real experience, your goals, and your actions to choose a practice task. Longer-term individual assessments require comparable evidence from different incidents. Years of experience, résumé omissions, and lack of high-concurrency or distributed work alone cannot establish a skill gap. Inconclusive assessments are valid. Share only redacted material you are authorized to use. Your client and model provider govern data handling and retention. [Product scope](docs/product-scope.md) · [Privacy notes](PRIVACY.md)

## Evaluation and release status

`v0.2.0` is a release candidate. The text-based evaluation covered 15 fictional cases across four groups, with a candidate rerun and an initial review of twelve earlier cases. The candidate gave first-turn advice linked to the supplied materials and a way to verify it. Native Windows Codex CLI file loading, public installation, and blind user review are pending. The maintainer keeps raw outputs in the local `evals/` directory. [Evaluation summary and cases](docs/evaluation/phase05.md) · [Release checklist](RELEASE_CHECKLIST.md) · [Changelog](CHANGELOG.md)

## Help us learn what supports engineering growth

If you develop Java business applications, try the Skill with one redacted project experience. You can share first-use feedback or try one engineering exercise and come back to discuss the results and obstacles. To volunteer, simply express interest and keep your project materials in a private workspace. [How to take part (Chinese)](docs/growth-outcomes-pilot.md#如何参与)

Once [GitHub Issues](https://github.com/studyllm/resume-mentor/issues/new/choose) is enabled, share feedback or volunteer a case for testing. Prepare your input using the [bug report](.github/ISSUE_TEMPLATE/01-bug.md) or [improvement request](.github/ISSUE_TEMPLATE/02-improvement.md) template. Use fictional or approved redacted materials in public. [Contribution guide](CONTRIBUTING.md)
