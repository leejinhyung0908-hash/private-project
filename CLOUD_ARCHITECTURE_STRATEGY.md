# 클라우드 아키텍처 전략: Frontend → Eureka → Discovery → PlayerController

## 📋 개요

이 문서는 Next.js Frontend에서 Spring Cloud Eureka를 거쳐 API Gateway(Discovery)를 통해 Soccer Service의 PlayerController로 데이터가 이동하는 전체 클라우드 아키텍처 전략을 설명합니다.

## 🏗️ 아키텍처 다이어그램

```
┌─────────────────────────────────────────────────────────────────┐
│                         클라이언트 브라우저                        │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  Next.js Frontend (page.tsx)                            │  │
│  │  - 사용자 입력 처리                                        │  │
│  │  - API 호출 (http://localhost:8081/api/soccer/players)  │  │
│  └──────────────────────────────────────────────────────────┘  │
└───────────────────────────────┬─────────────────────────────────┘
                                │ HTTP Request
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│                    API Gateway Layer                            │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  Discovery Server (Spring Cloud Gateway)                │  │
│  │  Port: 8081 (Host) → 8080 (Container)                   │  │
│  │                                                          │  │
│  │  라우팅 규칙:                                            │  │
│  │  /api/soccer/** → lb://SOCCER                           │  │
│  │  RewritePath: /api/soccer/(.*) → /soccer/$1            │  │
│  └──────────────────────────────────────────────────────────┘  │
└───────────────────────────────┬─────────────────────────────────┘
                                │ Service Discovery Query
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│              Service Discovery Layer (Eureka)                    │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  Eureka Server                                           │  │
│  │  Port: 8761                                              │  │
│  │                                                          │  │
│  │  등록된 서비스:                                           │  │
│  │  - SOCCER (soccer-service:8080)                          │  │
│  │  - USER (user-service:8080)                              │  │
│  │  - COMMON (common-service:8080)                          │  │
│  │  - DISCOVERY (discovery-server:8080)                     │  │
│  │  - CONFIG (config-server:8888)                           │  │
│  └──────────────────────────────────────────────────────────┘  │
└───────────────────────────────┬─────────────────────────────────┘
                                │ Service Resolution
                                │ (Load Balancing)
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│                    Microservice Layer                           │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  Soccer Service                                           │  │
│  │  Port: 8080                                               │  │
│  │  Eureka Service Name: SOCCER                             │  │
│  │                                                          │  │
│  │  ┌────────────────────────────────────────────────────┐  │  │
│  │  │  PlayerController                                  │  │  │
│  │  │  @RequestMapping("/soccer/players")                │  │  │
│  │  │                                                      │  │  │
│  │  │  GET /soccer/players/all                            │  │  │
│  │  │  GET /soccer/players/id/{id}                       │  │  │
│  │  │  POST /soccer/players                               │  │  │
│  │  │  PUT /soccer/players/{id}                          │  │  │
│  │  │  DELETE /soccer/players/{id}                      │  │  │
│  │  └────────────────────────────────────────────────────┘  │  │
│  └──────────────────────────────────────────────────────────┘  │
└───────────────────────────────┬─────────────────────────────────┘
                                │ Database Query
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│                    Database Layer                                │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  PostgreSQL (kroaddy)                                   │  │
│  │  Port: 5432                                              │  │
│  │  Database: kroaddy                                       │  │
│  └──────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
```

## 🔄 데이터 플로우 상세 설명

### 1단계: Frontend 요청 (page.tsx)
```typescript
// 사용자가 버튼 클릭 또는 Enter 키 입력
handleSend() → soccerApi.getPlayers()
  ↓
HTTP GET Request: http://localhost:8081/api/soccer/players/all
```

### 2단계: API Gateway 라우팅 (Discovery Server)
```yaml
# application.yaml 라우팅 규칙
Path: /api/soccer/**
  ↓
URI: lb://SOCCER (Load Balancer를 통한 Eureka 서비스 조회)
  ↓
RewritePath: /api/soccer/players/all → /soccer/players/all
```

**Discovery Server의 역할:**
- 요청 경로 매칭 (`/api/soccer/**`)
- Eureka를 통한 서비스 디스커버리 (`lb://SOCCER`)
- 경로 재작성 (`/api/soccer/players/all` → `/soccer/players/all`)
- CORS 처리
- 로드 밸런싱 (여러 인스턴스가 있는 경우)

### 3단계: 서비스 디스커버리 (Eureka)
```
Discovery Server가 Eureka에 쿼리:
  "SOCCER 서비스의 인스턴스 정보를 알려줘"
  
Eureka 응답:
  Service Name: SOCCER
  Instance: soccer-service:8080
  Status: UP
  IP: 172.x.x.x
  Port: 8080
```

