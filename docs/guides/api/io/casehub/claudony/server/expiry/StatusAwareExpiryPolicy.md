# io.casehub.claudony.server.expiry.StatusAwareExpiryPolicy

**Package:** `io.casehub.claudony.server.expiry`

**Kind:** `class`

## Fields

### `LOG` (`Logger`)

### `SHELL_COMMANDS` (`java.util.Set<java.lang.String>`)

### `tmux` (`io.casehub.claudony.server.TmuxService`)

## Constructors

### `public StatusAwareExpiryPolicy()`

## Methods

### `public boolean isExpired(io.casehub.claudony.server.model.Session session, java.time.Duration timeout)`

#### Parameters

- `session` (`io.casehub.claudony.server.model.Session`)
- `timeout` (`java.time.Duration`)

### `public java.lang.String name()`
