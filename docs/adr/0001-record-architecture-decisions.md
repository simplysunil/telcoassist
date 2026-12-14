# ADR-0001: Record architecture decisions

- **Status:** Accepted
- **Date:** 2026-12-15

## Context

Decisions about TelcoAssist (frameworks, data stores, AI models, deployment) will pile up over 26 weeks. Without a record, the reasons behind them are lost, and reviewers and interviewers can't see the trade-offs considered.

## Decision

Record every significant architecture decision as a short Markdown ADR in `docs/adr/`, numbered in sequence, using this format: Context, Decision, Options considered, Consequences.

## Options considered

1. **ADRs in the repo** (chosen): versioned with the code and reviewed in pull requests.
2. Wiki pages: drift away from the code, and are easy to forget.
3. No record: fastest now, costly later.

## Consequences

- Each decision takes 15–30 minutes to write.
- The repo shows architectural reasoning, which is the main evidence of architect skills in the portfolio.
- Superseded ADRs are not deleted; they are marked "Superseded by ADR-XXXX".
