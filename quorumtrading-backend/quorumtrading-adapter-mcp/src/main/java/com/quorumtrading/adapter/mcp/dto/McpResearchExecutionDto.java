// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.adapter.mcp.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.util.List;

@RegisterForReflection
public record McpResearchExecutionDto(
    String id,
    String marketResearchId,
    String outcome,
    String researcherConclusion,
    String viabilityScore,
    String strategyId,
    String simulationId,
    String executedAt,
    List<McpResearchAgentDecisionDto> agentDecisions,
    String llmCostUsd
) {}
