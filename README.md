# Mini Spanner (Java)

A small, educational sketch of ideas from [Google Spanner](https://research.google/pubs/pub39966/): globally distributed placement, consensus-backed replication, externally consistent timestamps, and versioned storage. This is **not** a database product—there is no SQL engine, no client protocol, and replication/time APIs are intentionally minimal so the layout stays easy to read and extend.

## Why it exists

Spanner combines:

- **TrueTime-style clocks** — commit times drawn from an interval `[earliest, latest]` to reason about uncertainty.
- **Replication** — Paxos (or similar) for durable agreement across replicas.
- **Partitioned storage** — tablets holding **versioned** values.
- **Transactions** — IDs and lifecycle hooks for atomic units of work.
- **Universe topology** — zones and spanservers that host tablets.

This repo maps those concepts to plain Java classes you can navigate in an IDE, suitable for talks, coursework, or prototyping bigger designs.

## Architecture (conceptual)

```mermaid
flowchart TB
  subgraph universe [Universe]
    UM[UniverseManager]
    Z[Zone]
    SS[Spanserver]
    UM --> Z
    Z --> SS
    SS --> T[Tablet]
  end
  subgraph storage [Storage]
    T --> VV[VersionedValue]
  end
  subgraph replication [Replication]
    RM[ReplicationManager]
    PN[PaxosNode]
    RM --> PN
  end
  TT[TrueTime] --> TX[Transaction]
```

## Modules in this repo

| Area | Classes | Role |
|------|-----------|------|
| Time | `TrueTime` | Returns a timestamp interval with a fixed uncertainty window (ms). |
| Storage | `Tablet`, `VersionedValue` | Sharded map of key → list of versioned cells; each value has version + `Instant`. |
| Transactions | `Transaction` | UUID transaction id, active flag, commit/abort. |
| Replication | `PaxosNode`, `ReplicationManager` | Stubs for Paxos roles and replication orchestration. |
| Universe | `Zone`, `Spanserver`, `UniverseManager` | Zones contain servers; servers host tablets. |

## Requirements

- **JDK 17+** (project targets Java 17; Spring Boot parent may reference newer JDK features—use 21 if you hit toolchain issues).
- **Maven 3.9+** (or use the included wrapper: `./mvnw`).

## Build

```bash
./mvnw clean verify
```

On Windows:

```bash
mvnw.cmd clean verify
```

## Run

```bash
./mvnw spring-boot:run
```

The app is a Spring Boot shell (`SpannerCloneApplication`); there is no HTTP API yet—running confirms the context loads.

## Tests

```bash
./mvnw test
```

## Roadmap (ideas)

- Flesh out Paxos phases and `ReplicationManager#replicate`.
- Wire TrueTime into commit timestamps and MVCC rules on `Tablet`.
- Add a thin REST or gRPC façade for get/put on a tablet.

## License

Add a `LICENSE` file before publishing if you intend open-source distribution; this template does not ship one by default.
