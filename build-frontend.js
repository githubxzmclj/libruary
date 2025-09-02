const { execSync } = require('child_process');
const fs = require('fs');
const path = require('path');

console.log('正在构建Vue前端项目...');

// 安装依赖
try {
    console.log('安装前端依赖...');
    execSync('npm install', { stdio: 'inherit' });
} catch (error) {
    console.error('依赖安装失败，请检查错误信息。');
    process.exit(1);
}

// 构建前端项目
try {
    console.log('构建前端项目...');
    execSync('npm run build', { stdio: 'inherit' });
} catch (error) {
    console.error('前端构建失败，请检查错误信息。');
    process.exit(1);
}

console.log('前端构建成功！');

// 定义路径
const frontendDist = path.join(__dirname, 'dist');
const springBootStatic = path.join(__dirname, 'src', 'main', 'resources', 'static');

// 清空Spring Boot的static目录
console.log('正在清空Spring Boot的static目录...');
if (fs.existsSync(springBootStatic)) {
    // 递归删除目录中的所有文件
    const files = fs.readdirSync(springBootStatic);
    for (const file of files) {
        const filePath = path.join(springBootStatic, file);
        if (fs.statSync(filePath).isDirectory()) {
            fs.rmSync(filePath, { recursive: true, force: true });
        } else {
            fs.unlinkSync(filePath);
        }
    }
}

// 确保static目录存在
if (!fs.existsSync(springBootStatic)) {
    fs.mkdirSync(springBootStatic, { recursive: true });
}

// 复制前端构建文件到Spring Boot的static目录
console.log('正在将前端构建文件复制到Spring Boot的static目录...');
function copyDirectory(src, dest) {
    const entries = fs.readdirSync(src, { withFileTypes: true });
    
    for (const entry of entries) {
        const srcPath = path.join(src, entry.name);
        const destPath = path.join(dest, entry.name);
        
        if (entry.isDirectory()) {
            fs.mkdirSync(destPath, { recursive: true });
            copyDirectory(srcPath, destPath);
        } else {
            fs.copyFileSync(srcPath, destPath);
        }
    }
}

try {
    copyDirectory(frontendDist, springBootStatic);
} catch (error) {
    console.error('文件复制失败:', error.message);
    process.exit(1);
}

console.log('前端资源已成功集成到Spring Boot项目中！');
console.log('现在可以使用 `mvn spring-boot:run` 命令启动整合后的应用程序。');