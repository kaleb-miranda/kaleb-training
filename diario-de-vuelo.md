# Diario de Entrenamiento de Kaleb Uriel Miranda Cadena

Inicio: 13 de septiembre de 2026

---

## Sesión 1 - 13 de septiembre de 2026

**Tema trabajado:** Fase 0 (Diagnóstico) — Ejercicio 3: detección de duplicados sin `Set` y sin ordenar.

**Aprendizaje principal:** Conteo de frecuencias: usar el *valor* como *índice* de un arreglo de tamaño fijo (`contador[numero - 1]++`) para detectar duplicados en `O(n)`, en lugar de comparar todos contra todos (`O(n²)`). Trade-off espacio↔tiempo.

**Dificultad o error más relevante:** Confundir el arreglo de entrada con el arreglo contador; y al verbalizar, creer que el incremento era condicional cuando en realidad va **fuera** del `if` (se ejecuta siempre).

**Lección clave (escrita por Kaleb):** «Aprendí a ver cómo funciona internamente un Set (cómo "recuerda" lo ya visto) y a medir la complejidad de un algoritmo — que el crecimiento sea lineal.» *(Precisión del mentor: no fue un Set literal sino su mecanismo, y Big O mide el crecimiento, no exige linealidad.)*

**Commit:** [sin repositorio Git aún — Fase 0.5]

**Próximo paso:** Completar Ejercicios 1 (descomposición), 2 (lectura de API) y 4 (diseño) del diagnóstico.

**Clases creadas:** `fase0_diagnostico/ejercicios/EjemploConteoLetras.java` (análogo) y `fase0_diagnostico/ejercicios/DuplicadosSinSet.java` (solución).

---

## Sesión 2 - 8 de octubre de 2026

**Tema trabajado:** Fase 0 (Diagnóstico) — Ejercicio 1: descomposición del sistema de facturación (1 millón/día).

**Aprendizaje principal:** Descomponer un requisito de negocio en componentes con responsabilidades claras: ingestion (API + bucket + XML), validación de formato, deduplicación, detección de anomalías (monto vs historial del proveedor), almacenamiento separado y revisión manual. Aplicó el `HashSet` como "memoria de lo ya visto" para llaves arbitrarias.

**Dificultad o error más relevante:** (1) Primer intento: descartó el requisito de "montos sospechosos" para facilitar el problema y esquivó la escala de 1M/día. (2) En el diagrama final: regresión — escribió "nombre" en vez de "UUID" como llave de dedup, contradiciendo su propio acierto previo. (3) Asumió el "monto máximo histórico" como catálogo estático, cuando es un valor derivado que cambia.

**Lección clave (escrita por Kaleb):** «Aprendí a formar buenos hábitos si quiero resultados prontos y firmes — aplica al software y a la vida — y a pasar problemas reales a la abstracción de la programación.»

**Commit:** [sin repositorio Git aún — Fase 0.5]

**Próximo paso:** Ejercicio 1 APROBADO (descomposición lograda). Siguiente: Ejercicio 2 (lectura de API) y Ejercicio 4 (diseño de biblioteca).

**Conexión clave:** La deduplicación de facturas es el mismo problema que el Ejercicio 3, pero con UUIDs (llaves ilimitadas) → `HashSet`/índice único, en lugar del arreglo de 1000 casillas.

---

## Sesión 3 - 9 de octubre de 2026

**Tema trabajado:** Fase 0 (Diagnóstico) — Ejercicio 2: lectura de API (`Stream.reduce`).

**Aprendizaje principal:** Leer la firma de un método distinguiendo identidad vs sin identidad: `reduce(BinaryOperator)` devuelve `Optional` (puede no haber resultado), mientras que `reduce(identity, accumulator, combiner)` devuelve un valor directo (siempre hay resultado, partiendo del identity). Ejemplos: sumar → identity `0`; concatenar → identity `""`; máximo → sin identity.

