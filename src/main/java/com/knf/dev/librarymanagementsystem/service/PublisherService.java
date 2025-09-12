package com.knf.dev.librarymanagementsystem.service;

import java.util.List;
import com.knf.dev.librarymanagementsystem.entity.Publisher;

package com.knf.dev.librarymanagementsystem;

import java.util.List;

public interface PublisherService {

    List<Publisher> findAllPublishers();

    Publisher findPublisherById(Long id);

    void createPublisher(Publisher publisher);

    void updatePublisher(Publisher publisher);

    void deletePublisher(Long id);
}