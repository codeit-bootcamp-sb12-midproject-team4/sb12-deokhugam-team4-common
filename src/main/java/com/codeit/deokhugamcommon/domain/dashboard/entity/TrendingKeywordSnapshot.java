package com.codeit.deokhugamcommon.domain.dashboard.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(
	name = "trending_keyword_snapshot",
	uniqueConstraints = {
		@UniqueConstraint(name = "uq_trending_keyword_snapshot_time", columnNames = {"calculated_at"})
	}
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE) // 鍮뚮뜑 ?⑦꽩??而댄뙆???덉젙?깆쓣 ?꾪빐 異붽?
public class TrendingKeywordSnapshot {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // ?쒖감??PK ?앹꽦?쇰줈 Clustered Index 理쒖쟻??
	@Column(name = "snapshot_id", nullable = false)
	private Long snapshotId;

	@Column(name = "calculated_at", nullable = false)
	private LocalDateTime calculatedAt;
}
