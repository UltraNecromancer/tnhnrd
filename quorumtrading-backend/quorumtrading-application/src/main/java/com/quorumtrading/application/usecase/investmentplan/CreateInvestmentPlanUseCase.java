// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.application.usecase.investmentplan;

import com.quorumtrading.application.usecase.command.CreateInvestmentPlanCommand;
import com.quorumtrading.model.entity.InvestmentPlan;

public interface CreateInvestmentPlanUseCase {
    InvestmentPlan execute(CreateInvestmentPlanCommand command);
}
