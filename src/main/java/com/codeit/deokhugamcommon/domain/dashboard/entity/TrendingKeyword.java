package com.codeit.deokhugamcommon.domain.dashboard.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "trending_keyword")
@IdClass(TrendingKeywordId.class) // 蹂듯빀???대옒??吏??
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString // 濡쒓렇 異붿쟻???꾪빐 異붽?
@Builder // ?대옒???덈꺼濡??대룞?섏뿬 ?앹꽦??肄붾뱶 泥?냼
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TrendingKeyword {

	@Id
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "snapshot_id", nullable = false)
	@ToString.Exclude
	private TrendingKeywordSnapshot snapshot; // ?앸퀎??愿怨?(PK?댁옄 FK)

	@Id
	@Column(name = "ranking", nullable = false)
	private Integer ranking;

	@Column(name = "keyword", nullable = false, length = 50)
	private String keyword;

	@Column(name = "score", nullable = false, precision = 8, scale = 2)
	private BigDecimal score;
}
