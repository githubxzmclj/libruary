@echo off

echo 正在构建Vue前端项目...
npm install
if %errorlevel% neq 0 (
    echo 依赖安装失败，请检查错误信息。
    pause
    exit /b 1
)

npm run build
if %errorlevel% neq 0 (
    echo 前端构建失败，请检查错误信息。
    pause
    exit /b 1
)

echo 前端构建成功！

:: 定义路径
set frontendDist=dist
set springBootStatic=src\main\resources\static

:: 清空Spring Boot的static目录
echo 正在清空Spring Boot的static目录...
if exist "%springBootStatic%" (
    rd /s /q "%springBootStatic%"
)

:: 确保static目录存在
md "%springBootStatic%"

:: 复制前端构建文件到Spring Boot的static目录
echo 正在将前端构建文件复制到Spring Boot的static目录...
xcopy "%frontendDist%" "%springBootStatic%" /e /i /y
if %errorlevel% neq 0 (
    echo 文件复制失败，请检查错误信息。
    pause
    exit /b 1
)

echo 前端资源已成功集成到Spring Boot项目中！
echo 正在启动Spring Boot应用程序...
mvn spring-boot:run