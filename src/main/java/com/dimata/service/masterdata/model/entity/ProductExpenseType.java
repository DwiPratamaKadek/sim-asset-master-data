package com.dimata.service.masterdata.model.entity;

import com.dimata.service.masterdata.model.entity.embedded.ProductExpenseTypeId;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "product_expense_type")
@Data
public class ProductExpenseType {

    @EmbeddedId
    private ProductExpenseTypeId id;

    @NotBlank
    @Column(name = "XK_PRODUCT_NAME")
    private String productName;
}
