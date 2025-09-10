package com.example.CareerCrafterJobPortal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resumes")
public class Resume {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fileName;

   
	private String filePath;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Getters/Setters
    public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
