package com.dimata.service.masterdata.dto.request;

import com.dimata.service.masterdata.core.db.QueryWrapper;
import com.dimata.service.masterdata.core.rest.CommonParam;
import com.dimata.service.masterdata.dto.enums.CommonStatus;
import io.quarkus.panache.common.Sort;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.StringUtils;
import org.jboss.resteasy.reactive.RestQuery;

@Data
@EqualsAndHashCode(callSuper = true)
public class DocumentParam extends CommonParam {

    @RestQuery
    private String title;

    @RestQuery
    private Long tenantId;

    @RestQuery
    private boolean includeDelete = false;

    public boolean isOneFilled() {
        return StringUtils.isNotBlank(title);
    }

	public QueryWrapper getWrapper() {
		var wrapper = new QueryWrapper("FROM Document d", this);
		wrapper.setSort(Sort.by("d.createdAt").descending());
		if(tenantId != null) {
			wrapper.addWhere("d.tenantId = :tenant", "tenant", tenantId);
		}

		if(StringUtils.isNotBlank(title)) {
			wrapper.addWhere("d.title like :title", "title", "%" + title + "%");
		}

		if(!includeDelete) {
			wrapper.addWhere("d.status <> :status", "status", CommonStatus.DEACTIVATE);
		}

		return wrapper;
	}
}
