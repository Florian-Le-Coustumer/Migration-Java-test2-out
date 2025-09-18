package com.knf.dev.librarymanagementsystem.service;

import java.util.List;
import com.knf.dev.librarymanagementsystem.Publisher;

public interface PublisherService {

    /**
     * Retrieve and return a list of all Publisher objects.
     * 
     * @return List of all publishers
     */
    List<Publisher> findAllPublishers();

    /**
     * Accept a Long parameter representing the publisher's ID
     * and retrieve and return the corresponding Publisher object.
     * 
     * @param id the ID of the publisher
     * @return the Publisher object
     */
    Publisher findPublisherById(Long id);

    /**
     * Accept a Publisher object as a parameter and create a new publisher entry.
     * 
     * @param publisher the Publisher object to create
     */
    void createPublisher(Publisher publisher);

    /**
     * Accept a Publisher object as a parameter and update the existing publisher entry.
     * 
     * @param publisher the Publisher object to update
     */
    void updatePublisher(Publisher publisher);

    /**
     * Accept a Long parameter representing the publisher's ID
     * and delete the corresponding publisher entry.
     * 
     * @param id the ID of the publisher to delete
     */
    void deletePublisher(Long id);
}