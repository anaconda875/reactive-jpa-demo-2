package com.example.reactive_jpa_demo_2.service;

import com.example.reactive_jpa_demo_2.dto.PostDto;
import com.example.reactive_jpa_demo_2.entity.Post;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface PostService {

  Flux<Post> findAll(String content);

  Mono<Post> findById(UUID id);

  Mono<Post> create(Mono<PostDto> request);

  Mono<Long> count(String title, String content);

  Mono<Boolean> existsById(UUID id);

  Mono<Integer> updateBy(UUID id, String content);

  Mono<?> deleteByTitle(String title);

  Flux<Post> securedByTitle(String title);
}
