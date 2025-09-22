@echo off
chcp 65001 >nul
echo ========================================
echo Spring Boot finsight 自动化部署脚本
echo 端口: 8090 (与开发环境区分)
echo ========================================

REM 检查Docker是否运行
docker info >nul 2>&1
if errorlevel 1 (
    echo [错误] Docker 未运行，请先启动 Docker Desktop
    pause
    exit /b 1
)

echo [1/5] 停止并删除现有容器...
docker stop finsight-sboot-app >nul 2>&1
docker rm finsight-sboot-app >nul 2>&1
if errorlevel 1 (
    echo 容器不存在或已删除，继续执行...
) else (
    echo 容器删除成功
)

echo [2/5] 删除旧镜像...
docker rmi finsight-sboot:0.0.1 >nul 2>&1
if errorlevel 1 (
    echo 镜像不存在或已删除，继续执行...
) else (
    echo 镜像删除成功
)

echo [3/5] 使用Gradle编译项目...
call gradlew clean build
if errorlevel 1 (
    echo [错误] Gradle 编译失败！
    pause
    exit /b 1
)
echo Gradle 编译成功

echo [4/5] 构建Docker镜像...
docker build . -t finsight-sboot:0.0.1
if errorlevel 1 (
    echo [错误] Docker 镜像构建失败！
    pause
    exit /b 1
)
echo Docker 镜像构建成功

echo [5/5] 运行新容器(端口:8090)...
docker run -d --name finsight-sboot-app -p 8090:8080 --network finance-network finsight-sboot:0.0.1
if errorlevel 1 (
    echo [错误] 容器启动失败！
    pause
    exit /b 1
)

echo ========================================
echo 部署完成！
echo 容器名称: finsight-sboot-app
echo 生产环境: http://localhost:8090
echo ========================================

REM 等待2秒让容器启动
timeout /t 2 /nobreak >nul

echo 查看容器日志...
docker logs --tail 20 finsight-sboot-app

echo.
echo 按任意键退出...
pause >nul