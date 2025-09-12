package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.Valid;
import com.knf.dev.librarymanagementsystem.service.PublisherService;
import com.knf.dev.librarymanagementsystem.entity.Publisher;

package com.knf.dev.librarymanagementsystem;

import org.springframework.stereotype.Controller;

@Controller
public class PublisherController {
    
    private final PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    package com.knf.dev.librarymanagementsystem;

    public class PublisherController {
        private final PublisherService publisherService;

        public PublisherController(PublisherService publisherServiceParameter) {
            this.publisherService = publisherServiceParameter;
        }
    }

    function createPublisher(Publisher publisher, BindingResult result, Model model) {
        // Check for validation errors
        if (result.hasErrors()) {
            // Return the view name to display the form again
            return "add-publisher";
        }

        // Call the service to create the publisher
        publisherService.createPublisher(publisher);

        // Retrieve all publishers and add to the model
        model.addAttribute("publisher", publisherService.findAllPublishers());

        // Redirect to the publishers list
        return "redirect:/publishers";
    }

        public String deletePublisher(Long id, Model model) {
            publisherService.deletePublisher(id);
            model.addAttribute("publisher", publisherService.findAllPublishers());
            return "redirect:/publishers";
        }

    public String findAllPublishers(Model model) 
    {
        model.addAttribute("publishers", publisherService.findAllPublishers());
        
        return "list-publishers";
    }

    public String findPublisherById(Long id, Model model) {
        var publisherData = publisherService.findPublisherById(id);
        model.addAttribute("publisher", publisherData);
        return "list-publisher";
    }

        @GetMapping("/addPublisher")
        public String showCreateForm(Publisher publisher) {
            return "add-publisher";
        }

        @GetMapping("/updatePublisher/{id}")
        public String showUpdateForm(@PathVariable Long id, Model model) {
            var publisher = publisherService.findPublisherById(id);
            model.addAttribute("publisher", publisher);
            return "update-publisher";
        }

        @RequestMapping("/publishers/update/{id}")
        public String updatePublisher(@PathVariable Long id, 
                                       @ModelAttribute Publisher publisher, 
                                       BindingResult result, 
                                       Model model) {
        
            if (result.hasErrors()) {
                publisher.setId(id);
                return "update-publishers";
            }
        
            publisherService.updatePublisher(publisher);
            model.addAttribute("publisher", publisherService.findAllPublishers());
            return "redirect:/publishers";
        }
}