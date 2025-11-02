package com.example.reactive_jpa_demo_2.repository;

import com.example.reactive_jpa_demo_2.entity.Post;
import com.htech.data.jpa.reactive.repository.ReactiveJpaRepository;
import com.htech.data.jpa.reactive.repository.ReactiveJpaSpecificationExecutor;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface PostRepository extends ReactiveJpaRepository<Post, UUID>, ReactiveJpaSpecificationExecutor<Post> {

  @Override
  @Lock(LockModeType.OPTIMISTIC)
  @EntityGraph(attributePaths = {"content"})
  <S extends Post> Flux<S> findAll();

  @Lock(LockModeType.PESSIMISTIC_READ)
  @EntityGraph(attributePaths = {"content"})
  Flux<Post> findByContentOrderByCreatedAtDesc(String content);

  @Query(
        nativeQuery = true,
        value =
            "SELECT id, title, content, created_at, created_by, last_modified_at, last_modified_by " +
                "FROM posts WHERE id = ?1")
    Mono<Post> nativeById(UUID id);

    Mono<Boolean> existsById(UUID id);

    Mono<Long> countByTitleOrContent(String title, String content);

    @Modifying
    @Query("UPDATE Post p SET p.content = ?2 WHERE p.id = ?1")
    @Transactional
    Mono<Integer> update(UUID id, String content);

    @Modifying
    Mono<?> deleteByTitle(String title);

    @Query(
        nativeQuery = true,
        value = """
           SELECT id, title, content, created_at, created_by, last_modified_at, last_modified_by
           FROM posts WHERE created_by = :#{authentication.name} AND title = :title"""
    )
    Flux<Post> nativeByTitleAndAuth(String title);


}
