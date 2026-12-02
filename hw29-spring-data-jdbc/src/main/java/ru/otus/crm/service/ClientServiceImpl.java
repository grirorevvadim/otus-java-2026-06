package ru.otus.crm.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.otus.core.repository.ClientRepository;
import ru.otus.crm.model.Address;
import ru.otus.crm.model.Client;
import ru.otus.crm.model.Phone;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ClientServiceImpl implements ClientService {

    private static final Logger log = LoggerFactory.getLogger(ClientServiceImpl.class);

    private final ClientRepository clientRepository;

    public ClientServiceImpl(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Client> getAllClients() {
        log.info("Operation getAllClients is started");
        return clientRepository.findAll();
    }

    @Override
    @Transactional
    public Client createClient(String name, String street, Collection<String> phoneNumbers) {
        log.info("Operation createClient is started");

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Client name must not be blank");
        }

        Address address = (street == null || street.isBlank())
                ? null
                : new Address(street.trim());

        Set<Phone> phones = phoneNumbers.stream()
                .map(String::trim)
                .filter(n -> !n.isEmpty())
                .map(Phone::new)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        return clientRepository.save(new Client(name.trim(), address, phones));
    }
}
