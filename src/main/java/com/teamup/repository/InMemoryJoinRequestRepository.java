package com.teamup.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.teamup.model.JoinRequest;

public class InMemoryJoinRequestRepository implements JoinRequestRepository {

    private final Map<String, JoinRequest> requests = new ConcurrentHashMap<>();

    @Override
    public void save(JoinRequest request) {
        requests.put(request.getId(), request);
    }

    @Override
    public Optional<JoinRequest> findById(String id) {
        return Optional.ofNullable(requests.get(id));
    }

    @Override
    public List<JoinRequest> findByProjectId(String projectId) {
        List<JoinRequest> result = new ArrayList<>();
        for (JoinRequest r : requests.values()) {
            if (r.getProject().getId().equals(projectId)) {
                result.add(r);
            }
        }
        return result;
    }
}
