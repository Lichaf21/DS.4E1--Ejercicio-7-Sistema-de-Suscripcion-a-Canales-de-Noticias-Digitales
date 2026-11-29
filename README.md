# DS.4E1--Ejercicio-7-Sistema-de-Suscripci-n-a-Canales-de-Noticias-Digitales

## Explicacion y Razonamiento de la Solucion

Para resolver este ejercicio del portal de noticias, aplique el patron Observer con filtrado por categoria o topico, permitiendo que los lectores reciban unicamente los articulos de las tematicas que les interesan.

El razonamiento de la solucion fue el siguiente:

* La clase Noticia: Encapsula la informacion del articulo publicado (titulo, categoria y contenido), cumpliendo con el requisito de transmitir un objeto completo a los observadores.
* La interfaz (ObservadorNoticias): Define el contrato comun mediante el metodo recibirNoticia que acepta un objeto Noticia.
* El Sujeto Central (PortalNoticias): Actua como un gestor de eventos filtrados utilizando un mapa interno que relaciona cada categoria tematica con su lista de usuarios suscritos. Posee metodos para suscribir, desvincular y publicar noticias. Al publicar un articulo, busca unicamente la lista correspondiente a esa clave tematica y notifica a sus integrantes.
* El Observador Concreto (UsuarioLector): Implementa la interfaz para recibir avisos en su bandeja personal segun las categorias a las que se haya suscrito.

De este modo se logra una notificacion selectiva y eficiente donde el sistema central actua como intermediario desacoplado de las preferencias de cada usuario.

![Uploading image.png…]()
