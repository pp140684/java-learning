package com.university.techcorp.events;

import com.university.techcorp.domain.Company;

public class BonusEvent implements GameEvent {

    @Override
    public void apply(Company company) {
        company.addCash(5000);
    }
}