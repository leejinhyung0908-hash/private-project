@echo off
REM PostgreSQL 컨테이너를 별도로 실행하는 배치 파일

docker run -d ^
  --name kroaddy ^
  --network 251112-hague-spring-eureka-template-main_spring-cloud-network ^
  -p 5432:5432 ^
  -e POSTGRES_USER=kroaddy ^
  -e POSTGRES_PASSWORD=12345678 ^
  -e POSTGRES_DB=kroaddy ^
  -v kroaddy_postgres_data:/var/lib/postgresql/data ^
  --health-cmd="pg_isready -U kroaddy" ^
  --health-interval=10s ^
  --health-timeout=5s ^
  --health-retries=5 ^
  postgres:15-alpine

