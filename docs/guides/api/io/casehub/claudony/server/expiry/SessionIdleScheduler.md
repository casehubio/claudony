# io.casehub.claudony.server.expiry.SessionIdleScheduler

**Package:** `io.casehub.claudony.server.expiry`

**Kind:** `class`

## Fields

### `LOG` (`Logger`)

### `config` (`io.casehub.claudony.config.ClaudonyConfig`)

### `expiryEvents` (`Event<io.casehub.claudony.server.model.SessionExpiredEvent>`)

### `policyRegistry` (`io.casehub.claudony.server.expiry.ExpiryPolicyRegistry`)

### `registry` (`io.casehub.claudony.server.SessionRegistry`)

### `tmux` (`io.casehub.claudony.server.TmuxService`)

## Constructors

### `public SessionIdleScheduler()`

## Methods

### `void expiryCheck()`

### `void scheduledCheck()`
