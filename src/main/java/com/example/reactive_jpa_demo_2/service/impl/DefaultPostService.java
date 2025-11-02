package com.example.reactive_jpa_demo_2.service.impl;

import com.example.reactive_jpa_demo_2.dto.PostDto;
import com.example.reactive_jpa_demo_2.entity.Post;
import com.example.reactive_jpa_demo_2.repository.PostRepository;
import com.example.reactive_jpa_demo_2.service.PostService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DefaultPostService implements PostService {

  private final PostRepository repository;

  @Override
  public Flux<Post> findAll(String content) {
    if (content == null || content.isBlank()) {
      return repository.findAll();
    }
    return repository.findByContentOrderByCreatedAtDesc(content);
  }

  @Override
  public Mono<Post> findById(UUID id) {
    return repository.nativeById(id);
  }

  @Override
  @Transactional
  public Mono<Post> create(Mono<PostDto> request) {
    return request.map(this::toEntity).flatMap(repository::save);
  }

  @Override
  public Mono<Long> count(String title, String content) {
    if ((title == null || title.isBlank()) &&
        (content == null || content.isBlank())) {
      return repository.count();
    }
    return repository.countByTitleOrContent(title, content);
  }

  @Override
  public Mono<Boolean> existsById(UUID id) {
    return repository.existsById(id);
  }

  @Override
  public Mono<Integer> updateBy(UUID id, String content) {
    return repository.update(id, content);
  }

  @Override
  public Mono<?> deleteByTitle(String title) {
    return repository.deleteByTitle(title);
  }

  @Override
  public Flux<Post> securedByTitle(String title) {
    return repository.nativeByTitleAndAuth(title);
  }

  private Post toEntity(PostDto req) {
    return Post.builder().title(req.getTitle()).content(req.getContent()).build();
  }

}
