package com.dimata.service.masterdata.service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

import com.dimata.service.masterdata.dto.BudgetDTO;
import com.dimata.service.masterdata.dto.request.BudgetParam;
import com.dimata.service.masterdata.exception.FormatException;
import com.dimata.service.masterdata.model.body.BudgetCreateBody;
import com.dimata.service.masterdata.model.body.BudgetUpdateBody;
import com.dimata.service.masterdata.model.entity.Budget;
import org.apache.commons.lang3.StringUtils;

import com.dimata.service.masterdata.dto.enums.CommonStatus;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

@ApplicationScoped
public class BudgetRepository implements PanacheRepository<Budget>{

    @Inject
    BudgetRepository budgetRepository;

    // UNTUK CEK INPUTAN REQUEST DARI FE YANG AKAN DI KIRIM KE CREATE INPUTNYA
    public Budget create(@Valid BudgetCreateBody body){
        Objects.requireNonNull(body, "createInput");
        return createInput(body);
    }
    // DI SINI LAH KITA BUAT VALIDASINYA DIA AKAN CEK DULU
    private Budget createInput(BudgetCreateBody input){
            var budget = input.mapToCreate();
            var cekData = budgetRepository.find(
                    "divisionId = ?1 and itemId = ?2",
                    budget.getDivisionId(),
                    budget.getItemId()
            ).firstResultOptional();

            if(cekData.isPresent()) {
                throw new FormatException("Data Sudah ada"+
                        "Devisi ID : " + budget.getDivisionId()+
                        "Items ID : " + budget.getItemId());
            }

            budgetRepository.persist(budget);
            return budget;
    }

    public Budget update(@Valid BudgetUpdateBody body){
        Objects.requireNonNull(body, "updateInput");
        var coa = getById(body.id());
        return updateInput(coa, body);
    }

    public Budget getById(long id){
        return budgetRepository.findById(id);
    }

    private Budget updateInput(Budget budget, BudgetUpdateBody body){
        return body.mapToUpdate(budget);
    }

    public List<Budget> getAll(){
        var panacheQuery = budgetRepository.findAll();
        return panacheQuery.list();
    }


//    public List<BudgetDTO> findAllUsingParameter(BudgetParam parameter, boolean activeOnly) {
//        Objects.requireNonNull(parameter);
//
//        // Start building the query
//        var queryBuilder = new StringBuilder("SELECT new com.dimata.service.masterdata.dto.BudgetDTO(b.id, b.name, b.price, b.divisionId, b.divisionName, b.itemId, b.itemName, b.status,b.periodName,b.accountNumberId) FROM Budget b");
//        var sqlArgs = new HashMap<String, Object>();
//        var whereList = new ArrayList<String>();
//
//        // Check if any parameter is filled
//        if (parameter.isOneFilled()) {
//            // Check for name
//            if (StringUtils.isNotBlank(parameter.getName())) {
//                whereList.add("b.name LIKE :name");
//                sqlArgs.put("name", "%" + parameter.getName() + "%");
//            }
//
//            if(StringUtils.isNotBlank(parameter.getPeriodName())){
//                whereList.add("b.periodName LIKE :periodName");
//                sqlArgs.put("periodName", "%" + parameter.getPeriodName() + "%");
//            }
//
//            // Check for itemId
//            if (parameter.getItemId() != null) {
//                whereList.add("b.itemId = :itemId");  // Ensure this matches the field name in the Budget entity
//                sqlArgs.put("itemId", parameter.getItemId());
//            }
//
//            if(parameter.getAccountNumberId()!=null){
//                whereList.add("b.accountNumberId = :accountNumberId");
//                sqlArgs.put("accountNumberId", parameter.getAccountNumberId());
//            }
//
//            if(parameter.getPrice()!=null){
//                whereList.add("b.price = :price");
//                sqlArgs.put("price", parameter.getPrice());
//            }
//
//            if(parameter.getDivisionId()!=null){
//                whereList.add("b.divisionId = :divisionId ");
//                sqlArgs.put("divisionId",parameter.getDivisionId());
//            }
//        }
//
//        // Check if we need to filter by active status
//        if (activeOnly) {
//            whereList.add("b.status = :status");
//            sqlArgs.put("status", CommonStatus.ACTIVE);
//        }
//
//        // Append WHERE clause if there are conditions
//        if (!whereList.isEmpty()) {
//            queryBuilder.append(" WHERE ").append(String.join(" AND ", whereList));
//        }
//
//        // Build the query
//        var query = queryBuilder.toString();
//        var find = getEntityManager().createQuery(query, BudgetDTO.class);
//
//        // Set parameters
//        sqlArgs.forEach(find::setParameter);
//
//        // Log the final query and parameters
//        System.out.println("Query: " + query);
//        System.out.println("Parameters: " + sqlArgs);
//
//        // Handle pagination
//        if (parameter.getPage() != null) {
//            int pageIndex = parameter.getPage().index;
//            int pageSize = parameter.getPage().size;
//
//            find.setFirstResult(pageIndex * pageSize); // Calculate the starting index
//            find.setMaxResults(pageSize); // Set the maximum number of results to return
//        }
//
//        // Execute the query and return the results
//        return find.getResultList();
//    }

