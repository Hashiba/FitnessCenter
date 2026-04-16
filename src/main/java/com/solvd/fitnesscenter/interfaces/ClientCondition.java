package com.solvd.fitnesscenter.interfaces;

import com.solvd.fitnesscenter.model.Client;

@FunctionalInterface
public interface ClientCondition {
    boolean test(Client client);
}
