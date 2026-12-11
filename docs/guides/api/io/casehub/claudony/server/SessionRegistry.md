# io.casehub.claudony.server.SessionRegistry

**Package:** `io.casehub.claudony.server`

**Kind:** `class`

## Fields

### `changeListeners` (`java.util.List<java.util.function.Consumer<java.lang.String>>`)

### `sessions` (`java.util.Map<java.lang.String,io.casehub.claudony.server.model.Session>`)

### `tenantContext` (`io.casehub.claudony.server.TenantContext`)

## Constructors

### `public SessionRegistry(io.casehub.claudony.server.TenantContext tenantContext)`

#### Parameters

- `tenantContext` (`io.casehub.claudony.server.TenantContext`)

## Methods

### `public void addChangeListener(java.util.function.Consumer<java.lang.String> listener)`

#### Parameters

- `listener` (`java.util.function.Consumer<java.lang.String>`)

### `public java.util.Collection<io.casehub.claudony.server.model.Session> all()`

### `public java.util.Collection<io.casehub.claudony.server.model.Session> allUnscoped()`

### `public boolean existsByName(java.lang.String name)`

#### Parameters

- `name` (`java.lang.String`)

### `public java.util.Optional<io.casehub.claudony.server.model.Session> find(java.lang.String id)`

#### Parameters

- `id` (`java.lang.String`)

### `public java.util.List<io.casehub.claudony.server.model.Session> findByCaseId(java.lang.String caseId)`

#### Parameters

- `caseId` (`java.lang.String`)

### `public java.util.Optional<io.casehub.claudony.server.model.Session> findUnscoped(java.lang.String id)`

#### Parameters

- `id` (`java.lang.String`)

### `private void notifyListeners(java.lang.String sessionId)`

#### Parameters

- `sessionId` (`java.lang.String`)

### `public void register(io.casehub.claudony.server.model.Session session)`

#### Parameters

- `session` (`io.casehub.claudony.server.model.Session`)

### `public io.casehub.claudony.server.model.Session remove(java.lang.String id)`

#### Parameters

- `id` (`java.lang.String`)

### `public void touch(java.lang.String id)`

#### Parameters

- `id` (`java.lang.String`)

### `public void updateStatus(java.lang.String id, io.casehub.claudony.server.model.SessionStatus status)`

#### Parameters

- `id` (`java.lang.String`)
- `status` (`io.casehub.claudony.server.model.SessionStatus`)
