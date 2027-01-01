package ru.otus.crm.service;

import ru.otus.crm.model.Client;

import java.util.Collection;
import java.util.List;


public interface ClientService {

    List<Client> getAllClients();

    Client createClient(String name, String street, Collection<String> phoneNumbers);
}
