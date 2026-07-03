package com.codeit.deokhugamcommon.domain.dashboard.entity;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class BatchMetadataId implements Serializable {

	private static final long serialVersionUID = 1L;

	private BatchMetadataType metadataType;
	private PeriodType period;

}
