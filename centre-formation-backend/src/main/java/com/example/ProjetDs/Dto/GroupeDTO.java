// GroupeDTO.java
package com.example.ProjetDs.Dto;

import lombok.Data;
import java.util.List;

@Data
public class GroupeDTO {
    private Long id;
    private String code;
    private String nom;
    private Integer capaciteMax;
    private List<String> etudiantsNoms;  // ex: ["Ahmed Ben Ali", "Sara Trabelsi"]
}