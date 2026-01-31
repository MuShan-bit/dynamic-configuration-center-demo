# 使用Maven官方镜像进行构建
FROM maven:3.9.9-eclipse-temurin-25 AS builder

WORKDIR /app

# 首先复制父pom.xml和starter模块的pom.xml，以确保可以安装依赖
COPY pom.xml .
COPY dynamic-config-center-starter/pom.xml ./dynamic-config-center-starter/pom.xml
COPY dcc-examples/pom.xml ./dcc-examples/pom.xml

# 安装整个项目（包括starter模块）到本地仓库
COPY . .

# 构建整个项目，这将安装starter模块并构建examples
RUN mvn clean install -DskipTests -B

# 运行时使用轻量级JRE镜像
FROM eclipse-temurin:25-jre-alpine

# 设置时区（可选）
ENV TZ=Asia/Shanghai

WORKDIR /app

# 从构建阶段复制dcc-examples的可执行jar包
COPY --from=builder /app/dcc-examples/target/dcc-examples-*.jar app.jar

# 暴露端口
EXPOSE 8080

# 启动应用
ENTRYPOINT ["java", "-jar", "app.jar"]