**Dificultad o error más relevante:** Entró en cero con genéricos/Streams (material de Fase 3, esperado). Primer intento no distinguía las firmas. Confundió cuándo usar la Firma A: propuso "sumar", que en realidad usa la B (identity = 0). Lo corrigió con el ejemplo del máximo (sin identity).

**Lección clave (escrita por Kaleb):** «Hoy aprendí que `Stream.reduce` tiene una versión simple que devuelve `Optional<T>` (reducir al mismo tipo, sin valor inicial) y una versión más general con identity, accumulator y combiner para cambiar de tipo, tener valor por defecto y soportar reducción paralela.»

**Commit:** [sin repositorio Git aún — Fase 0.5]

**Próximo paso:** Ejercicio 4 (diseño del sistema de biblioteca con préstamos, devoluciones, multas y reservas). Balance: 3 de 4.

---

## Sesión 4 - 12 de octubre de 2026

**Tema trabajado:** Fase 0 (Diagnóstico) — Ejercicio 4: diseño del sistema de biblioteca (préstamos, devoluciones, multas, reservas).

**Aprendizaje principal:** Modelado entidad-relación. Distinguir título (Libro) de copia física (Copia/Ejemplar). Reconocer la transacción (Préstamo) como entidad central, no como verbo. Normalizar (Préstamo referencia a Copia, no a Libro). Modelar ciclo de vida con estados: activo → vencido/renovado → devuelto/perdido → cerrado.

**Dificultad o error más relevante:** Primeros intentos narraban el proceso en vez de modelar entidades. Omitió "reservas" (requisito) y "préstamo" (entidad central), llamándola "ficha". Pegó la Multa al Usuario en vez del Préstamo. Lo corrigió todo en el intento final.

**Lección clave (escrita por Kaleb):** «Aprendí a pensar lógicamente — es decir, a abstraer un sistema del mundo real a la lógica de software utilizando entidades, clases y objetos.»

**Commit:** [sin repositorio Git aún — Fase 0.5]

**Próximo paso:** FASE 0 COMPLETADA (4/4). Siguiente: Fase 0.5 — Git y terminal.

---

## CIERRE DE FASE 0 — DIAGNÓSTICO COMPLETO

**Resultado:** 4/4 ejercicios aprobados.

- **Ejercicio 3 (lógica):** construyó solución O(n) correcta, con guía. Bien en razonamiento con pistas.
- **Ejercicio 1 (descomposición):** logró descomponer en 6 componentes. Tendencia a descartar requisitos y esquivar la escala (corregida).
- **Ejercicio 2 (lectura de API):** entró en cero, aprendió rápido; distinguió identidad vs sin identidad. Genéricos/Streams = material Fase 3.
- **Ejercicio 4 (diseño):** pasó de narrar a un modelo entidad-relación profesional (6 entidades, normalización, ciclo de vida).

**Perfil confirmado:** enseñable, honesto, mejora fuerte dentro de una misma sesión. Brechas a trabajar: disciplina de requisitos, genéricos/API, formalización de modelos (Fases 1.5, 2, 3).

---

## NOTA DE CONTEXTO — 12 de octubre de 2026

**Meta real (motivación):** Kaleb trabaja en BBVA como externo (consultora) y debe aprobar la certificación interna **APX** para permanecer. Fecha estimada: **julio/agosto de 2027** (~40 semanas desde hoy).

**Contexto técnico:** En BBVA usan una versión modificada de Spring (sin anotaciones, o no todas). El examen APX es de nivel Java senior: incluye lectura de "código revuelto" (comprensión de código ajeno), estructuras de datos, concurrencia.

**Implicación para el plan:** El curriculum (~39-49 semanas) cabe en el plazo. Enfatizar: lectura de código ajeno (Fase 2), internals de colecciones (Fase 1.5), concurrencia (Fase 3), Spring Core sin anotaciones (Fases 5-6).

