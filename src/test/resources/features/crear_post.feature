# language: es
@CrearPost
Característica: Creación de publicaciones en el CMS
  Como responsable de calidad de software
  Quiero verificar la creación de publicaciones mediante la API REST
  Para confirmar que el servicio responde correctamente

  Escenario: Crear una publicación correctamente
    Dado que está disponible el servicio REST para publicaciones
    Cuando envío una publicación con título "Prueba de Integración BDD", contenido "Validando el envío de posts mediante Serenity BDD" y usuario 1
    Entonces la respuesta debe tener el código HTTP 201
    Y el título de respuesta debe ser "Prueba de Integración BDD"
    Y debe generarse un identificador mayor a cero
