package com.knf.dev.librarymanagementsystem.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfFilter;
import org.springframework.security.web.header.HeaderWriterFilter;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.security.web.util.matcher.RegexRequestMatcher;
import org.springframework.security.web.util.matcher.OrRequestMatcher;
import org.springframework.security.web.util.matcher.AndRequestMatcher;
import org.springframework.security.web.util.matcher.NegatedRequestMatcher;
import org.springframework.security.web.util.matcher.AnyRequestMatcher;
import org.springframework.security.web.util.matcher.MediaTypeRequestMatcher;
import org.springframework.security.web.util.matcher.IpAddressMatcher;
import org.springframework.security.web.util.matcher.ELRequestMatcher;
import org.springframework.security.web.util.matcher.DispatcherTypeRequestMatcher;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilder;
import org.springframework.security.web.util.matcher.ConsumingMediaTypeRequestMatcher.ConsumingMediaTypeRequestMatcherBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilder.ConsumingMediaTypeRequestMatcherBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilderBuilder;

@Service
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;

    public PublisherServiceImpl(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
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
        var publisher = publisherRepository.findById(id)
            .orElseThrow(() -> new NotFoundException(String.format("Publisher not found with ID %d", id)));
        publisherRepository.deleteById(publisher.getId());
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