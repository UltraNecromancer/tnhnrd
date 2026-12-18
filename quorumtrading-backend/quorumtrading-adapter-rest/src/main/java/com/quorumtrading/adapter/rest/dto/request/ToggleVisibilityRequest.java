// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.adapter.rest.dto.request;

import jakarta.validation.constraints.NotNull;

public record ToggleVisibilityRequest(
    @NotNull Boolean publicVisible
) {}
