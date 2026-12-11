# io.casehub.claudony.server.WorkerCaseLifecycleEvent

**Package:** `io.casehub.claudony.server`

**Kind:** `record`

Fired by ClaudonyWorkerStatusListener when a CaseHub worker lifecycle event occurs.
Observed by CaseEventBroadcaster in claudony-app to push SSE updates to connected clients.

## Fields

### `caseId` (`java.lang.String`)

### `tenancyId` (`java.lang.String`)

## Record Components

### `caseId` (`java.lang.String`)

### `tenancyId` (`java.lang.String`)

## Constructors

### `public WorkerCaseLifecycleEvent(java.lang.String caseId, java.lang.String tenancyId)`

#### Parameters

- `caseId` (`java.lang.String`)
- `tenancyId` (`java.lang.String`)

## Methods

### `public java.lang.String caseId()`

### `public final boolean equals(java.lang.Object o)`

#### Parameters

- `o` (`java.lang.Object`)

### `public final int hashCode()`

### `public java.lang.String tenancyId()`

### `public final java.lang.String toString()`
