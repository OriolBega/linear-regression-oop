# INTRODUCCIÓ:
El laboratori es compon de tres classes, on cada classe poden tenir o no arguments i mètodes propis. L'objectiu d'aquest laboratori és preparar les classes principals (Vector i Record) i comprovar la seva correcta implementació.
## CODI PRICIPAL:
El codi principal el composa la clase **TestRecord**, on resideix el main del programa. Aquest consisteix en verificar, que les clases i els seus metodes, son correctes i funcionals.

El codi principal el compon la classe TestRecord, on resideix el main del programa. Aquest consisteix en verificar, que les classes i els seus mètodes, son correctes i funcionals. 

Per realitzar les verificacions s'utilitzen dos vectors (*v1 = (1, 2)* i *v2 = (2, 2)*), els quals es defineixen al inici, amb altres variables útils com els resultats temporals de cada operació realitzada... Les primeres verificacions comproven que els mètodes de la classe Vector funcionin correctament, com la suma, resta ... de vectors. Després al final del programa, s'observen (els dos últims apartats) les verificacions de la classe Record.

## CLASES I METODES:
Haurem de definir tres classes, les quals són **Vector**, **Record** i **TestRecord**.

### Clase Vector
En primer lloc tenim la classe ***Vector***, que representa els vectores d-dimensionals de valors reals.
Aquesta té com a atribut un vector, el qual serà un ArrayList de doubles. 
Així mateix, haurà de contenir diferents mètodes per poder operar amb vectors. Els mètodes d'aquesta classe són els següents:
1. Un constructor per poder crear nous *vectors*.
2. Un segon constructor per poder crear un vector amb tants components com vulguem tenir, inicialitzats a un valor concret.
3. ```Vector addVectors(Vector u)```, que suma al nostre vector v un segon vector u, i retorna el nou vector v.
4. ```Vector subVectors(Vector u)```, que resta al nostre vector v un segon vector u, i retorna el nou vector v.
5. ```Vector multVectors(Vector u)```, que multiplica cada compenent *v<sub>i* del nostre vector, amb la compenent *u<sub>i* d'un segon vector, i retorna el nou vector v.
6. ```Vector divVectors(Vector u)```, que divideix cada compenent *v<sub>i* del nostre vector, amb la compenent *u<sub>i* d'un segon vector, i retorna el nou vector v.
7. ```Vector multEscalar(double a)```, que multimplica cada component del nostre vector v per un escalar, i retorna el nou vector v.
8. ```Vector divEscalar(double a)```, que divideix cada component del nostre vector v per un escalar, i retorna el nou vector v.
9. ```Vector sqrt()```, que fa l'arrel quadrada de cada component del vector v, i retorna el nou vector v.
10. ```double prodPunt(Vector u)```, que realitza el producte punt del vector v i un segon vector u, i retorna el resultat, el qual serà un escalar de tipus double.
11. ```double norma()```, que fa la norma del nostre vector v, i restorna el resultat, el qual serà un escalar de tipus double.
12. ```String toString()```, que converteix a String el nostre vector v, de manera que pugui ser imprès més fàcilment.
13. Un mètode getter: ```int getDim()```, per poder obtenir la dimensió del vector.
14. Un mètode setter: ```Vector getVector()```, per poder obtenir el nostre vector v.

### Classe Record
En segon lloc tenim la classe ***Record***, la qual representa parells d'entrada-sortida en la forma (*x<sub>i*, *y<sub>i*).
Aquesta té com a atributs un input, el qual és un Vector, i té un output, el qual és un double.
Aquesta classe contindrà diferents mètodes:
1. Un constructor per poder crear nous *records*.
2. Un mètode getter: ```Vector getInput()```, per poder obtenir l'input.
3. Un mètode getter: ```double getOutput()```, per poder obtenir l'output.
4. ```String toString()```, que converteix a String tant input com l'output, de manera que puguin ser impressos més fàcilment.

### Classe TestRecord
La classe final ***TestRecord***, té la funció principal del programa. Aquesta classe no conté cap argument i l'únic mètode del que disposa és el ```void main(String[] args)``` per l'execució del programa final.

# DISCUSSIÓ:
Durant la resolució d'aquesta primera tasca, ens han sorgit diverses idees i dubtes de com resoldre certs dels requisits, i finalment hem hagut de decantar-nos per cetres opcions. 

Un dels casos ha sigut a l'hora de definir l'atribut de Vector, és a dir, el propi vector. Les idees proposades per poder definir correctament el vector, era o bé emprant un array, o bé emprant un ArrayList. Finalment vam decantar-nos per l'ús d'ArrayList, ja que aquest tipus ens proporciona memòria dinàmica amb una implementació molt senzilla, sumat a que obtenim més simplicitat i seguretat a l'hora de crear vector de grans tamanys o tamanys desconeguts.

D'altra banda, ens va sorgir la pregunta de la possibilitat de crear el vector de manera alternativa. Després de pensar-ho, vam veure que mantindríem el constructor que ja teníem, el qual reb un ArrayList de doubles, i l'assigna a l'atribut vector. Tot i això, vam decidir crear un segon mètode constructor, per poder facilitar-nos certes tasques tant actuals com futures.Aquest segon reb la dimensió del vector i un valor, on aquest últim serà el valor que prendran tots els components del vector. Vam decidir fer-ho ja que ens pot ser útil si volem crear un nou vector des de zero mitjançant el constructor i altres funcions setters per modificar els valors de cada component en un futur, i per poder crear vectors on els components tinguin tots el mateix valor de manera senzilla.

# CONCLUSIÓ:
La solució funciona com esperàvem i podem observar que els mètodes de les classes duen a terme la seva funció. Com es pot veure en els diferents tests realitzats, les classes i els mètodes estan correcatament implementats, ja que en l'execució de TestRecord, veiem resultats correctes per a cada solució esperada, podent concloure que el programa funciona de manera correcte. 


