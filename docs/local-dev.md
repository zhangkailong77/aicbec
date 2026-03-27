# 本地开发启动

## 1. 校验环境版本
```bash
java -version
mvn -v
node -v
pnpm -v
mysql --version
redis-server --version
```

## 2. 启动基础服务
```bash
docker compose -f docker-compose.local-infra.yml up -d
```

## 3. 导入数据库
```bash
mysql -uroot -proot cbec_data < script/docker/cbec_data.sql
```

## 4. 启动后端
```bash
# 方式 A：IDE 直接启动（推荐，开发联调用这个）
# 启动类：boot-server/src/main/java/com/srwasu/server/BootServerApplication.java
# VM options（可选）：-Dspring.profiles.active=dev

# 方式 B：Jar 启动（需要先打包）
mvn clean package -DskipTests
java -jar boot-server/target/boot-server.jar --spring.profiles.active=dev
```

## 5. 启动主前端（srwasu-cbec-web）
```bash
cd srwasu-cbec-web
pnpm install
pnpm dev
```

## 6. 启动报名前端（ui-debug-project，可选）
```bash
cd ui-debug-project
npm install
npm run dev
```
