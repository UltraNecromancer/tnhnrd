// free signals: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.adapter.mcp.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

/**
 * Response DTO for status change operations (start, pause, etc.).
 */
@RegisterForReflection
public record McpStatusResponse(String simulationId, String message) {}
