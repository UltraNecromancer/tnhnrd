// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.quorumtrading.application.usecase;

import com.quorumtrading.application.usecase.query.ListHistoricalEventsQuery;
import com.quorumtrading.model.entity.HistoricalEvent;

import java.util.List;

public interface ListHistoricalEventsUseCase {
    List<HistoricalEvent> execute(ListHistoricalEventsQuery query);
}
