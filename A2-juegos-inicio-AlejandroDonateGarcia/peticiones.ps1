# Peticiones de la lección para PowerShell. Uso:
#   .\peticiones.ps1          muestra la lista
#   .\peticiones.ps1 3        ejecuta la petición 3 sobre el juego 1
#   .\peticiones.ps1 3 4      ejecuta la petición 3 sobre el juego 4
param([string]$Numero = "", [string]$Id = "1")
$Api = if ($env:API) { $env:API } else { "http://localhost:8080/api/juegos" }
Set-Location $PSScriptRoot

function Ejecutar([string[]]$Argumentos) {
    Write-Host ("$ curl.exe " + ($Argumentos -join " "))
    & curl.exe @Argumentos
    Write-Host ""
}

$Json = "Content-Type: application/json"
switch ($Numero) {
    "1"  { Ejecutar @("-i", "$Api") }
    "2"  { Ejecutar @("-i", "$Api/$Id") }
    "3"  { Ejecutar @("-i", "-H", $Json, "--data", "@peticiones/juego-nuevo.json", "$Api") }
    "4"  { Ejecutar @("-i", "-X", "PUT", "-H", $Json, "--data", "@peticiones/juego-cambiado.json", "$Api/$Id") }
    "5"  { Ejecutar @("-i", "-H", $Json, "--data", "@peticiones/juego-invalido.json", "$Api") }
    "6"  { Ejecutar @("-i", "-X", "DELETE", "$Api/$Id") }
    "7"  { Ejecutar @("-i", "$Api/999999") }
    "8"  { Ejecutar @("-i", "$Api/$Id/resenas") }
    "9"  { Ejecutar @("-i", "-H", $Json, "--data", "@peticiones/resena-nueva.json", "$Api/$Id/resenas") }
    "10" { Ejecutar @("-i", "-H", $Json, "--data", "@peticiones/resena-invalida.json", "$Api/$Id/resenas") }
    "11" { Ejecutar @("-i", "-H", $Json, "--data", "@peticiones/juego-genero-invalido.json", "$Api") }
    "12" { Ejecutar @("-i", "$Api/-5") }
    "13" { Ejecutar @("-i", "-H", $Json, "--data", "@peticiones/resena-autor-invalido.json", "$Api/$Id/resenas") }
    default {
        Write-Host "1  GET    /api/juegos               listar"
        Write-Host "2  GET    /api/juegos/ID            buscar uno"
        Write-Host "3  POST   /api/juegos               crear (peticiones/juego-nuevo.json)"
        Write-Host "4  PUT    /api/juegos/ID            cambiar (peticiones/juego-cambiado.json)"
        Write-Host "5  POST   /api/juegos               crear con datos no validos"
        Write-Host "6  DELETE /api/juegos/ID            borrar"
        Write-Host "7  GET    /api/juegos/999999        juego que no existe"
        Write-Host "8  GET    /api/juegos/ID/resenas    resenas (solo perfil jpa)"
        Write-Host "9  POST   /api/juegos/ID/resenas    escribir resena (solo perfil jpa)"
        Write-Host "10 POST   /api/juegos/ID/resenas    resena no valida (solo perfil jpa)"
        Write-Host "11 POST   /api/juegos               genero que no cumple la expresion regular"
        Write-Host "12 GET    /api/juegos/-5            id negativo"
        Write-Host "13 POST   /api/juegos/ID/resenas    autor que no cumple la expresion regular (solo perfil jpa)"
    }
}
