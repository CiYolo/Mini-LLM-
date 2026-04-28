package com.mini.minillmgateway.entity;

import javax.persistence.*;  // 注意这里是 javax，不是 jakarta
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private Integer level = 1;

    private LocalDateTime createTime = LocalDateTime.now();
}