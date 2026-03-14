package com.sai.github_access_report.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.sai.github_access_report.client.GithubClient;
import com.sai.github_access_report.model.Collaborator;
import com.sai.github_access_report.model.Repo;

@Service
public class AccessService {

    private final GithubClient githubClient;

    public AccessService(GithubClient githubClient) {
        this.githubClient = githubClient;
    }

    public Map<String, List<String>> generateReport(String username,
                                                    String startDate,
                                                    String endDate) {

        Map<String, List<String>> userRepoMap = new HashMap<>();

        // Step 1: Get all repositories from GitHub org
        List<Repo> repos = githubClient.getRepos();

        for (Repo repo : repos) {

            String repoName = repo.getName();

            // Step 2: Get collaborators for each repo
            List<Collaborator> collaborators =
                    githubClient.getCollaborators(repoName);

            for (Collaborator collaborator : collaborators) {

                String user = collaborator.getLogin();

                // Step 3: Filter by username if provided
                if (username == null || username.isEmpty() || user.equalsIgnoreCase(username)) {

                    userRepoMap
                            .computeIfAbsent(user, k -> new ArrayList<>())
                            .add(repoName);
                }
            }
        }

        return userRepoMap;
    }
}