**Eureka의 역할:**
- 서비스 등록 및 관리
- 서비스 인스턴스 상태 모니터링
- 서비스 디스커버리 제공
- Health Check

### 4단계: Microservice 처리 (Soccer Service)
```
HTTP GET /soccer/players/all
  ↓
PlayerController.findAll()
  ↓
PlayerService.findAll()
  ↓
PlayerRepository.findAll()
  ↓
Database Query: SELECT * FROM players
```

### 5단계: 응답 반환
```
Database → PlayerRepository → PlayerService → PlayerController
  ↓
Messenger { code: 200, message: "..." }
  ↓
Discovery Server (Gateway)
  ↓
Frontend (page.tsx)
  ↓
UI 업데이트
```

## 🔧 기술 스택

### Frontend
- **Next.js 14**: React 프레임워크
- **TypeScript**: 타입 안정성
- **Axios**: HTTP 클라이언트

### API Gateway
- **Spring Cloud Gateway**: API 라우팅 및 게이트웨이
- **Reactive Web**: 비동기 처리

### Service Discovery
- **Netflix Eureka**: 서비스 디스커버리 및 등록
- **Load Balancing**: 자동 로드 밸런싱

### Microservice
- **Spring Boot**: 마이크로서비스 프레임워크
- **Spring Data JPA**: 데이터베이스 접근
- **PostgreSQL**: 관계형 데이터베이스

### Containerization
- **Docker**: 컨테이너화
- **Docker Compose**: 멀티 컨테이너 오케스트레이션
- **Spring Cloud Network**: 서비스 간 통신 네트워크

## 📝 구현 세부사항

### 1. Frontend API 호출 (lib/api.ts)
```typescript
export const soccerApi = {
  getPlayers: () => apiClient.get('/api/soccer/players/all'),
  // ...
};
```

### 2. Gateway 라우팅 설정 (discovery/application.yaml)
```yaml
spring:
  cloud:
    gateway:
      routes:
        - id: soccer-service
          uri: lb://SOCCER
          predicates:
            - Path=/api/soccer/**
          filters:
            - RewritePath=/api/soccer/(?<segment>.*), /soccer/$\{segment}
```

### 3. Eureka 서비스 등록 (soccer/application.yaml)
```yaml
eureka:
  client:
    service-url:
      defaultZone: http://eureka:8761/eureka/
    register-with-eureka: true
  instance:
    prefer-ip-address: true
    instance-id: ${spring.application.name}:${server.port}
```

### 4. Controller 엔드포인트 (PlayerController.java)
```java
@RestController
@RequestMapping("/soccer/players")
public class PlayerController {
  @GetMapping("/all")
  public Messenger findAll() {
    // ...
  }
}
```

## 🚀 실행 순서

1. **Eureka Server 시작** (포트 8761)
   - 모든 서비스의 등록소 역할

2. **Soccer Service 시작** (포트 8080)
   - Eureka에 자동 등록
   - Service Name: SOCCER

3. **Discovery Server 시작** (포트 8081)
   - Eureka에 등록
   - API Gateway 역할 시작

4. **Frontend 시작** (포트 3000)
   - API Gateway를 통해 요청 전송

## 🔍 검증 방법

### 1. Eureka Dashboard 확인
```
http://localhost:8761
→ SOCCER 서비스가 등록되어 있는지 확인
```

### 2. API Gateway 라우팅 테스트
```bash
curl http://localhost:8081/api/soccer/players/all
```

### 3. 직접 서비스 호출 테스트
```bash
curl http://localhost:8080/soccer/players/all
```

### 4. Frontend에서 호출
- 브라우저 개발자 도구 → Network 탭
- 요청 URL 확인: `http://localhost:8081/api/soccer/players/all`

## 🎯 장점

1. **단일 진입점**: API Gateway를 통한 중앙화된 접근
2. **서비스 디스커버리**: 동적 서비스 발견 및 로드 밸런싱
3. **확장성**: 마이크로서비스 독립적 확장 가능
4. **유연성**: 서비스 추가/제거 시 자동 반영
5. **보안**: Gateway 레벨에서 인증/인가 처리 가능

## 📌 주의사항

1. **포트 매핑**: Docker 환경에서 호스트 포트와 컨테이너 포트 구분
2. **네트워크**: 모든 서비스가 `spring-cloud-network`에 연결되어야 함
3. **서비스 이름**: Eureka에 등록된 서비스 이름은 대문자로 변환됨 (SOCCER)
4. **경로 재작성**: Gateway의 RewritePath 규칙 확인 필요

## 🔄 다음 단계

1. 인증/인가 추가 (JWT, OAuth2)
2. Circuit Breaker 패턴 (Resilience4j)
3. API Rate Limiting
4. 로깅 및 모니터링 (ELK Stack)
5. 분산 추적 (Zipkin, Jaeger)

