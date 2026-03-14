package com.sai.github_access_report.client;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.sai.github_access_report.model.Collaborator;
import com.sai.github_access_report.model.Repo;

@Component
public class GithubClient {

    @Value("${github.token}")
    private String token;

    @Value("${github.org}")
    private String org;

    private final RestTemplate restTemplate = new RestTemplate();

    // Get all repositories of organization
    public List<Repo> getRepos() {

    	String url = "https://api.github.com/users/" + org + "/repos";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Repo[]> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, Repo[].class);

        return Arrays.asList(response.getBody());
    }

    // Get collaborators for a repo
    public List<Collaborator> getCollaborators(String repoName) {

        String url = "https://api.github.com/repos/" + org + "/" + repoName + "/collaborators";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Collaborator[]> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, Collaborator[].class);

        return Arrays.asList(response.getBody());
    }
}