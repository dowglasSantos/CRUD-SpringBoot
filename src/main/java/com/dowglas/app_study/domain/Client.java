package com.dowglas.app_study.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_client")
@ToString
@Schema(name="Cliente", description="Cliente")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description="Identificador único")
    private Long id;

    @Column(unique = true, nullable = false, name = "name")
    @Schema(description="Nome", minLength = 1, maxLength=50, nullable = false)
    private String name;

    @Column(unique = true, nullable = false, name = "email")
    @Schema(description="Email", minLength = 1, maxLength=50, nullable = false)
    private String email;
}
