#!/usr/bin/env bash
# Peticiones de la lección. Uso:
#   ./peticiones.sh          muestra la lista
#   ./peticiones.sh 3        ejecuta la petición 3 sobre el juego 1
#   ./peticiones.sh 3 4      ejecuta la petición 3 sobre el juego 4
API="${API:-http://localhost:8080/api/juegos}"
ID="${2:-1}"
cd "$(dirname "$0")"

ejecutar() {
  echo "\$ $*"
  "$@"
  echo
}

case "$1" in
  1) ejecutar curl -i "$API" ;;
  2) ejecutar curl -i "$API/$ID" ;;
  3) ejecutar curl -i -H "Content-Type: application/json" --data @peticiones/juego-nuevo.json "$API" ;;
  4) ejecutar curl -i -X PUT -H "Content-Type: application/json" --data @peticiones/juego-cambiado.json "$API/$ID" ;;
  5) ejecutar curl -i -H "Content-Type: application/json" --data @peticiones/juego-invalido.json "$API" ;;
  6) ejecutar curl -i -X DELETE "$API/$ID" ;;
  7) ejecutar curl -i "$API/999999" ;;
  8) ejecutar curl -i "$API/$ID/resenas" ;;
  9) ejecutar curl -i -H "Content-Type: application/json" --data @peticiones/resena-nueva.json "$API/$ID/resenas" ;;
  10) ejecutar curl -i -H "Content-Type: application/json" --data @peticiones/resena-invalida.json "$API/$ID/resenas" ;;
  11) ejecutar curl -i -H "Content-Type: application/json" --data @peticiones/juego-genero-invalido.json "$API" ;;
  12) ejecutar curl -i "$API/-5" ;;
  13) ejecutar curl -i -H "Content-Type: application/json" --data @peticiones/resena-autor-invalido.json "$API/$ID/resenas" ;;
  *)
    echo "1  GET    /api/juegos               listar"
    echo "2  GET    /api/juegos/ID            buscar uno"
    echo "3  POST   /api/juegos               crear (peticiones/juego-nuevo.json)"
    echo "4  PUT    /api/juegos/ID            cambiar (peticiones/juego-cambiado.json)"
    echo "5  POST   /api/juegos               crear con datos no válidos"
    echo "6  DELETE /api/juegos/ID            borrar"
    echo "7  GET    /api/juegos/999999        juego que no existe"
    echo "8  GET    /api/juegos/ID/resenas    reseñas (solo perfil jpa)"
    echo "9  POST   /api/juegos/ID/resenas    escribir reseña (solo perfil jpa)"
    echo "10 POST   /api/juegos/ID/resenas    reseña no válida (solo perfil jpa)"
    echo "11 POST   /api/juegos               género que no cumple la expresión regular"
    echo "12 GET    /api/juegos/-5            id negativo"
    echo "13 POST   /api/juegos/ID/resenas    autor que no cumple la expresión regular (solo perfil jpa)"
    ;;
esac
