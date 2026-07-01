package com.codeit.deokhugamcommon.domain.dashboard.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PeriodType {

    DAILY("DAILY", "?쇨컙"),
    WEEKLY("WEEKLY", "二쇨컙"),
    MONTHLY("MONTHLY", "?붽컙"),
    ALL_TIME("ALL_TIME", "?꾩껜");

    private final String code;
    private final String description;

}