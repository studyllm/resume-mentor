<h1 align="center">↗<br>Resume Mentor</h1>

<p align="center"><strong>Your AI mentor for Java backend engineering</strong></p>

<p align="center">
  <a href="https://agentskills.io/specification">Agent Skills</a> ·
  Java ·
  <a href="LICENSE">MIT License</a> ·
  <a href="CHANGELOG.md">v0.1.0</a>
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

## After a few years in Java, what should you practice next?

**Resume Mentor is an open-source AI engineering mentor for Java backend developers in the Resume Engineering ecosystem.** After years of shipping business features, does your résumé still say “built APIs”?

- You've delivered plenty of CRUD features and struggle to name the engineering skills you gained.
- You've studied caching, concurrency, and distributed systems and are unsure which ideas are worth applying at work.
- You rarely review your engineering decisions with a senior colleague and want to know what to practice next.

Everyday business systems offer real engineering problems. You can clarify which order status changes are valid, find out why two ledgers disagree, or measure how much work a query change saves. Resume Mentor helps you choose one problem worth working on and explain the business rule, your trade-offs, and the evidence behind the result.

**Build your engineering skills by improving the project you're already working on.**

## What Resume Mentor can do for you

- **Identify what to practice.** Review one real experience and establish which skills you demonstrated, what deserves attention, and what evidence is missing.
- **Find engineering opportunities.** Use routine business work to identify correctness, performance, or delivery problems worth verifying.
- **Choose one achievable task.** Agree on what to do, what success looks like, and what evidence to keep within your current permissions.
- **Review the result and capture its value.** Establish your contribution and the conditions for reuse. Turn confirmed results into résumé wording if useful.

## What an actual assessment looks like

**Developer.** “I've worked in Java for five years. I deliver features independently, but it feels like I've been repeating the same CRUD work. My résumé just says ‘built the order module.’ I don't know what to practice next.”

**Mentor's follow-up.** “Can you recall a time when the order module behaved differently from what the business expected and you checked it yourself?”

**The developer adds context.** Each order should have one pending approval task. They owned the API and tested just the normal submission. After an operator mentioned clicking twice when the page stalled, the developer saw two list entries for one order. They can replay requests and inspect approval records in an approved test environment.

| What the mentor identified | What the developer can practice |
| --- | --- |
| **Growth priority.** The original acceptance checks missed repeated submissions. | Turn “one pending approval task per order” into a criterion that you can check. |
| **Engineering opportunity.** Two rows could represent two tasks or one task displayed twice. | Submit one redacted order once and another order twice. Check which task IDs were actually created. |
| **Acceptance.** Each order should have exactly one pending task. | Two task IDs on the repeated submission fail the rule. One ID with two visible rows is a display issue. Keep the request timing, task IDs, and row counts for review. |

The developer leaves with one exercise they can start today on their current project and review using evidence. This is a translated excerpt and summary of an actual two-turn model run with fictional inputs.

<details>
<summary>Another actual assessment: checking a résumé claim of a 30% speedup</summary>

In C06, the developer added two tests, a teammate changed the query, and a chart compared different requests and time periods. The model kept the speedup and its attribution unverified and proposed a matched comparison. The supported résumé line was “Added two test cases for a Java listing query.”

</details>

## Résumé editing and engineering growth

| | A typical goal of résumé editing | Resume Mentor's design goal |
| --- | --- | --- |
| Look back | Make your existing experience easier to understand. | Establish your engineering decisions, contribution, and results, then choose a skill to practice. |
| Next deliverable | A clear project description. | One task you can complete in your current project, with acceptance criteria and a review grounded in evidence. |

The skill gives you a repeatable way to ask questions, check evidence, and review practice across projects.

## Quick start

1. **Get the project.** If you already have a local copy, use it. After the repository is public, you can clone it with these commands.

   ```sh
   git clone https://github.com/studyllm/resume-mentor.git
   cd resume-mentor
   ```

2. **Open the folder.** Open `resume-mentor` in an AI client that can read workspace files. See the next section for verification status.
3. **Choose an input.** Share only redacted material you are authorized to use. Mark unknown details as pending.

