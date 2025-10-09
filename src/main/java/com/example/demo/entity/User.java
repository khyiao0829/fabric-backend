package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String email;

  @Column(nullable = false)
  private String password;

  @Column(nullable = false)
  private String username;

  @Column(nullable = false)
  private String role = "USER";

  @Column(nullable = false)
  private boolean enabled = false;

  // getter/setter 전부
  public Long getId(){ return id; }
  public String getEmail(){ return email; }
  public void setEmail(String email){ this.email = email; }
  public String getPassword(){ return password; }
  public void setPassword(String password){ this.password = password; }
  public String getUsername(){ return username; }
  public void setUsername(String username){ this.username = username; }
  public String getRole(){ return role; }
  public void setRole(String role){ this.role = role; }
  public boolean isEnabled(){ return enabled; }
  public void setEnabled(boolean enabled){ this.enabled = enabled; }
}
