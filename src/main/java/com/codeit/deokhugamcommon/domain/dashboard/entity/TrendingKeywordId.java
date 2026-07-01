package com.codeit.deokhugamcommon.domain.dashboard.entity;

import java.io.Serializable;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@EqualsAndHashCode
public class TrendingKeywordId implements Serializable {

	// ??쭅?ы솕 ?덉젙?깃낵 寃쎄퀬 ?쒓굅瑜??꾪븳 踰꾩쟾 ID 紐낆떆
	private static final long serialVersionUID = 1L;

	private Long snapshot;
	private Integer ranking;
}
