package com.teamup.repository;

import java.util.List;
import java.util.Optional;

import com.teamup.model.JoinRequest;

public interface JoinRequestRepository {

    void save(JoinRequest request);

    Optional<JoinRequest> findById(String id);

    List<JoinRequest> findByProjectId(String projectId);
}
