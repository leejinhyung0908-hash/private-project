package site.kroaddy.api.soccer.stadium;

import com.querydsl.jpa.impl.JPAQueryFactory;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class StadiumRepositoryImplement implements StadiumRepositoryCustom {
    private final JPAQueryFactory queryFactory;
}
