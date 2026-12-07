"""Build a local SkillHub upload directory from the canonical Agent Skill."""

import argparse
import json
import re
import shutil
from pathlib import Path


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("output_parent", type=Path, help="Directory for the staged skill")
    parser.add_argument("--slug", default="studyllm-resume-java-mentor")
    args = parser.parse_args()

    if not 2 <= len(args.slug) <= 128 or not re.fullmatch(r"[a-z0-9]+(?:-[a-z0-9]+)*", args.slug):
        parser.error("the SkillHub slug must be 2–128 characters in kebab-case")

    root = Path(__file__).resolve().parent.parent
    source = root / "skills" / "resume-java-mentor"
    entry = (source / "SKILL.md").read_text(encoding="utf-8")
    frontmatter = re.match(r"\A---\n(?P<yaml>.*?)\n---\n", entry, flags=re.DOTALL)
    if frontmatter is None:
        parser.error("the canonical SKILL.md has no YAML frontmatter")
    version = re.search(
        r'^metadata:\n  version: "((?:0|[1-9]\d*)(?:\.(?:0|[1-9]\d*)){2})"$',
        frontmatter["yaml"],
        flags=re.MULTILINE,
    )
    if version is None:
        parser.error('expected metadata.version as a quoted major.minor.patch version')

    destination = (args.output_parent / source.name).resolve()
    if destination == source or destination.is_relative_to(source):
        parser.error("choose an output directory outside the canonical skill directory")
    if destination.exists():
        parser.error(f"staging destination already exists: {destination}")

    registry_metadata = {
        "slug": args.slug,
        "version": version[1],
        "displayName": "Resume Mentor · AI Java 工程师成长导师",
        "summary": "从整份 Java 后端简历提取结构化数据，给出证据约束的快速诊断和一项可验证的行动。",
        "tags": ["java", "backend", "career-development"],
        "homepage": "https://github.com/studyllm/resume-mentor",
    }
    registry_yaml = "\n".join(
        f"{key}: {json.dumps(value, ensure_ascii=False)}" for key, value in registry_metadata.items()
    )

    destination.mkdir(parents=True)
    for resource in ("references", "assets"):
        shutil.copytree(source / resource, destination / resource)
    shutil.copy2(root / "LICENSE", destination / "LICENSE")
    staged_entry = f"---\n{registry_yaml}\n{entry[4:]}"
    (destination / "SKILL.md").write_text(staged_entry, encoding="utf-8", newline="\n")
    print(destination)


if __name__ == "__main__":
    main()
