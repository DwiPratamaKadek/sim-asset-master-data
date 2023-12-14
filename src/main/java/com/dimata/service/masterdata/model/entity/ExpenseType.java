package com.dimata.service.masterdata.model.entity;

import com.dimata.service.masterdata.dto.enums.CommonStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity()
@Table(name = "expense_type")
@Data
public class ExpenseType {

    @Id
    @GeneratedValue(generator = "dimata_id_gen")
    @Column(name = "EXPENSE_TYPE_ID")
    private Long id;

    @NotBlank
    private String name;

    @CreationTimestamp
    @Setter(AccessLevel.NONE)
    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Setter(AccessLevel.NONE)
    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CommonStatus status;
}
