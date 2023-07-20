package com.dimata.service.masterdata.model.entity.embedded;

import com.dimata.service.masterdata.model.entity.ExpenseType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductExpenseTypeId implements Serializable {
    @Column(name = "XK_PRODUCT_ID")
    private Long productId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EXPENSE_TYPE_ID")
    private ExpenseType expenseType;
}
