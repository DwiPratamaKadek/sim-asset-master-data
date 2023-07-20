package com.dimata.service.masterdata.core.db;

import com.dimata.service.masterdata.core.rest.CommonParam;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
public class QueryWrapper {
    private final StringBuilder sqlBuilder = new StringBuilder();
    private final List<String> whereQueries = new ArrayList<>();
    private final Map<String, Object> args = new HashMap<>();
    private Page page;
    private Sort sort;

    public QueryWrapper(String selectQuery, CommonParam param) {
        Objects.requireNonNull(selectQuery);
        Objects.requireNonNull(param);

        sqlBuilder.append(selectQuery.trim());
        Optional.ofNullable(param.getPage()).ifPresent(p -> page = p);
    }

    public QueryWrapper(String selectQuery) {
        Objects.requireNonNull(selectQuery);
        sqlBuilder.append(selectQuery).append(" ");
    }

    public void addWhere(String whereQuery, String placeholder, Object value) {
        Objects.requireNonNull(whereQuery);
        Objects.requireNonNull(placeholder);
        Objects.requireNonNull(value);

        whereQueries.add(whereQuery.trim());
        args.put(placeholder, value);
    }

    public String generateQuery() {
        if(!whereQueries.isEmpty()) {
            var joinQuires = String.join(" AND ", whereQueries);
            return sqlBuilder.append(" WHERE ").append(joinQuires).toString();
        }else {
            return sqlBuilder.toString();
        }
    }
}
