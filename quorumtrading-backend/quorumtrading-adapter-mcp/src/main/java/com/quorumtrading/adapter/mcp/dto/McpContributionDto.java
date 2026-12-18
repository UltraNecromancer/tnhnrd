// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.adapter.mcp.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record McpContributionDto(
        String id,
        String amount,
        String currency,
        String contributionDate,
        String sourcePlanId,
        String sourceAllocationId,
        String createdAt
) {}
