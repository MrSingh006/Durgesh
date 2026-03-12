package com.blogApplication.repositories;

import com.blogApplication.entities.Category;
import com.blogApplication.entities.Post;
import com.blogApplication.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Integer> {

    public List<Post> findByUsers(Users users);
    public List<Post> findByCategory(Category category);

    public List<Post> findByPostTitleContaining(String postTitle);

    @Query(value = "select * from post where post_title like :key",nativeQuery = true)
    public List<Post> searchByCustomQuery(@Param("key") String postTitle);
}