**Advertencia del mentor:** tendencia al "vibecoding" por deadlines cortos. Riesgo directo para el examen (que evalúa comprensión, no memorización).

---

## ANÁLISIS DEL EXAMEN APX — 12 de octubre de 2026

Revisado `estudio_con_clave.md` (254 preguntas de la Certificación APX).

**Composición del examen:**
- ~80-85% Java estándar nivel certificación (estilo OCA/OCP): POO (herencia, overriding, abstract, constructores), excepciones (try/catch/finally), Strings (== vs equals, intern, inmutabilidad), control de flujo, colecciones (List/Set/Map, Comparable/Comparator), genéricos, concurrencia (Thread, synchronized, wait/notify, yield), Streams/lambdas (filter, distinct, equals/hashCode), patrones (Singleton), Maven.
- ~15-20% tooling interno BBVA/APX: CLI "apx" (apx init, apx send req), "du-lib" (deployment unit library), apx.yaml, config.yaml.

**Mapeo al curriculum:**
- Parte Java → Fases 1, 1.5, 2, 3 (ya cubiertas por el plan; solo afinar énfasis).
- Parte APX (CLI, deployment units) → NO está en el plan; memorización de tooling interno que Kaleb estudia por su cuenta (documentación BBVA). Es la parte fácil (memoria) vs la difícil (Java, comprensión).

**Énfasis a reforzar (temas recurrentes):**
- Strings: == vs equals, interning, inmutabilidad (~4 apariciones).
- try/catch/finally: orden exacto de ejecución.
- Overriding: visibilidad y tipos de retorno.
- Concurrencia borde: wait/notify, Thread.yield.
- Colecciones + Comparable/Comparator.
- Streams + equals/hashCode + distinct.

**Estrategia ética acordada:** usar el examen como brújula de TEMAS (calibrar qué drill), no como banco de respuestas memorizadas. La meta es comprensión, no memorización.

---

## Sesión 5 - 14 de octubre de 2026

**Tema trabajado:** Fase 0.5 (Git y terminal) — fundamentos de Git.

**Aprendizaje principal:** Modelo de tres áreas (directorio de trabajo → staging → historial) y flujo básico: `init`, `status`, `add`, `commit`, `log`. `.gitignore` con criterio (basura de compilación + material confidencial). Conventional commits y `git commit --amend`.

**Dificultad o error más relevante:** Primer commit con mensaje "mi primer commit" (sin formato conventional commit); se corrigió con `--amend`.

**Lección clave (escrita por Kaleb):** «Aprendí qué es Git, quién lo creó y para qué sirve, los primeros comandos básicos y los formatos de commit — que no debe ser un comentario a la deriva.»

**Commit:** `f147898` — `chore: inicializar repositorio con estructura base y ejercicios de diagnóstico`

**Próximo paso:** `git diff`, `branch`/`merge`, crear repo en GitHub y hacer `push`. Script bash de logs (entregable de Fase 0.5).

**Lección de ética profesional:** El `.gitignore` no solo protege el repo de basura; protege el empleo de filtrar material confidencial (`estudio_con_clave.md` de BBVA NO debe subirse a un repo público).

---

## Sesión 6 - 15 de octubre de 2026

**Tema trabajado:** Fase 0.5 (Git y terminal) — `diff`, ramas (`branch`/`switch`/`merge`) y script bash de logs.

**Aprendizaje principal:** Pipeline Unix (`grep -E` con regex → `awk` → `sort` → `uniq -c` → `sort -nr` → `head`). Crear script `.sh` con shebang `#!/bin/bash` + `chmod +x` + ejecutar con `./`. Flujo de ramas: crear rama → commit → merge **fast-forward** (cuando master no se movió, solo "alcanza" a la rama, sin commit de merge). Conectó el flujo con el mundo real: feature → (PR) → master → producción (GitHub Flow).

