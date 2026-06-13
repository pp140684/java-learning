package com.university.techcorp.events;

import com.university.techcorp.domain.Company;

public class MarketSlowdownEvent implements GameEvent {

    @Override
    public void apply(Company company) {
        company.subtractCash(8000);
    }
}