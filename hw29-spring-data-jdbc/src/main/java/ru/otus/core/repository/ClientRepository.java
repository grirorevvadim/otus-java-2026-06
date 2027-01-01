package ru.otus.core.repository;

import org.springframework.data.repository.ListCrudRepository;
import ru.otus.crm.model.Client;

import java.util.List;


public interface ClientRepository extends ListCrudRepository<Client, Long> {

    List<Client> findByName(String name);

}
