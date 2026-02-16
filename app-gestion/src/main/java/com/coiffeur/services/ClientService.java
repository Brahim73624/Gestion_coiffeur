package com.coiffeur.services;

import com.coiffeur.entities.Client;
import com.coiffeur.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Service for managing Client operations
 */
@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    /**
     * Create or update a client
     */
    public Client sauvegarderClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Le client ne peut pas être null");
        }
        return clientRepository.save(client);
    }

    /**
     * Get a client by ID
     */
    public Client obtenirClient(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du client doit être positif");
        }
        return clientRepository.findById(id).orElse(null);
    }

    /**
     * List all clients
     */
    public List<Client> listerTousLesClients() {
        return clientRepository.findAll();
    }

    /**
     * Delete a client
     */
    public void supprimerClient(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du client doit être positif");
        }
        clientRepository.deleteById(id);
    }

    /**
     * Update an existing client
     */
    public Client mettreAJourClient(Long id, Client clientUpdate) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("L'ID du client doit être positif");
        }
        if (clientUpdate == null) {
            throw new IllegalArgumentException("Les données du client ne peuvent pas être null");
        }

        Client existingClient = clientRepository.findById(id).orElse(null);
        if (existingClient == null) {
            return null;
        }

        if (clientUpdate.getNom() != null) existingClient.setNom(clientUpdate.getNom());
        if (clientUpdate.getPrenom() != null) existingClient.setPrenom(clientUpdate.getPrenom());
        if (clientUpdate.getTelephone() != null) existingClient.setTelephone(clientUpdate.getTelephone());
        if (clientUpdate.getEmail() != null) existingClient.setEmail(clientUpdate.getEmail());
        if (clientUpdate.getAdresse() != null) existingClient.setAdresse(clientUpdate.getAdresse());

        return clientRepository.save(existingClient);
    }
}
