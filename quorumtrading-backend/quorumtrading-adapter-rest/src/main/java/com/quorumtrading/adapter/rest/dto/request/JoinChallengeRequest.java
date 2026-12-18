// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.adapter.rest.dto.request;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record JoinChallengeRequest(String strategyId) {}
