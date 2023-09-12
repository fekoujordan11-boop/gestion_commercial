package com.jas.erp.tierce.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "LOGO_DATA")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LogoData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logo_id;

    private String name;
    private String type;
    private String logoPath;
}
