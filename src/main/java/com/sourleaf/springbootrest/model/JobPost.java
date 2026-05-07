package com.sourleaf.springbootrest.model;


import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import org.springframework.stereotype.Component;

import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
@Entity
public class JobPost {

    @Id
    private int postId;

    private String postProfile;

    private String postDesc;


    private int reqExperience;

    @Convert(converter = JsonListConverter.class)
    private List<String> postTechStack;
}
