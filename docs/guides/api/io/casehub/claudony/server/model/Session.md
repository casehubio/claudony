# io.casehub.claudony.server.model.Session

**Package:** `io.casehub.claudony.server.model`

**Kind:** `record`

## Fields

### `caseId` (`java.util.Optional<java.lang.String>`)

### `command` (`java.lang.String`)

### `createdAt` (`java.time.Instant`)

### `eidosAgentId` (`java.util.Optional<java.lang.String>`)

### `expiryPolicy` (`java.util.Optional<java.lang.String>`)

### `id` (`java.lang.String`)

### `lastActive` (`java.time.Instant`)

### `name` (`java.lang.String`)

### `roleName` (`java.util.Optional<java.lang.String>`)

### `status` (`io.casehub.claudony.server.model.SessionStatus`)

### `tenancyId` (`java.lang.String`)

### `workingDir` (`java.lang.String`)

## Record Components

### `caseId` (`java.util.Optional<java.lang.String>`)

### `command` (`java.lang.String`)

### `createdAt` (`java.time.Instant`)

### `eidosAgentId` (`java.util.Optional<java.lang.String>`)

### `expiryPolicy` (`java.util.Optional<java.lang.String>`)

### `id` (`java.lang.String`)

### `lastActive` (`java.time.Instant`)

### `name` (`java.lang.String`)

### `roleName` (`java.util.Optional<java.lang.String>`)

### `status` (`io.casehub.claudony.server.model.SessionStatus`)

### `tenancyId` (`java.lang.String`)

### `workingDir` (`java.lang.String`)

## Constructors

### `public Session(java.lang.String id, java.lang.String name, java.lang.String workingDir, java.lang.String command, io.casehub.claudony.server.model.SessionStatus status, java.time.Instant createdAt, java.time.Instant lastActive, java.util.Optional<java.lang.String> expiryPolicy, java.util.Optional<java.lang.String> caseId, java.util.Optional<java.lang.String> roleName, java.lang.String tenancyId)`

#### Parameters

- `id` (`java.lang.String`)
- `name` (`java.lang.String`)
- `workingDir` (`java.lang.String`)
- `command` (`java.lang.String`)
- `status` (`io.casehub.claudony.server.model.SessionStatus`)
- `createdAt` (`java.time.Instant`)
- `lastActive` (`java.time.Instant`)
- `expiryPolicy` (`java.util.Optional<java.lang.String>`)
- `caseId` (`java.util.Optional<java.lang.String>`)
- `roleName` (`java.util.Optional<java.lang.String>`)
- `tenancyId` (`java.lang.String`)

### `public Session(java.lang.String id, java.lang.String name, java.lang.String workingDir, java.lang.String command, io.casehub.claudony.server.model.SessionStatus status, java.time.Instant createdAt, java.time.Instant lastActive, java.util.Optional<java.lang.String> expiryPolicy, java.util.Optional<java.lang.String> caseId, java.util.Optional<java.lang.String> roleName, java.lang.String tenancyId, java.util.Optional<java.lang.String> eidosAgentId)`

#### Parameters

- `id` (`java.lang.String`)
- `name` (`java.lang.String`)
- `workingDir` (`java.lang.String`)
- `command` (`java.lang.String`)
- `status` (`io.casehub.claudony.server.model.SessionStatus`)
- `createdAt` (`java.time.Instant`)
- `lastActive` (`java.time.Instant`)
- `expiryPolicy` (`java.util.Optional<java.lang.String>`)
- `caseId` (`java.util.Optional<java.lang.String>`)
- `roleName` (`java.util.Optional<java.lang.String>`)
- `tenancyId` (`java.lang.String`)
- `eidosAgentId` (`java.util.Optional<java.lang.String>`)

## Methods

### `public java.util.Optional<java.lang.String> caseId()`

### `public java.lang.String command()`

### `public java.time.Instant createdAt()`

### `public java.util.Optional<java.lang.String> eidosAgentId()`

### `public final boolean equals(java.lang.Object o)`

#### Parameters

- `o` (`java.lang.Object`)

### `public java.util.Optional<java.lang.String> expiryPolicy()`

### `public final int hashCode()`

### `public java.lang.String id()`

### `public java.time.Instant lastActive()`

### `public java.lang.String name()`

### `public java.util.Optional<java.lang.String> roleName()`

### `public io.casehub.claudony.server.model.SessionStatus status()`

### `public java.lang.String tenancyId()`

### `public final java.lang.String toString()`

### `public io.casehub.claudony.server.model.Session withLastActive()`

### `public io.casehub.claudony.server.model.Session withStatus(io.casehub.claudony.server.model.SessionStatus newStatus)`

#### Parameters

- `newStatus` (`io.casehub.claudony.server.model.SessionStatus`)

### `public java.lang.String workingDir()`