**Dificultad o error más relevante:** Confundió "pegar comandos en la terminal" con "crear un archivo de script" (el archivo no existía → `chmod` falló). Typo en `git add analizar_log.sh` (corregido por sí mismo leyendo el error).

**Lección clave (escrita por Kaleb):** «Hoy aprendí a moverme entre ramas, crear ramas y las buenas prácticas para nombrar cada una de ellas, además de comandos como `git diff` para ver qué cambios hubo en específico, y los primeros comandos en bash para hacer scripts de automatización.»

**Commit:** `d0307e3` — `feat: se añaden primero scripts al repositorio`

**Próximo paso:** Crear repo en GitHub, `push`, Pull Request y code review. Conflictos de merge (cuando ambas ramas tienen commits propios). `.gitattributes` para CRLF/LF.

**Nota de ética:** Preguntó si la automatización "sirve para hackear". Se le enseñó: las herramientas son neutrales (como un cuchillo); lo que define al profesional es la autorización y el daño. Su habilidad se pagará para proteger sistemas, no para romperlos.

---

## Sesión 7 - 16 de octubre de 2026

**Tema trabajado:** Fase 0.5 (Git y terminal) — GitHub: repo remoto, `remote add`, `push`.

**Aprendizaje principal:** Verificación de seguridad antes de subir (`git ls-files` para confirmar que el `.gitignore` excluye el material confidencial). `git remote add origin <url>` + `git push -u origin master`. Portafolio público en GitHub: `https://github.com/kaleb-miranda/kaleb-training`.

**Dificultad o error más relevante:** Sin dificultades significativas.

**Lección clave (escrita por Kaleb):** «El día de hoy aprendí a subir proyectos a la nube (GitHub), además de comandos para usar el repositorio remoto, y a listar lo que tenemos en el repositorio local.»

**Commit:** `docs: se actualiza diario de vuelo` + push a GitHub.

**Próximo paso:** Pull Request y code review. Conflictos de merge (cuando ambas ramas tienen commits propios). Más comandos de terminal: `sed`, `find`, `curl`, `ssh`.

**Hito:** Fase 0.5 — AMBOS entregables completados (repo en GitHub + script bash de logs).

---

## Sesión 8 - 19 de octubre de 2026

**Tema trabajado:** Fase 0.5 (Git) — Pull Request y code review (flujo completo).

**Aprendizaje principal:** Flujo completo de PR: branch → commit → push → PR en GitHub → merge → pull. Limpieza de ramas muertas (`git branch -d`, borrado seguro vs `-D`). `.gitattributes` con `* text=auto` para normalizar saltos de línea (CRLF/LF).

**Dificultad o error más relevante:** Sin dificultades significativas.

**Lección clave (escrita por Kaleb):** «Aprendí a hacer pull request a mi repositorio remoto para que otro dev o tech lead lo apruebe después de su revisión, además de crear una rama remota para poder mergearla.»

**Commit:** `811b49d` (docs diario) + `497c342` (gitattributes) + merge `2dd2c0f`.

**Próximo paso:** FASE 0.5 esencialmente completa. Siguiente: **Fase 1 (Java puro — lógica, colecciones, algoritmos)**. Conflictos de merge se cubrirán cuando ocurran naturalmente.

**Hito:** Fase 0.5 COMPLETA (Git + GitHub + script bash + PR y code review).

---

## Sesión 9 - 5 de noviembre de 2026

**Tema trabajado:** Fase 1 (Java puro) — Strings: String pool, `==` vs `equals`, `intern()`, inmutabilidad.

**Aprendizaje principal:** Strings inmutables (todos los métodos `concat`/`toUpperCase`/`replace` crean un String nuevo; si no se asigna, se desecha). String pool: literales reutilizan el mismo objeto. `==` compara referencia, `equals` compara contenido. `intern()` devuelve la referencia canónica del pool.

**Dificultad o error más relevante:** Falló la predicción de inmutabilidad (predijo "hola mundo" en vez de "hola"); error valioso — lo corrigió entendiendo que el resultado se desecha si no se asigna. Gap de 17 días (19 oct → 5 nov) por trabajo en BBVA (instalaciones a producción), no por hueva.

