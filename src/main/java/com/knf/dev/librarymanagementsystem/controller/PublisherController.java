package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.knf.dev.librarymanagementsystem.service.PublisherService;
import com.knf.dev.librarymanagementsystem.entity.Publisher;

@Controller
public class PublisherController {
    private final PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    public class PublisherController {
        private final PublisherService publisherService;

        public PublisherController(PublisherService publisherService) {
            this.publisherService = publisherService;
        }
    }

    public String createPublisher(Publisher publisher, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-publisher";
        }

        publisherService.createPublisher(publisher);

        model.addAttribute("publisher", publisherService.findAllPublishers());

        return "redirect:/publishers";
    }

    @RequestMapping("/remove-publisher/{id}")
    public String deletePublisher(@PathVariable Long id, Model model) {
        publisherService.deletePublisher(id);
        model.addAttribute("publisher", publisherService.findAllPublishers());
        return "redirect:/publishers";
    }

    @RequestMapping("/publishers")
    public String findAllPublishers(Model model) {
        var publishersList = publisherService.findAllPublishers();
        model.addAttribute("publishers", publishersList);
        return "list-publishers";
    }

    @RequestMapping("/publisher/{id}")
    public String findPublisherById(@PathVariable Long id, Model model) {
        model.addAttribute("publisher", publisherService.findPublisherById(id));
        return "list-publisher";
    }

    @GetMapping("/addPublisher")
    String showCreateForm(Publisher publisher) {
        return "add-publisher";
    }

    @GetMapping("/updatePublisher/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        var publisher = publisherService.findPublisherById(id);
        model.addAttribute("publisher", publisher);
        return "update-publisher";
    }

    @RequestMapping(value = "/publishers/{id}", method = RequestMethod.PUT)
    public String updatePublisher(@PathVariable("id") Long id, Publisher publisher, BindingResult result, Model model) {
        if (result.hasErrors()) {
            publisher.setId(id);
            return "update-publishers";
        }

        publisherService.updatePublisher(publisher);
        model.addAttribute("publisher", publisherService.findAllPublishers());
        return "redirect:/publishers";
    }
}