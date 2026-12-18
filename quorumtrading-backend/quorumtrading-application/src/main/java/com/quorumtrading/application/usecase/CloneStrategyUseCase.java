// free signals: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.application.usecase;

import com.quorumtrading.application.usecase.command.CloneStrategyCommand;
import com.quorumtrading.model.valueobject.StrategyId;

public interface CloneStrategyUseCase {
    StrategyId execute(CloneStrategyCommand command);
}