**Lección clave (escrita por Kaleb):** «Aprendí la inmutabilidad de los Strings, así como algunos de sus métodos.»

**Commit:** `3515a52` (docs diario) + `22743b2` (feat strings).

**Próximo paso:** `StringBuilder` (mutable vs inmutable) y concatenación en bucles. **Práctica paralela obligatoria: 30 min diarios de LeetCode** (empezar con ejercicios de strings).

**Nota:** Fase 1 iniciada. El tema de Strings (el más repetido en el APX) quedó dominado.

---

## Sesión 10 - 7 de noviembre de 2026

**Tema trabajado:** Fase 1 (Java puro) — repaso de Strings, Javadoc, `StringBuilder` vs `String`, ejercicio LeetCode Palindrome.

**Aprendizaje principal:** `StringBuilder` es mutable (`append` en el sitio → O(n)), mientras que `String` es inmutable (`+=` crea un String nuevo copiando todo → O(n²) en bucles). Javadoc para documentar enfoque + complejidad. `package` = nombre lógico (NO la ruta de carpetas; `src/main/java/` no forma parte del package).

**Dificultad o error más relevante:** (1) Resistencia a documentar — argumentó que el `.md` era "redundante" y "no es Java"; se llegó a compromiso: Javadoc en vez de `.md` aparte. (2) Dijo "listo" sin haber hecho el trabajo (no guardó cambios en VS Code). Lección impartida: "listo" ≠ "hecho", y guardar (`Ctrl+S`) antes de tocar Git. (3) Escribió mal el `package` (`main.java.` prefix) confundiendo ruta con nombre lógico.

**Lección clave (escrita por Kaleb):** «Aprendí acerca de la clase StringBuilder, que es mutable y no llena la memoria de Strings nuevos cuando se concatena algo nuevo.»

**Commit:** `cbeabdf` + `3e0e9d9` (ejercicio LeetCode corregido).

**Próximo paso:** Continuar Fase 1 — profundizar colecciones (`List`, `Set`, `Map`) y más práctica LeetCode (30 min/día). El tema de concatenación en bucles quedó entendido.

---

## Sesión 11 - 7 de noviembre de 2026

**Tema trabajado:** Fase 1 (Java puro) — colecciones (teoría: `List`, `Set`, `Map`, `Queue`) y `HashMap` (vía TwoSum).

**Aprendizaje principal:** `HashMap` = arreglo + función hash → acceso O(1). Distinción `Map` (pares clave→valor) vs `Set` (elementos únicos; "un Set es un Map sin valores"). Patrón de nombres de colecciones: PREFIJO (Hash/Tree/Linked = mecanismo) + SUFIJO (Map/Set/List = familia).

**Dificultad o error más relevante:** Confusión entre `Map` y `Set` por el parecido de nombres; resuelta con el patrón prefijo/sufijo.

**Feedback del alumno (importante):** Kaleb expresó que sentía "juicio" en vez de "enseñanza": *"no veo enseñanza real, solo me juzgas... un maestro da teoría, enseña y ponemos en práctica."* Feedback válido y atendido.

**Recalibración del mentor:** Se ajustó el método pedagógico. Se estaba sobre-aplicando la técnica Socrática (forzar a adivinar) en detrimento de la teoría clara. Nuevo método: **TEORÍA → PRÁCTICA → REVISIÓN** (teoría por capas primero, luego práctica, luego revisión sin juicio).

**Lección clave (escrita por Kaleb):** «Aprendí acerca de las colecciones disponibles como HashMap, HashSet, ArrayList, entre otras. Espero mañana poder poner en práctica las que se usan normalmente en el mundo laboral.»

**Commit:** `418b478` (reorganización `LeetCodes/` + ejercicio TwoSum).

