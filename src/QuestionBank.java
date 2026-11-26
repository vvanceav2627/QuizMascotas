import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class QuestionBank {
    private static final Question [] COLLECTION = {
        new Question(
                "¿Dónde debe afilar sus uñas un gato?",
                "Necesidades diarias del gato",
                new Answer[] {
                        new Answer('A', "En cables eléctricos", false),
                        new Answer('B', "En un rascador", true),
                        new Answer('C', "En la pared de la cocina", false)
                }
        ),
                new Question(
                        "¿Con qué frecuencia conviene cepillar a un gato de pelo corto?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Una vez al año", false),
                                new Answer('B', "Una o dos veces por semana", true),
                                new Answer('C', "Nunca hace falta", false)
                        }
                ),
                new Question(
                        "¿Qué tipo de visita es importante hacer al veterinario?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Solo cuando el gato está enfermo", false),
                                new Answer('B', "Revisiones de salud periódicas", true),
                                new Answer('C', "Nunca, si come bien", false)
                        }
                ),
                new Question(
                        "¿Qué alimento de la lista es tóxico para los gatos?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Pienso de calidad", false),
                                new Answer('B', "Uvas", true),
                                new Answer('C', "Agua fresca", false)
                        }
                ),
                new Question(
                        "¿Qué debe hacer un gato que lleva más de un día sin comer?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Esperar sin preocuparse", false),
                                new Answer('B', "Ofrecerle más comida de la habitual", false),
                                new Answer('C', "Consultar con el veterinario", true)
                        }
                ),
                new Question(
                        "¿Por qué es importante esterilizar a un gato?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Para que engorde", false),
                                new Answer('B', "Para evitar camadas no deseadas y riesgos de salud", true),
                                new Answer('C', "Para que deje de jugar", false)
                        }
                ),
                new Question(
                        "¿Qué conviene hacer con un gato que llega a casa asustado?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Obligarle a explorar la casa", false),
                                new Answer('B', "Darle un espacio tranquilo y tiempo para adaptarse", true),
                                new Answer('C', "Llevarlo de inmediato a todas las habitaciones", false)
                        }
                ),
                new Question(
                        "¿Qué es lo mejor para un gato que se queda solo unas horas?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Comida, agua y un lugar seguro", true),
                                new Answer('B', "Encerrarlo en el baño sin nada", false),
                                new Answer('C', "Darle comida de humanos", false)
                        }
                ),
                new Question(
                        "¿Qué comportamiento indica que un gato está contento?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Esconderse todo el día", false),
                                new Answer('B', "Ronronear y frotarse contra las personas", true),
                                new Answer('C', "Bufar constantemente", false)
                        }
                ),
                new Question(
                        "¿Para qué sirve un microchip en un gato?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Como juguete electrónico", false),
                                new Answer('B', "Para identificarlo si se pierde", true),
                                new Answer('C', "Como tipo de comida", false)
                        }
                ),
                new Question(
                        "¿Cómo se debe mantener la arenera?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Limpiándola con lejía fuerte", false),
                                new Answer('B', "Retirando los restos a diario", true),
                                new Answer('C', "Dejando los restos varios días", false)
                        }
                ),
                new Question(
                        "¿Qué debe pensar una familia antes de adoptar un gato?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Comprar el más caro", false),
                                new Answer('B', "Adoptar varios sin pensarlo", false),
                                new Answer('C', "Su tiempo, espacio y presupuesto", true)
                        }
                ),
                new Question(
                        "¿Por qué es buena idea adoptar en lugar de comprar un gato?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Porque siempre son más baratos", false),
                                new Answer('B', "Porque da una oportunidad a un animal que necesita hogar", true),
                                new Answer('C', "Porque los gatos adoptados no necesitan cuidados", false)
                        }
                ),
                new Question(
                        "¿Qué ayuda a un gato a sentirse seguro en casa?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Un lugar alto o escondite propio", true),
                                new Answer('B', "Ruido constante", false),
                                new Answer('C', "Cambiar los muebles cada día", false)
                        }
                ),
                new Question(
                        "¿Qué tipo de alimento cubre las necesidades nutricionales de un gato?",
                        "Necesidades diarias del gato",
                        new Answer[] {
                                new Answer('A', "Pienso completo para gatos", true),
                                new Answer('B', "Galletas de humanos", false),
                                new Answer('C', "Sobras de la cocina", false)
                        }
                ),

            new Question(
                    "¿Qué hay que hacer cuando un perro se porta mal y muerde por juego?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Castigarlo fuerte", false),
                            new Answer('B', "Redirigir la mordida hacia un juguete", true),
                            new Answer('C', "Ignorarlo siempre", false)
                    }
            ),
            new Question(
                    "¿Cuál es la mejor forma de enseñar la orden 'siéntate'?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Gritarle hasta que obedezca", false),
                            new Answer('B', "Premiarlo justo cuando baja el trasero", true),
                            new Answer('C', "Empujarlo hacia el suelo", false)
                    }
            ),
            new Question(
                    "¿Cuánto tiempo deben durar las sesiones de adiestramiento?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Unas 2 horas seguidas", false),
                            new Answer('B', "Entre 5 y 10 minutos", true),
                            new Answer('C', "Hasta que el perro se canse del todo", false)
                    }
            ),
            new Question(
                    "¿Qué refuerzo funciona mejor en el adiestramiento positivo?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Premios, caricias o elogios inmediatos", true),
                            new Answer('B', "Tirones de la correa", false),
                            new Answer('C', "Gritos y regaños", false)
                    }
            ),
            new Question(
                    "¿Qué deberías hacer si tu perro ladra sin parar por la ventana?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Premiarlo con comida para que se calle", false),
                            new Answer('B', "Reforzar la calma y premiar el silencio", true),
                            new Answer('C', "Dejarlo ladrar hasta que se canse, sin atender nunca", false)
                    }
            ),
            new Question(
                    "¿Qué es la socialización en un cachorro?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Exponerlo de forma positiva a personas, animales y lugares", true),
                            new Answer('B', "Dejarlo solo para que aprenda a estar tranquilo", false),
                            new Answer('C', "Llevarlo solo a parques con muchos perros", false)
                    }
            ),
            new Question(
                    "¿A qué edad suele ser más receptivo un cachorro al aprendizaje?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "A partir de los 5 años", false),
                            new Answer('B', "Entre las 3 y las 14 semanas de vida", true),
                            new Answer('C', "Solo cuando ya es adulto", false)
                    }
            ),
            new Question(
                    "¿Qué significa que un perro tenga 'buena llamada'?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Que ladra cuando suena el teléfono", false),
                            new Answer('B', "Que acude cuando se le llama", true),
                            new Answer('C', "Que obedece solo los gestos de la mano", false)
                    }
            ),
            new Question(
                    "¿Qué hacer si un perro tira de la correa al pasear?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Tirar más fuerte para controlarlo", false),
                            new Answer('B', "Parar y esperar a que afloje la correa antes de avanzar", true),
                            new Answer('C', "Soltarlo para que no tire", false)
                    }
            ),
            new Question(
                    "¿Qué papel tiene la rutina en la educación de un perro?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Ayuda a que entienda qué se espera de él", true),
                            new Answer('B', "No tiene ninguna importancia", false),
                            new Answer('C', "Lo aburre y lo hace desobediente", false)
                    }
            ),
            new Question(
                    "¿Qué debes hacer si tu perro se pone agresivo con otros perros en el parque?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Dejarlo que se defienda solo", false),
                            new Answer('B', "Alejarlo con calma y pedir ayuda a un profesional", true),
                            new Answer('C', "Castigarlo delante de los demás perros", false)
                    }
            ),
            new Question(
                    "¿Qué significa la orden 'quieto' en el adiestramiento?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Que el perro se quede parado hasta recibir otra orden", true),
                            new Answer('B', "Que el perro se tumbe boca arriba", false),
                            new Answer('C', "Que el perro corra en círculos", false)
                    }
            ),
            new Question(
                    "¿Qué conviene hacer si el perro no obedece una orden que ya conoce?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Repetir la orden más alto hasta que obedezca", false),
                            new Answer('B', "Volver a un paso más fácil y reforzar la orden", true),
                            new Answer('C', "Pensar que el perro es desobediente por naturaleza", false)
                    }
            ),
            new Question(
                    "¿Por qué es importante el juego en la vida de un perro?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Porque le ayuda a gastar energía y a sentirse estimulado", true),
                            new Answer('B', "Porque sustituye al paseo diario", false),
                            new Answer('C', "Porque le enseña a no necesitar a sus dueños", false)
                    }
            ),
            new Question(
                    "¿Qué hacer si un perro tiene miedo a los ruidos fuertes?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Obligarlo a acercarse al ruido para que se acostumbre", false),
                            new Answer('B', "Ofrecerle un lugar seguro y exposiciones suaves y graduales", true),
                            new Answer('C', "Reírse de él para que pierda el miedo", false)
                    }
            ),
            new Question(
                    "¿Qué es el 'refuerzo negativo' en el adiestramiento?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Castigar al perro con gritos", false),
                            new Answer('B', "Quitar algo desagradable cuando el perro hace lo correcto", true),
                            new Answer('C', "Premiar cada error que comete", false)
                    }
            ),
            new Question(
                    "¿Qué necesita un perro para portarse bien en casa?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Límites claros, paciencia y coherencia de toda la familia", true),
                            new Answer('B', "Que cada miembro de la familia le dé normas distintas", false),
                            new Answer('C', "Que pueda hacer lo que quiera sin supervisión", false)
                    }
            ),
            new Question(
                    "¿Cuál es la mejor manera de corregir un mal comportamiento?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Corregirlo en el momento en que ocurre y premiar la conducta correcta", true),
                            new Answer('B', "Castigarlo horas después, cuando ya lo ha olvidado", false),
                            new Answer('C', "Ignorar el problema para que se le pase", false)
                    }
            ),
            new Question(
                    "¿Qué papel tiene el veterinario en la educación de un perro?",
                    "Cómo educar a tu perro",
                    new Answer[] {
                            new Answer('A', "Ninguno, eso es solo cosa del adiestrador", false),
                            new Answer('B', "Descartar problemas de salud que puedan causar mal comportamiento", true),
                            new Answer('C', "Solo sirve para vacunar al perro", false)
                    }
            ),
          new Question(
                  "Por què adoptar a un perro adulto puede ser buena opción?",
                  "Cómo educar a tu perro",
                  new Answer[]{
                          new Answer('A', "Porque ya tiene carácter definido y muchos ya están educados", true),
                          new Answer('B', "Porque nunca necesita educación", false),
                          new Answer('C', "Porque siempre es más barato que un cachorro", false)
                  }
          ),
    };
    public static ArrayList<Question> getRandomQuestions(String category, int amount) {
        List<Question> filtered = new ArrayList<>();
        for (Question question : COLLECTION) {
            if (question.getCategory().equals(category)) {
                filtered.add(question);
            }
        }

        Collections.shuffle(filtered);

        if (amount > filtered.size()) {
            amount = filtered.size();
        }
        return new ArrayList<>(filtered.subList(0, amount));
    }



}
