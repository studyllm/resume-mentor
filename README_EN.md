<h1 align="center">Resume Mentor</h1>

<p align="center"><strong>Find the next Java engineering skill to practice from your full résumé</strong></p>

<p align="center"><a href="#quick-start">Quick start</a> · <a href="#installation">Installation</a> · <a href="README.md">简体中文</a></p>

## What a résumé assessment looks like

Resume Mentor opens with one actionable recommendation, shows the résumé evidence, and puts structured data at the end. [Fictional résumé](skills/resume-java-mentor/assets/demos/sample-resume.md)

### Priority recommendation

Check whether cancelling the same order twice releases stock once.

- **Why** Cancellation updates both the order and inventory. The résumé records normal cancellation and rejection for orders already shipped.
- **First step** Use an authorized test record or synthetic sample to check two cancellation requests for the same order.
- **Completion criteria** Record order and inventory state before and after each request to determine whether stock was released once.

### Résumé assessment

| Experience | Evidence | Open question |
| --- | --- | --- |
| Order management `project-1` | You implemented cancellation and confirmed the stock release rule with the inventory team. Testers covered normal cancellation and rejection for shipped orders. | What happens on a repeated cancellation? |
| Business reporting `project-2` | You implemented CSV exports and checked reporting rules with operations on three samples. | What are the runtime and resource costs on larger exports? |

### Parsed résumé data

The excerpt shows selected fields. [Complete JSON](skills/resume-java-mentor/assets/demos/sample-resume.v1.json) · [JSON Schema](skills/resume-java-mentor/references/resume-v1.schema.json)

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

## Quick start

| Entry point | How to start |
| --- | --- |
| Assess your résumé | Paste or upload an authorized, redacted résumé and ask “What Java engineering skill should I practice next, based on my résumé?” |
| Try the demo | Ask “Show me what Resume Mentor can do.” |

The assessment uses record IDs to point back to the JSON and the source résumé. If an attachment fails to load, the Skill works with any material it could read. You can also paste authorized redacted text. [First use guide](docs/first-experience.md#first-use-guide) · [Output guide](docs/advanced-usage.md#advanced-usage)

## Installation

Copy the complete `skills/resume-java-mentor/` folder into a supported Agent Skills client's installation directory. Keep `SKILL.md`, `references/`, and `assets/` together. In Codex, use the project's `.agents/skills/` directory and select `$resume-java-mentor`. In Claude Code, use `.claude/skills/` and enter `/resume-java-mentor`. If this repository is already open, you can load the [Skill entry point](skills/resume-java-mentor/SKILL.md) directly. To uninstall, remove the installed copy and refresh the skill list.

## Privacy and version

Share only authorized, redacted material. The JSON omits personal names, contact details, precise addresses, and ID numbers. Your client and model provider govern data handling and retention. [Privacy](PRIVACY.md) · [Product scope](docs/product-scope.md)

`v0.3.0` is a local release candidate. Historical evaluations identify the Skill version they cover. [Evaluation cases and results](docs/evaluation/phase05.md) · [Release checklist](RELEASE_CHECKLIST.md) · [Changelog](CHANGELOG.md)
