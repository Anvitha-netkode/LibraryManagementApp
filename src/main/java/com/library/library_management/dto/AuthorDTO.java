package com.library.library_management.dto;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;

public class AuthorDTO {
	
    private Long authorId;
    
    @NotBlank(message = "Author name must not be blank")
//    @JsonProperty("name")
    private String authorName;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
//    @NotNull(message = "Birthdate is required")
    @Past(message = "Birthdate must be in the past")
    private LocalDate birthdate;
    
    @NotBlank(message = "Nationality must not be blank")
    private String authorNationality;
    
    private String authorBiography;

    public AuthorDTO() {}
    
    public AuthorDTO(Long authorId, String authorName, LocalDate birthdate, String nationality, String biography) {
        this.authorId = authorId;
        this.authorName = authorName;
        this.birthdate = birthdate;
        this.authorNationality = nationality;
        this.authorBiography = biography;
    }


	public Long getAuthorId() {
		return authorId;
	}

	public void setAuthorId(Long authorId) {
		this.authorId = authorId;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public LocalDate getBirthdate() {
		return birthdate;
	}

	public void setBirthdate(LocalDate birthdate) {
		this.birthdate = birthdate;
	}

	public String getAuthorNationality() {
		return authorNationality;
	}

	public void setAuthorNationality(String nationality) {
		this.authorNationality = nationality;
	}

	public String getAuthorBiography() {
		return authorBiography;
	}

	public void setAuthorBiography(String authorBiography) {
		this.authorBiography = authorBiography;
	}

	@Override
	public String toString() {
		return "AuthorDTO [authorId=" + authorId + ", authorName=" + authorName + ", birthdate=" + birthdate
				+ ", nationality=" + authorNationality + "]";
	}

}

