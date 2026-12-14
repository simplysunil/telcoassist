# Week 1 (14–20 Dec 2026): AI-assisted development and architecture foundations

**Goal:** work fluently with an AI coding agent, understand how LLMs work at a high level, and start thinking like an architect.

**Already done (with Claude):** project skeleton, plan catalog API, 10 passing tests, ADR-0001 and ADR-0002.

## Learning (about 22 h)

| Day | Study (2.5 h) | Read (1 h) |
| --- | --- | --- |
| Tue 15 | Anthropic Academy: *Claude Code in Action* (anthropic.com/learn), first half | *Fundamentals of Software Architecture* (FoSA), Ch. 1 |
| Wed 16 | *Claude Code in Action*, second half; try each technique in this repo | FoSA Ch. 2 |
| Thu 17 | DeepLearning.AI: *ChatGPT Prompt Engineering for Developers* (free) | FoSA Ch. 3 |
| Fri 18 | YouTube: Andrej Karpathy, *Intro to Large Language Models* (about 1 h) plus your notes | FoSA Ch. 4 |
| Sat 19 | 2 h: re-watch weak spots. 4 h: build exercises below | — |
| Sun 20 | 4 h: build exercises. 2 h: Sunday review with Claude | — |

## Build exercises (do these yourself, using an AI coding agent)

The skill this week is **directing and reviewing** an AI coding agent, not typing code. For each task, write a clear spec first, let the agent implement it, then review every line before accepting it.

1. **Plan comparison endpoint.** `GET /api/v1/plans/compare?ids=PRE-299,PRE-719` returns, for each plan: price per day, and price per GB of total data (`dataGbPerDay × validityDays`). Unknown IDs → 404 Problem Details. Round money to 2 decimals using `BigDecimal`, not `double`.
2. **Tests.** At least 3 tests for the new endpoint, including the 404 case. Run `.\mvnw.cmd verify` and get it green.
3. **Review checklist.** Before accepting the agent's code, check: Does it follow ADR-0002 (stays in `catalog/`)? Any `double` used for money? Are edge cases tested (empty `ids`, duplicates)?
4. **ADR-0003.** Write *"Version the API in the URL path (`/api/v1`)"*. Compare it with header versioning and media-type versioning. Use ADR-0001's format.
5. **At work.** Sketch a C4 **context** diagram of your current telecom application: the system, its users, and the external systems it talks to (CRM, billing, provisioning, and so on). Paper is fine.

## Sunday review with Claude

Ask Claude to:
- "Quiz me on Week 1: LLM basics, prompting, FoSA chapters 1–4." (15 questions)
- "Review my compare endpoint and ADR-0003 like a principal architect."

## Done when

- [ ] Courses and Karpathy video finished, notes written
- [ ] FoSA chapters 1–4 read
- [ ] Compare endpoint and tests merged, build green
- [ ] ADR-0003 written
- [ ] C4 context sketch of your work system
- [ ] Sunday quiz score of 70% or higher
