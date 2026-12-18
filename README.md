# backendTesis

## Configuracion

Define `DB_PASSWORD` en el entorno antes de iniciar la aplicacion o Docker
Compose. Por ejemplo:

```sh
export DB_PASSWORD='replace-with-a-secure-password'
docker network create swapspot_network
docker compose up --build
```

La red `swapspot_network` se crea una sola vez. No guardes contrasenas reales
en archivos versionados.

Ambos servicios requieren el archivo de credenciales de Firebase
`firebase-adminsdk.json` en su directorio `src/main/resources`. Ese archivo no
debe subirse al repositorio.
