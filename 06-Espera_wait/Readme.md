1.¿Por qué se rompe la ejecucion después de un tiempo?


Por un **bloqueo (deadlock)**. Hay 10 asistentes y solo 5 plazas. Cuando no quedan plazas, el asistente que intenta reservar se queda esperando en `wait()`. Solo pueden liberar una plaza los que ya tienen reserva y eligen cancelarla, pero esos también pueden elegir reservar otra vez y quedarse esperando.

Cuando los 10 hilos están en `wait()` y las 5 plazas están ocupadas, nadie puede cancelar ni llamar a `notifyAll()`, así que nadie despierta a nadie. El programa no termina, pero ya no escribe nada más.


2.¿Qué pasaría si en lugar de una probabilidad de 50 50 fuera un 70(ferReserva) 30(cancelar)? ¿Y si fuera al reves las probabilidades?  -> Muestra la porción de código modificada y la salida reultada en cada uno de los 2 casos


Cambia la constante de `Assistent.java`:

```java
private static final double PROBABILITAT_RESERVA = 0.7;   // caso 1: 70% reserva / 30% cancela
private static final double PROBABILITAT_RESERVA = 0.3;   // caso 2: 30% reserva / 70% cancela
```

**Caso 1 (70% reserva / 30% cancela):** las plazas se llenan enseguida y se bloquea antes. En 6 ejecuciones se paró tras 12-19 líneas (con 50%-50% fueron 10-44).

```
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-7 ha fet una reserva. Places disponibles: 3
[...]
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

**Caso 2 (30% reserva / 70% cancela):** casi todos los intentos de cancelar fallan («reserva inexistent»), porque la mayoría no tiene reserva, y las plazas casi nunca llegan a 0, así que tarda mucho más en bloquearse. En 6 ejecuciones se paró tras 84-323 líneas, pero también se bloquea.

```
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
[...]
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```


3.¿Por qué crees que hace falta la lista y no valdría nada más con una variable entera de reservas?


Porque hay que saber **quién** tiene cada reserva. Con un simple contador, un asistente sin reserva podría «cancelar» la de otro y las plazas disponibles podrían superar el máximo de 5. Con la lista, `remove(assistent)` nos dice si estaba (`true`) o no (`false`), y eso permite distinguir entre «ha cancel·lat» y «reserva inexistent». Además, un mismo asistente puede tener varias reservas y la lista las guarda todas.
