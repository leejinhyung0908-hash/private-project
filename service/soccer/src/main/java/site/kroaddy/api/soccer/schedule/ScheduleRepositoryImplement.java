package site.kroaddy.api.soccer.schedule;

import com.querydsl.jpa.impl.JPAQueryFactory;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ScheduleRepositoryImplement implements ScheduleRepositoryCustom {
    private final JPAQueryFactory queryFactory;
}
