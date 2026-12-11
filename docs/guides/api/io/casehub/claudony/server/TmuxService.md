# io.casehub.claudony.server.TmuxService

**Package:** `io.casehub.claudony.server`

**Kind:** `class`

## Constructors

### `public TmuxService()`

## Methods

### `public java.lang.Process attachSession(java.lang.String sessionName)`

#### Parameters

- `sessionName` (`java.lang.String`)

### `public java.lang.String capturePane(java.lang.String sessionName, int lines)`

#### Parameters

- `sessionName` (`java.lang.String`)
- `lines` (`int`)

### `public void createSession(java.lang.String name, java.lang.String workingDir, java.lang.String command)`

#### Parameters

- `name` (`java.lang.String`)
- `workingDir` (`java.lang.String`)
- `command` (`java.lang.String`)

### `public void createWorkerSession(java.lang.String name, java.lang.String workingDir, java.lang.String command)`

Creates a tmux session that runs the command via `sh -c` so the session closes
when the command exits. `remain-on-exit off` is set explicitly to override
any user ~/.tmux.conf setting. Use for CaseHub workers where session lifetime == command lifetime.

#### Parameters

- `name` (`java.lang.String`)
- `workingDir` (`java.lang.String`)
- `command` (`java.lang.String`)

### `public java.lang.String displayMessage(java.lang.String sessionName, java.lang.String format)`

#### Parameters

- `sessionName` (`java.lang.String`)
- `format` (`java.lang.String`)

### `public java.util.Optional<java.lang.String> getSessionOption(java.lang.String name, java.lang.String key)`

#### Parameters

- `name` (`java.lang.String`)
- `key` (`java.lang.String`)

### `public void killSession(java.lang.String name)`

#### Parameters

- `name` (`java.lang.String`)

### `public java.util.List<java.lang.String> listSessionNames()`

### `public long panePid(java.lang.String sessionName)`

#### Parameters

- `sessionName` (`java.lang.String`)

### `public void respawnPane(java.lang.String sessionName, java.lang.String command)`

#### Parameters

- `sessionName` (`java.lang.String`)
- `command` (`java.lang.String`)

### `public void sendKeys(java.lang.String sessionName, java.lang.String text)`

#### Parameters

- `sessionName` (`java.lang.String`)
- `text` (`java.lang.String`)

### `public void sendRawKeys(java.lang.String sessionName, java.lang.String[] keys)`

#### Parameters

- `sessionName` (`java.lang.String`)
- `keys` (`java.lang.String[]`)

### `public boolean sessionExists(java.lang.String name)`

#### Parameters

- `name` (`java.lang.String`)

### `public void setSessionOption(java.lang.String name, java.lang.String key, java.lang.String value)`

#### Parameters

- `name` (`java.lang.String`)
- `key` (`java.lang.String`)
- `value` (`java.lang.String`)

### `public java.lang.String tmuxVersion()`
