> Modifica el programa en el que dos personajes se atacan consecutivamente hasta que uno de los dos pierda, para que contenga los siguientes cambios:

- El usuario introducirá el nombre del jugador, que deberá tener 7 caracteres como mucho, y empezar con mayúscula. Si no es así, el programa deberá pedir un nombre hasta que sea correcto.

- El programa pedirá al jugador en cada turno una acción posible. El otro jugador 2 (siempre sin nombre, o con un nombre genérico) será controlado por el propio programa.

- El usuario y los enemigos solo tendrán dos estadísticas: ataque y defensa (se eliminan los ataques y defensas “físico” y “mágico”). Los valores de ambos son aleatorios. Para evitar casos en los que un personaje “cure” al otro al atacarlo, el ataque será un n.º aleatorio entre el 51 y el 100 y la defensa será un n.º aleatorio entre el 1 y el 50. De esta manera garantizamos que la diferencia entre ataque y defensa sea un número positivo, y al restarlo, reducirá la vitalidad siempre.

- Las posibles acciones del jugador son tres: atacar (el daño realizado es la diferencia entre el ataque de quien ataca y la defensa de quien recibe el golpe), defenderse (el atacado sufrirá la mitad del daño calculado y ganará una poción), o usar una poción para curarse (incrementa en 100 la salud). El usuario deberá poder elegir la acción en cada turno. Inicialmente el jugador dispondrá de 3 pociones. Si no le quedan pociones, solo podrá atacar o defenderse.

- Los enemigos únicamente tienen la opción de atacar. Sin embargo, existe un 25% de probabilidad de que puedan ejecutar un golpe crítico al jugador, que hará el doble de daño.

- La vitalidad de cada personaje (jugador o enemigo) empieza siempre en 500.

- Cuando el usuario derrote a un enemigo, aparecerá un nuevo enemigo aleatorio a continuación, así hasta un máximo de 10 enemigos. El “enemigo final” n.º 10 tendrá 2000 de vitalidad y un 40% de probabilidad de hacer críticos.

- En cada turno se deberán mostrar las estadísticas y vitalidad de los dos personajes. La vitalidad se mostrará tanto con un número y también como una barra con asteriscos o símbolos.

- El programa termina cuando el usuario pierde la vida o cuando derrota al enemigo final (en este último caso se felicitará al usuario).

- Cada vez que el usuario derrote a un enemigo, obtendrá experiencia. Puedes hacer que la experiencia sea fija (por ejemplo, cada vez que se derrota a un enemigo, te da 50 XP), o que varíe dependiendo de lo “fuerte” que haya sido el enemigo (por ejemplo, que la experiencia ganada sea 10 veces el n.º de turnos que te haya costado derrotarlo).

- A medida que la experiencia aumente, el jugador aumentará de nivel. Puedes elegir valores fijos para cambiar de nivel (por ejemplo, cada 100 puntos de experiencia) o usar otro criterio (para que así cueste más pasar del nivel 7 al 8 que del 2 al 3).

- Cuando se aumente de nivel, el jugador tendrá cierta bonificación aleatoria en sus estadísticas (por ejemplo, duplicar su ataque, duplicar su defensa, regenerar completamente la vida o regalarle una poción, con un 25% de probabilidad cada una).
