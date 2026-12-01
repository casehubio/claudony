package io.casehub.claudony.casehub.fleet.script;

import java.util.Map;

public record FleetNodeContext(String nodeName, Map<String, Object> spec) {
}
