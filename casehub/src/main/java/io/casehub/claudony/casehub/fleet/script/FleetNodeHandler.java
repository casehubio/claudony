package io.casehub.claudony.casehub.fleet.script;

import io.casehub.platform.api.handler.Handler;

import java.util.Map;

public interface FleetNodeHandler extends Handler<FleetNodeContext, NodeResult> {
    String type();
    NodeResult handle(String nodeName, Map<String, Object> spec);

    @Override
    default NodeResult handle(FleetNodeContext context) {
        return handle(context.nodeName(), context.spec());
    }
}
