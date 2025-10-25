package com.community.jobapp.util;

import com.community.jobapp.dto.JobRequest;
import com.community.jobapp.model.Job;
import java.util.ArrayList;
import java.util.Collections;

public final class JobMapper {

    private JobMapper() {
    }

    public static Job fromRequest(JobRequest request) {
        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setCategory(request.getCategory());
        job.setPrice(request.getPrice());
        job.setUnit(request.getUnit());
        job.setSchedule(request.getSchedule());
        job.setLocation(request.getLocation());
        job.setCity(request.getCity());
        job.setContactName(request.getContactName());
        job.setContactPhone(request.getContactPhone());
        job.setRequireEscrow(request.isRequireEscrow());
        job.setPublisherId(request.getPublisherId());
        job.setTags(copyOrEmpty(request.getTags()));
        job.setImages(copyOrEmpty(request.getImages()));
        return job;
    }

    private static ArrayList<String> copyOrEmpty(java.util.List<String> source) {
        if (source == null || source.isEmpty()) {
            return new ArrayList<>(Collections.emptyList());
        }
        return new ArrayList<>(source);
    }
}