    public List<BudgetDTO> findAllUsingParameter(BudgetParam parameter, boolean activeOnly) {
        Objects.requireNonNull(parameter);

        // Mulai membangun kueri
        var queryBuilder = new StringBuilder("SELECT new com.dimata.service.masterdata.dto.BudgetDTO(b.id, b.name, b.price, b.divisionId, b.divisionName, b.itemId, b.itemName, b.status,b.periodName,b.accountNumberId) FROM Budget b");
        var sqlArgs = new HashMap<String, Object>();
        var whereList = new ArrayList<String>();

        // Periksa apakah ada parameter yang diisi
        if (parameter.isOneFilled()) {
            // Periksa nama
            if (StringUtils.isNotBlank(parameter.getName())) {
                whereList.add("b.name LIKE :name");
                sqlArgs.put("name", "%" + parameter.getName() + "%");
            }

            if (StringUtils.isNotBlank(parameter.getPeriodName())) {
                whereList.add("b.periodName LIKE :periodName");
                sqlArgs.put("periodName", "%" + parameter.getPeriodName() + "%");
            }

            // Periksa itemId
            if (parameter.getItemId() != null) {
                whereList.add("b.itemId = :itemId");
                sqlArgs.put("itemId", parameter.getItemId());
            }

            if (parameter.getAccountNumberId() != null) {
                System.out.println("Account Number ID is set to: " + parameter.getAccountNumberId());
                whereList.add("b.accountNumberId = :accountNumberId");
                sqlArgs.put("accountNumberId", parameter.getAccountNumberId());
            } else {
                System.out.println("Account Number ID is not set.");
            }

            if (parameter.getPrice() != null) {
                whereList.add("b.price = :price");
                sqlArgs.put("price", parameter.getPrice());
            }

            if (parameter.getDivisionId() != null) {
                whereList.add("b.divisionId = :divisionId ");
                sqlArgs.put("divisionId", parameter.getDivisionId());
            }
        }

        // Periksa apakah kita perlu memfilter berdasarkan status aktif
        if (activeOnly) {
            whereList.add("b.status = :status");
            sqlArgs.put("status", CommonStatus.ACTIVE);
        }

        // Tambahkan klausa WHERE jika ada kondisi
        if (!whereList.isEmpty()) {
            queryBuilder.append(" WHERE ").append(String.join(" AND ", whereList));
        }

        // Bangun kueri
        var query = queryBuilder.toString();
        var find = getEntityManager().createQuery(query, BudgetDTO.class);

        // Setel parameter
        sqlArgs.forEach(find::setParameter);

        // Log kueri akhir dan parameter
        System.out.println("Query: " + query);
        System.out.println("Parameters: " + sqlArgs);

        // Tangani paginasi
        if (parameter.getPage() != null) {
            int pageIndex = parameter.getPage().index;
            int pageSize = parameter.getPage().size;

            find.setFirstResult(pageIndex * pageSize); // Hitung indeks awal
            find.setMaxResults(pageSize); // Setel jumlah maksimum hasil yang akan dikembalikan
        }

        // Eksekusi kueri dan kembalikan hasil
        return find.getResultList();
    }







//    public List<BudgetDTO> findAllUsingParameter(String name, CommonStatus status, int page, int limit) {
//        return getEntityManager().createQuery(
//                        "SELECT new com.dimata.service.masterdata.dto.BudgetDTO(b.id, b.name, b.price, b.divisionId, b.divisionName, b.itemId, b.itemName, b.status) " +
//                                "FROM Budget b WHERE LOWER(b.name) LIKE LOWER(:name) AND b.status = :status", BudgetDTO.class)
//                .setParameter("name", "%" + name + "%")
//                .setParameter("status", status)
//                .setFirstResult(page * limit)  // Calculate the starting index based on page number
//                .setMaxResults(limit)           // Set the maximum number of results to return
//                .getResultList();
//    }





}
