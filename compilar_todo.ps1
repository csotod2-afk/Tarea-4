# compilar_todo.ps1
$carpetas = Get-ChildItem -Directory -Filter "Ejercicio_*" | Sort-Object Name

foreach ($carpeta in $carpetas) {
    Write-Host "`n===== Compilando $($carpeta.Name) =====" -ForegroundColor Cyan
    Push-Location $carpeta.FullName

    $archivosJava = Get-ChildItem -Filter "*.java"
    if ($archivosJava.Count -eq 0) {
        Write-Host "  (sin archivos .java, se omite)" -ForegroundColor Yellow
    } else {
        javac *.java
        if ($LASTEXITCODE -eq 0) {
            Write-Host "  OK - compiló correctamente" -ForegroundColor Green
        } else {
            Write-Host "  ERROR en $($carpeta.Name)" -ForegroundColor Red
        }
    }

    Pop-Location
}

Write-Host "`n===== Proceso terminado =====" -ForegroundColor Cyan