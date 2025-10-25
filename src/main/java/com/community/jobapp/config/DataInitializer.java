package com.community.jobapp.config;

import com.community.jobapp.dto.JobRequest;
import com.community.jobapp.dto.PostRequest;
import com.community.jobapp.dto.UserRequest;
import com.community.jobapp.service.JobService;
import com.community.jobapp.service.PostService;
import com.community.jobapp.service.UserService;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements ApplicationRunner {

    private final UserService userService;
    private final JobService jobService;
    private final PostService postService;

    public DataInitializer(UserService userService, JobService jobService, PostService postService) {
        this.userService = userService;
        this.jobService = jobService;
        this.postService = postService;
    }

    @Override
    public void run(ApplicationArguments args) {
        var user = userService.create(createUser("乐乐妈", "13800001111", "天府新区", true));
        var user2 = userService.create(createUser("晴天", "13800002222", "锦江区", true));

        jobService.createJob(createJobRequest(
                "周末半日托管",
                "需要一位有经验的宝妈帮忙托管3岁宝宝，提供午餐。",
                "CARE",
                new BigDecimal("120"),
                "次",
                "周六 9:00-13:00",
                "天府新区华阳街道",
                "天府新区",
                user.getId(),
                List.of("托管", "短期", "双语")
        ));

        jobService.createJob(createJobRequest(
                "小学放学接送",
                "需要下午接小学一年级的孩子，送到家即可。",
                "SHUTTLE",
                new BigDecimal("40"),
                "次",
                "工作日 17:30-18:30",
                "锦江区万达广场",
                "锦江区",
                user2.getId(),
                List.of("接送", "长期")
        ));

        postService.create(createPostRequest(user.getId(), user.getNickname(), "天府新区", "recommend",
                "推荐一位临时托管的阿姨，孩子很喜欢，位置在麓山大道附近。"));

        postService.create(createPostRequest(user2.getId(), user2.getNickname(), "锦江区", "resale",
                "闲置绘本一套九成新，可换托管体验券或者积分。"));
    }

    private UserRequest createUser(String nickname, String phone, String city, boolean verified) {
        UserRequest request = new UserRequest();
        request.setNickname(nickname);
        request.setPhone(phone);
        request.setCity(city);
        request.setVerified(verified);
        request.setPremiumMember(false);
        return request;
    }

    private JobRequest createJobRequest(String title,
                                        String description,
                                        String category,
                                        BigDecimal price,
                                        String unit,
                                        String schedule,
                                        String location,
                                        String city,
                                        String publisherId,
                                        List<String> tags) {
        JobRequest request = new JobRequest();
        request.setTitle(title);
        request.setDescription(description);
        request.setCategory(category);
        request.setPrice(price);
        request.setUnit(unit);
        request.setSchedule(schedule);
        request.setLocation(location);
        request.setCity(city);
        request.setPublisherId(publisherId);
        request.setRequireEscrow(true);
        request.setTags(tags);
        request.setImages(Collections.emptyList());
        request.setContactName("平台客服");
        request.setContactPhone("400-800-8800");
        return request;
    }

    private PostRequest createPostRequest(String authorId,
                                          String nickname,
                                          String city,
                                          String category,
                                          String content) {
        PostRequest request = new PostRequest();
        request.setAuthorId(authorId);
        request.setAuthorNickname(nickname);
        request.setCity(city);
        request.setCategory(category);
        request.setContent(content);
        request.setImages(Collections.emptyList());
        return request;
    }
}
