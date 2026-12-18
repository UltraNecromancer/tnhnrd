// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.application.usecase.investmentplan;

import com.quorumtrading.model.entity.InvestmentAllocation;
import com.quorumtrading.model.valueobject.InvestmentAllocationId;
import com.quorumtrading.model.valueobject.UserId;

public interface GetInvestmentAllocationUseCase {
    InvestmentAllocation getOwnedBy(InvestmentAllocationId id, UserId userId);
}
