package com.knf.dev.librarymanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.knf.dev.librarymanagementsystem.exception.NotFoundException;
import com.knf.dev.librarymanagementsystem.model.Publisher;
import com.knf.dev.librarymanagementsystem.repository.PublisherRepository;

@Service
public class PublisherServiceImpl implements PublisherService {
    
    private final PublisherRepository publisherRepository;

    @Autowired
    public PublisherServiceImpl(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    // Implement all methods from PublisherService

    package com.knf.dev.librarymanagementsystem;

    public class PublisherServiceImpl {
        private final PublisherRepository publisherRepository;

        public PublisherServiceImpl(PublisherRepository publisherRepository) {
            this.publisherRepository = publisherRepository;
        }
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

    @Service
    public class PublisherService {

        @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
        public List<Publisher> findAllPublishers() {
            List<Publisher> publishers = publisherRepository.findAll();
            return publishers;
        }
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