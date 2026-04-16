package com.solvd.fitnesscenter.interfaces;

import com.solvd.fitnesscenter.model.Client;

@FunctionalInterface
public interface ClientAction {
    void execute(Client client);
}
