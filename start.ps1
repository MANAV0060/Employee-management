$ErrorActionPreference = "Stop"

$rootDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$frontendDir = Join-Path $rootDir "frontend"
$backendDir = Join-Path $rootDir "backend\Employee_Management"
$staticDir = Join-Path $backendDir "src\main\resources\static"

Write-Host "[1/3] Building Angular frontend..." -ForegroundColor Cyan
Push-Location $frontendDir
try {
    if (-not (Test-Path "node_modules")) {
        npm install
    }
    npx ng build --configuration production
} finally {
    Pop-Location
}

Write-Host "[2/3] Bundling frontend into Spring Boot static resources..." -ForegroundColor Cyan
if (Test-Path $staticDir) {
    Remove-Item -Recurse -Force "$staticDir\*"
} else {
    New-Item -ItemType Directory -Force $staticDir | Out-Null
}
Copy-Item -Recurse -Force (Join-Path $frontendDir "dist\user-project\browser\*") $staticDir

Write-Host "[3/3] Starting unified Employee Management Server at http://localhost:8080 ..." -ForegroundColor Green
Push-Location $backendDir
try {
    mvn spring-boot:run
} finally {
    Pop-Location
}