| How to start | When to use it |
| --- | --- |
| [Start with one sentence](#start-with-one-sentence) | You haven't prepared any material yet. |
| [Review a project experience](#review-a-project-experience) | You have a project in mind and want an engineering task to try. |
| [Start with a résumé entry](#start-with-a-résumé-entry) | You want to know what an experience demonstrates and what to practice next. |

### Start with one sentence

> Read `skills/resume-java-mentor/SKILL.md`. I've spent three years building Java CRUD features. What should I practice next? Ask me one question to get started.

### Review a project experience

Copy the template and fill it in for one concrete experience.

```text
Read skills/resume-java-mentor/SKILL.md and help me review this Java project experience.

- Years of Java development (optional):
- Project and business goal:
- My responsibilities and what I did:
- Relevant technologies (optional):
- Recent problem or observation:
- Evidence, environment, and permissions available to me:
- What I want to get better at:

Identify the skills I've demonstrated, possible growth bottlenecks, and facts still
to verify. Find one engineering opportunity and give me one task I can complete
with my current access, including steps, acceptance criteria, and evidence to keep.
If something essential is missing, ask the most useful follow-up question first.
```

[Full walkthroughs](docs/examples.md)

### Start with a résumé entry

> Read `skills/resume-java-mentor/SKILL.md`. One redacted entry from my résumé is “Built Java order APIs.” What engineering skills does this entry support, what evidence should I add, and what is one next step I can verify? Ask a follow-up question if you need a key detail.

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

<div align="center">
  <p><strong>Review a real project experience</strong><br>Establish what happened and where you got stuck</p>
  <p>↓</p>
  <p><strong>Identify a growth priority</strong><br>Check the evidence and pick one improvement worth testing</p>
  <p>↓</p>
  <p><strong>Set a practice task</strong><br>Agree on one achievable action and its acceptance criteria</p>
  <p>↓</p>
  <p><strong>Verify and summarize</strong><br>Review the evidence and identify what you can apply elsewhere</p>
</div>

The current assessment covers three general engineering competencies: discovering problems, analyzing and improving them, and explaining and transferring engineering value. [Current assessment criteria](skills/resume-java-mentor/references/competency-model.md) · [Long-term Java backend competency map](docs/java-competency-map.md) · [Full engineering walkthroughs](docs/examples.md)

**Pick up where you left off.** You can authorize the Skill to save redacted assessments, tasks, and reviews in `.mentor/` in a private workspace. When you authorize access in a new session, it can review your last task, obstacles, and evidence before adjusting your next step. [Local growth journal guide in Chinese](docs/growth-journal.md)

## Resume Engineering ecosystem

- **Resume Mentor** helps you find a growth opportunity, practice, and explain what you actually contributed.
- **Resume Preview** turns confirmed contributions into a structured résumé with live browser preview and export. [Resume Preview on GitHub](https://github.com/studyllm/resume-preview)

Resume Mentor works independently and can draft résumé text in the conversation. Automatic sync requires an available Resume Preview tool, confirmed results and wording, and explicit permission to write to a specified entry. Actual writes and failure recovery remain unverified.

## Scope, privacy, and limits

The current version provides project-level assessments. Each session uses one real Java backend experience, the developer's goals, and their actions to choose one task that can test a growth direction. Longer-term individual assessments require comparable evidence from different incidents. Years of experience, résumé omissions, and lack of high-concurrency or distributed work alone cannot establish a skill gap. Inconclusive assessments are valid. Share only redacted material you are authorized to use. Your client and model provider govern data handling and retention. [Product scope](docs/product-scope.md) · [Privacy notes](PRIVACY.md)

## Evaluation and release status

`v0.1.0` is pending release. We're testing whether a structured assessment helps Java backend developers set practice tasks they can carry out and verify.

Phase 04 is the baseline from before the assessment scope was clarified. It collected 24 actual model responses across three groups using the same eight fictional cases. A model scored all responses with the same rubric and knew which group each response came from.

| Setup | Exploratory model review mean (out of 100) |
| --- | ---: |
| General AI | 86.09 |
| Senior engineer role prompt | 82.03 |
| Resume Mentor Skill | 97.34 |

**How to read these numbers.** The groups inherited the same model configuration. The exact model ID, version, sampling settings, and seed were unavailable. Each group answered all eight cases in one separate session with no per-case reset or repeat runs. Some case themes resemble examples in the Skill. Evaluation on an independent holdout set remains pending. The scores describe this batch under this rubric. They offer no basis for claiming a general advantage over standard AI or explaining the role prompt's lower score.

The maintainer keeps evaluation inputs, raw responses, and regression records in the local `evals/` directory. Blind human review, fresh per-case runs, known-issue regression tests, and end-to-end client verification are pending. [Release checklist](RELEASE_CHECKLIST.md) · [Changelog](CHANGELOG.md)

**Growth outcomes with real users have yet to be studied.** Phase 04 measured the quality of assessment responses to fictional cases. The next step is a voluntary pilot that records how participants worked before the exercise, what they actually did, and whether they can apply the method independently in another situation. [Growth pilot and follow-up template (Chinese)](docs/growth-outcomes-pilot.md)

## Help us learn what supports engineering growth

If you develop Java business applications, try the Skill with one redacted project experience. You can share first-use feedback or try one engineering exercise and come back to discuss the results and obstacles. To volunteer, simply express interest and keep your project materials in a private workspace. [How to take part (Chinese)](docs/growth-outcomes-pilot.md#如何参与)

Once [GitHub Issues](https://github.com/studyllm/resume-mentor/issues/new/choose) is enabled, share feedback or volunteer a case for testing. Prepare your input using the [bug report](.github/ISSUE_TEMPLATE/01-bug.md) or [improvement request](.github/ISSUE_TEMPLATE/02-improvement.md) template. Use fictional or approved redacted materials in public. [Contribution guide](CONTRIBUTING.md)
