package com.knf.dev.librarymanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import com.knf.dev.librarymanagementsystem.exception.NotFoundException;
import com.knf.dev.librarymanagementsystem.model.Publisher;
import com.knf.dev.librarymanagementsystem.repository.PublisherRepository;

@Service
public class PublisherServiceImpl implements PublisherService {
    private final PublisherRepository publisherRepository;

    public PublisherServiceImpl(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    public void createPublisher(Publisher publisher) {
        // Logic to create a new publisher
        // Handle exceptions
    }

    public void updatePublisher(Publisher publisher) {
        // Logic to update an existing publisher
        // Handle exceptions
    }

    public void deletePublisher(Long publisherId) {
        // Logic to delete a publisher by ID
        // Handle exceptions
    }

    public Publisher getPublisher(Long publisherId) {
        // Logic to retrieve a publisher by ID
        // Handle exceptions
    }

    public List<Publisher> getAllPublishers() {
        // Logic to retrieve all publishers
        // Handle exceptions
    }

    public PublisherServiceImpl(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    @Override
    public void createPublisher(Publisher publisher) {
        publisherRepository.save(publisher);
    }

    @Override
    public void deletePublisher(Long id) {
        var publisher = publisherRepository.findById(id);
        if (publisher.isEmpty()) {
            throw new NotFoundException("Publisher not found with ID " + id);
        }
        publisherRepository.deleteById(publisher.get().getId());
    }

        @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
        @Override
        public List<Publisher> findAllPublishers() {
            return publisherRepository.findAll();
        }

    @Override
    public Publisher findPublisherById(Long id) {
        return publisherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String.format("Publisher not found with ID %d", id)));
    }

    @Override
    public void updatePublisher(Publisher publisher) {
        publisherRepository.save(publisher);
    }
}