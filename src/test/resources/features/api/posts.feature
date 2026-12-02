Feature: Consulta de posts en JSONPlaceholder

  Scenario: Obtener la lista de posts correctamente
    Given que consumo el servicio de posts
    When realizo una petición GET al recurso "/posts"
    Then el código de respuesta debe ser 200
    And la respuesta no debe estar vacía
