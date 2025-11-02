package com.example.reactive_jpa_demo_2.controller;

import com.example.reactive_jpa_demo_2.dto.PostDto;
import com.example.reactive_jpa_demo_2.entity.Post;
import com.example.reactive_jpa_demo_2.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

  private final PostService service;

  @GetMapping
  public Flux<Post> findAll(@RequestParam(required = false) String content) {
    return service.findAll(content);
  }

  @GetMapping("/{id}")
  public Mono<Post> findById(@PathVariable UUID id) {
    return service.findById(id);
  }

  @PostMapping
  public Mono<Post> create(@RequestBody Mono<PostDto> request) {
    return service.create(request);
  }

  @GetMapping("/quantity")
  public Mono<Long> count(@RequestParam(required = false) String title, @RequestParam(required = false) String content) {
    return service.count(title, content);
  }

  @GetMapping("/{id}/existence")
  public Mono<Boolean> existsById(@PathVariable UUID id) {
    return service.existsById(id);
  }

  @PutMapping("/{id}")
  public Mono<Integer> updateBy(@PathVariable UUID id, String content) {
    return service.updateBy(id, content);
  }

  @DeleteMapping
  public Mono<?> deleteByTitle(String title) {
    return service.deleteByTitle(title);
  }

  @GetMapping("/secured")
  public Flux<Post> securedByTitle(String title) {
    return service.securedByTitle(title);
  }

}
