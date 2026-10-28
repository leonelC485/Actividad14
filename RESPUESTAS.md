-- Provocá los errores y anotá en RESPUESTAS.md qué pasa en cada caso:

1. En el navegador, intentá escribir letras en el campo Edad del formulario.
2. En Bruno, mandá un alta de artista con edad = abc. Bruno sí te deja.
3. En Bruno, mandá un alta de artista con nombre vacío.

1) El navegador me impide ingresar esos tipos de datos ya que en el formulario se puso el tipo de dato que se puede ingresar

2) Bruno nos permite el ingreso de un dato si es por medio de su app lo que nos permite subir datos erroneoas a la BD provocando fallos

3) Al mandar un nombre vacio en bruno, no nos deja ya que habiamos colocado un catch lo que salta el aviso del error 

¿Por qué validar en el Servlet si el formulario no permite escribir letras en la edad?

-- Porque una persona puede enviar datos incorrectos intencionalmente o por error utilizando herramientas externas, como Bruno

1. ¿Por qué editar usa merge y no persist?
2. ¿Por qué eliminar hace un find antes del remove?
3. Al pasar de consola a web, ¿qué cambió y qué no? ¿Por qué?
4. ¿Cuándo se usa forward y cuándo sendRedirect?
5. Si el formulario ya valida los datos, ¿por qué hay que validarlos también en el servidor?
6. Si desde Bruno llega una edad con letras, ¿qué línea de tu código lo maneja? ¿Qué se vería en la web sin ella?

1) merge se utiliza para actualizar los datos de una entidad que ya 
   existe en la base de datos. En cambio, persist se utiliza para guardar 
   una entidad nueva.

2) Eliminar hace un find ya que debe corroborar que esta eliminando 
   el numero que pidieron ya que podria povocar un desatre sino
   
3)Cambia la forma de interactuar con el usuario, pero no las reglas
  que debe de cumplir, ni el acceso a los datos.

  En la consola se ingresan y muestran datos mediante texto, en la web
  se utilizan formularios, JSP y Servlets. Mientras que la lógica y la persistencia 
  siguen encargándose de validar y gestionar los datos para que no falle la pagina.

4) Forward se utiliza cuando buscamos mostrar datos en una pantalla y 
   sendRedirect para poder guardar el dato y q no se pierda al reiniciar

5) Porque por mas que este validado en el formulario hay que personas que 
   por medio de apps de terceros pueden colocar lo que quieran provocando fallas 
   en los sistemas haciendo que fallen 

6)La línea que convierte el texto a un número es:
 
  int edad = Integer.parseInt(request.getParameter("edad"));

  Si recibe letras, se produce una NumberFormatException, que 
  maneja el bloque catch (NumberFormatException e).mostrandole 
  el error en pantalla 