**Próximo paso:** Práctica en código de las 3 familias (List/Set/Map) + `Queue`. Continuar LeetCode/Exercism 30 min/día (Kaleb evalúa cambiar a Exercism).

---

## Sesión 12 - 9 de noviembre de 2026

**Tema trabajado:** Fase 1 (Java puro) — práctica de colecciones: `ArrayList`, `HashSet`, `HashMap` (ejercicio "Conteo de compras").

**Aprendizaje principal:** Práctica real de las 3 colecciones: `ArrayList` (orden + duplicados), `HashSet` (dedup automático), `HashMap` (conteo con `getOrDefault`). Distinción clave vs valor en `Map` (claves únicas, valores pueden repetirse). Conectó el concepto con su trabajo real: usar un `id` como clave para tokenizar TDC (`id → tarjeta/token`).

**Dificultad o error más relevante:** (1) Inconsistencia entre colecciones — agregó "melon" solo a la lista, no a únicos/conteo; corregido iterando `lista` como fuente única. (2) Confusión clave vs valor: pensó que el dígito (el conteo) era la clave; aclarado con la notación `{clave=valor}`.

**Lección clave (escrita por Kaleb):** «Hoy aprendí a usar los métodos de las listas disponibles y de qué manera usar cada una de ellas.»

**Commit:** `891366f` — `feat: se añade clase de practica de arrayList, HashMap y HashSet`

**Próximo paso:** Continuar colecciones — `Queue`/`Deque`, iteración sobre colecciones, y el patrón "agrupar por" con `Map`. Seguir práctica diaria.

---

## Sesión 13 - 14 de noviembre de 2026

**Tema trabajado:** Fase 1 (Java puro) — `Queue`/`Deque` (teoría) + `computeIfAbsent` + lambdas + patrón "agrupar por".

**Aprendizaje principal:** `Queue` = fila FIFO (`offer`/`poll`/`peek`). `computeIfAbsent(clave, fábrica)` = si la clave no existe, la fabrica con la lambda; siempre devuelve el valor. Lambda `k -> new ArrayList<>()` = función de flecha (parámetro → cuerpo), material de Fase 3 pero intuición dada. Patrón "agrupar por" (junior: 4 líneas con if; senior: 1 línea con computeIfAbsent).

**Dificultad o error más relevante:** Confusión sobre la lambda (función de flecha) — aclarada: la lambda solo se ejecuta cuando la clave NO existe. Commit con tipo equivocado (`fix` en vez de `feat`) — se le dio la regla mnemotécnica (fix = arreglar roto, feat = crear nuevo).

**Lección clave (escrita por Kaleb):** «En `k -> new ArrayList<>()`, el valor que se crea (una lista vacía) no depende de la clave. La lambda solo debe devolver un contenedor vacío, y para eso no necesita saber la clave. `k` es un parámetro obligatorio por el contrato de la interfaz, no porque lo necesites.»

**Commit:** `1c9cee9` — `fix: se agrega ejercicio de agrupar informacion...` (tipo incorrecto: era feat).

**Próximo paso:** Iteración sobre colecciones (`for-each` vs `forEach`), más patrones con `Map`, y profundizar en lambdas (Fase 3). Seguir práctica diaria (LeetCode/Exercism).

---

## Sesión 14 - 16 de noviembre de 2026

**Tema trabajado:** Fase 1 (Java puro) — iteración (`for-each`/`forEach`/`::`) + contrato `equals`/`hashCode`.

**Aprendizaje principal:** Tres formas de iterar (for-each clásico, forEach + lambda, forEach + referencia a método). Contrato equals/hashCode: `hashCode` decide la casilla, `equals` es la sentencia final — las dos deben ir juntas. Sin sobreescribir → `HashSet` trata objetos propios como distintos (size 2); sobreescribiendo ambos → dedup correcto (size 1). Escribió `equals` defensivo completo (this==obj, null check, getClass).

