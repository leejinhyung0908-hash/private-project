package site.kroaddy.api.soccer.team;

import com.querydsl.jpa.impl.JPAQueryFactory;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TeamRepositoryImplement implements TeamRepositoryCustom {
    private final JPAQueryFactory queryFactory;
}
