package com.teamup.web;

import com.teamup.matching.MatchingStrategy;
import com.teamup.matching.SkillOverlapStrategy;
import com.teamup.notification.ConsoleNotifier;
import com.teamup.notification.NotificationService;
import com.teamup.repository.*;
import com.teamup.service.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    StudentRepository studentRepository() {
        return new InMemoryStudentRepository();
    }

    @Bean
    ProjectRepository projectRepository() {
        return new InMemoryProjectRepository();
    }

    @Bean
    JoinRequestRepository joinRequestRepository() {
        return new InMemoryJoinRequestRepository();
    }

    @Bean(destroyMethod = "shutdown")
    NotificationService notificationService() {
        return new NotificationService(new ConsoleNotifier());
    }

    @Bean
    MatchingStrategy matchingStrategy() {
        return new SkillOverlapStrategy();
    }

    @Bean
    SearchService searchService(StudentRepository repo) {
        return new SearchService(repo);
    }

    @Bean
    MatchingService matchingService(StudentRepository repo, MatchingStrategy strategy) {
        return new MatchingService(repo, strategy);
    }

    @Bean
    RequestService requestService(JoinRequestRepository repo, NotificationService n) {
        return new RequestService(repo, n);
    }
}
