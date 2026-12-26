# Formulario de registro con Spring Boot

Aplicación web pequeña en Spring Boot 4 y Thymeleaf: registra usuarios con un formulario, los lista y los filtra por dirección.

## Requisitos

- JDK 17 o superior. Maven no hace falta: se usa el wrapper incluido.

## Cómo ejecutarla

```bash
./mvnw spring-boot:run      # en Windows: mvnw.cmd spring-boot:run
```

Se abre en <http://localhost:8080>.

## Rutas

| Método | Ruta | Qué hace |
| --- | --- | --- |
| GET | `/`, `/index`, `/register` | Muestra el formulario de registro y el filtro |
| POST | `/register` | Valida y guarda el usuario; si hay errores, vuelve al formulario |
| GET | `/list` | Lista todos los usuarios |
| GET | `/userListByDirection?direction=...` | Lista los usuarios con esa dirección exacta, sin distinguir mayúsculas |

Todos los campos son obligatorios. El correo debe tener formato válido, y el teléfono, entre 6 y 20 cifras, espacios, guiones o paréntesis, con `+` inicial opcional.

## Limitaciones

- **Los datos viven en memoria** (`UserDAO`): se pierden al reiniciar.
- **No hay autenticación**: `/list` enseña los datos personales de todos los registrados a cualquiera que abra la URL. Es una demo; no la uses con datos reales sin proteger antes esas rutas.

## Tests

```bash
./mvnw verify
```

GitHub Actions ejecuta el mismo comando en cada push y cada pull request.