**Dificultad o error más relevante:** (1) Predicción invertida: pensó `size=1` sin sobreescribir (era 2). (2) Pegó su código encima del archivo base → duplicado → error de compilación; lección: usar el archivo dado, no pegar encima. (3) Explicación a medias ("solo el hashCode") — completada: hashCode es necesario pero no suficiente.

**Contexto:** Kaleb comenzó curso Udemy "Java SE 11 Professional Developer" como complemento. Se le advirtió: ver ≠ aprender (regla: por cada video, escribir un programa que lo pruebe).

**Lección clave (escrita por Kaleb):** «Aprendí a usar el forEach de distintas formas y, aunque no me lo dijiste, que el forEach sirve solo para leer la estructura — para lógica compleja (como leer de atrás hacia adelante) se usa un for clásico. Además aprendí a implementar hashCode y equals para demostrar que así se consideran iguales.»

**Commit:** `a320bd2` — `feat: se añaden clases de dos lecciones...` (tipo feat CORRECTO esta vez ✓).

**Próximo paso:** `Comparable`/`Comparator` (ordenar colecciones) y `try/catch/finally` (excepciones) — ambos temas críticos del APX. Seguir práctica diaria.

---

## Sesión 15 - 22 de noviembre de 2026

**Tema trabajado:** Fase 1 (Java puro) — `Comparable` vs `Comparator` (ordenar colecciones).

**Aprendizaje principal:** `Comparable` (compareTo, orden natural, uno por clase) vs `Comparator` (compare, externo, múltiples). `Collections.sort` con orden natural y con comparador. Quirk de inferencia de tipos con `.reversed()` encadenado (solución: variable local con tipo explícito). Descendente por intercambio de argumentos `Integer.compare(b, a)` o `.reversed()`.

**Dificultad o error más relevante:** (1) Error por `import java.util.Collections` faltante (los demás errores eran cascada). (2) Quirk de inferencia con `.reversed()` → inicialmente "le quitó el reversed" (esquivar el requisito, mismo patrón del diagnóstico), luego lo RESOLVIÓ con variable local + intercambio de argumentos. Progreso notable: pasó de tachar requisitos a resolverlos.

**Lección clave (escrita por Kaleb):** «Hoy aprendí a usar Comparable y Comparator para poder ordenar por int y String.»

**Commit:** `1a3ccaf` — `feat: se añade clase de ordenar personas...` (tipo feat correcto ✓).

**Próximo paso:** `try/catch/finally` (excepciones) — tema crítico del APX (orden de ejecución, checked vs unchecked). Seguir práctica diaria.

---

## Sesión 16 - 29 de noviembre de 2026

**Tema trabajado:** Fase 1 (Java puro) — excepciones (`try/catch/finally`).

**Aprendizaje principal:** Orden de ejecución: `try` → `catch` (si falla) → `finally` SIEMPRE. El `finally` corre incondicionalmente, incluso si el `catch` lanza otra excepción (corre justo antes de que la excepción se propague). Checked (Exception, obligatorio manejar) vs unchecked (RuntimeException, opcional). `throw` (lanzar) vs `throws` (declarar). Única excepción al `finally`: `System.exit()`.

**Dificultad o error más relevante:** Confusión inicial sobre "¿el finally corre si el catch lanza?" — pensó "depende" e introdujo un try-catch anidado innecesario. Aclarado: el finally corre SIEMPRE, sin condiciones.

**Lección clave (escrita por Kaleb):** «Aprendí a ver y manejar las excepciones en Java.»

**Commit:** `744a76d` — `feat: se añade diario de vuelo y clase de try-catch` (tipo feat correcto ✓).

**Próximo paso:** Con esto se cierran los 5 temas más castigados del APX (Strings, colecciones, equals/hashCode, ordenamiento, excepciones). Siguiente: **recursividad** y **algoritmos de búsqueda** (búsqueda binaria). Luego: proyecto Fase 1 (analizador de logs en Java).
