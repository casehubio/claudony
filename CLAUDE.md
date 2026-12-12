<!-- GENERATED FILE — do not edit directly.
     Edit claude-md.yaml in this repo + platform.yaml in parent,
     then run: python3 ../parent/docs/claude-md/generate.py
     Source: docs/claude-md/template.md + platform.yaml + claude-md.yaml -->

# CLAUDE.md

**Name:** casehub-claudony

## CaseHub Platform Context

**This repo:** LLM fleet management — terminal agent sessions, Quarkus Native multi-model coordination, agent mesh with qhorus channels

**CaseHub** is a 31-repo Quarkus/Java platform for accountable multi-agent AI systems.
Four tiers:
- **Foundation:** platform, ledger, work, qhorus, eidos, neocortex, connectors, worker, ras, desiredstate, iot, pages, mosaic
- **Orchestration:** engine
- **Integration:** agency, claudony, workers, openclaw, ops, chat-app, casehub-langchain4j
- **Applications:** aml, clinical, devtown, life, drafthouse, quarkmind, soc, fsitrading, scaffold

This repo sits in the **integration** tier.

**Pre-release discipline:**
- Best design is paramount — APIs can change across repos. No backward compatibility constraints.
- Right work in the right repo. Check platform docs first: does this already exist? Is this the right owner?
- Check decisions against the platform for coherence. Don't reinvent what another repo provides.

**Documentation — read via parent, write locally:**

Read all docs — including this repo's — through parent:
- `../parent/docs/INDEX.md` — start here, links to every repo and topic
- `../parent/docs/brief/PLATFORM-BRIEF.md` — full capability catalog
- `../parent/docs/repos/<name>/` — any repo's guides via submodule
- GitHub fallback: `https://raw.githubusercontent.com/casehubio/parent/main/docs/`

Parent aggregates all 31 repos as submodules under `docs/repos/<name>/`.
That includes this repo — don't follow links back into your own repo
through parent; you're already here.

Parent is READ-ONLY. Never commit or write to parent.

Write guide updates to this repo's local copies:
- `docs/guides/consumer-guide.md`
- `docs/guides/contributor-guide.md`

CI syncs local guides into parent's copies automatically.

---

## Project Type

**Type:** java
**Stack:** Java 21 (on Java 26 JVM), Quarkus 3.39.3

---

## Work Tracking

**Issue tracking:** enabled
**Repository:** casehubio/claudony

All commits reference an issue — `Refs #N` or `Closes #N`. Before implementation,
check for an active issue. If none, run issue-workflow Phase 1 first.

---

## Routing

| Artifact | Destination | Notes |
|----------|-------------|-------|
| adr | project | `docs/adr/` — promoted at epic close |
| specs | project | `docs/specs/` — promoted at epic close |
| blog | project | `docs/blog/` — promoted at work end |
| plans | workspace | stay permanently |
| design journal | workspace | JOURNAL.md stays permanently |
| snapshots | workspace | stay permanently |
| handover | workspace |  |

---

## Documentation Index

| Topic | Document | Section |
|-------|----------|---------|
| Architecture & layer taxonomy | `docs/guides/contributor-guide.md` | §Internal Architecture |
| Module structure | `docs/guides/contributor-guide.md` | §Module Structure |
| CaseHub SPI implementations | `docs/guides/contributor-guide.md` | §CaseHub SPI Implementations |
| Agent mesh framework | `docs/guides/contributor-guide.md` | §Agent Mesh Framework |
| CDI patterns | `docs/guides/contributor-guide.md` | §CDI Patterns |
| Testing | `docs/guides/contributor-guide.md` | §Testing |
| MCP tools & REST API | `docs/guides/consumer-guide.md` | §Key Consumer APIs |
| CaseHub integration | `docs/guides/consumer-guide.md` | §CaseHub Integration |
| Deployment & configuration | `docs/guides/consumer-guide.md` | §Deployment |
| Agent pool management & eviction | `docs/guides/consumer-guide.md` | §Agent Pool Management |
| Session expiry | `docs/guides/consumer-guide.md` | §Session Expiry |
| Browser dashboard | `docs/guides/consumer-guide.md` | §Browser Dashboard |
| Authentication | `docs/guides/consumer-guide.md` | §Authentication |
| Production case orchestration (L9) | `docs/guides/contributor-guide.md` | §Production Case Orchestration |

---

## Build & Test

```bash
mvn install -DskipTests -q              # install all modules
mvn verify                               # full test suite
npm run dev --prefix claudony-app/src/main/webui  # frontend dev
```

**GitHub Packages:** `server-id: github` at `https://maven.pkg.github.com/casehubio/*`

**Use `mvn` not `./mvnw`** — wrapper not configured.

**Versions:** Quarkus `3.39.3`, casehub `0.4-SNAPSHOT`. Bump together across all repos.

---

## Integration Layer Role

Claudony bridges casehub-engine (orchestration) and casehub-qhorus (communication)
into a single LLM fleet management application. It implements engine and qhorus SPIs
— it does not own orchestration or communication primitives.


---

## Critical Gotchas

These cause silent failures — read before making changes in the relevant area.

- **`@WorkerBackend` CDI qualifier required.** Worker backend beans without this qualifier are invisible to the fleet — no error, workers silently never execute.
- **Terminal streaming uses raw I/O, not PTY.** `ProcessBuilder` stdout/stderr piped via `StreamGobbler`. No ANSI escape handling — terminal escape sequences appear as raw bytes.
- **ProviderConfigSource uses `@PostConstruct` ordering.** If your config source depends on another CDI bean that also uses `@PostConstruct`, initialization order is undefined. Use `@Observes StartupEvent` instead.

---

## IntelliJ MCP Tools

Two servers available: `mcp__intellij__*` and `mcp__intellij-index__*`. Prefer IntelliJ over Bash for all code navigation. Check availability at session start.


---

## Writing Style Guide

Blog and diary entries: load `~/claude-workspace/writing-styles/blog-technical.md` before drafting.
