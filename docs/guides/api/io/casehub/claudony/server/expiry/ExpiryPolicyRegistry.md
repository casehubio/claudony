# io.casehub.claudony.server.expiry.ExpiryPolicyRegistry

**Package:** `io.casehub.claudony.server.expiry`

**Kind:** `class`

## Fields

### `LOG` (`Logger`)

### `defaultPolicyName` (`java.lang.String`)

### `policies` (`java.util.Map<java.lang.String,io.casehub.claudony.server.expiry.ExpiryPolicy>`)

## Constructors

### `ExpiryPolicyRegistry(Instance<io.casehub.claudony.server.expiry.ExpiryPolicy> all, io.casehub.claudony.config.ClaudonyConfig config)`

#### Parameters

- `all` (`Instance<io.casehub.claudony.server.expiry.ExpiryPolicy>`)
- `config` (`io.casehub.claudony.config.ClaudonyConfig`)

## Methods

### `public java.util.Set<java.lang.String> availableNames()`

### `public io.casehub.claudony.server.expiry.ExpiryPolicy resolve(java.lang.String name)`

#### Parameters

- `name` (`java.lang.String`)
