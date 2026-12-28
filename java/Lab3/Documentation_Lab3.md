# INTRODUCCIÓ:
El laboratori inclou quatre classes noves. L’objectiu d’aquest laboratori és preparar les classes principals (Model, Algorithm i SupervisedLearner) i comprovar la seva correcte implementació (TestLearner).

## CODI PRICIPAL:
El codi principal està conformat per la classe **TestLearner**, que és on es troba el main del programa.
En aquest verifiquem que el programa funcioni de manera correcte, comprovant així les classes **Model**, **Algorithm** i **SupervisedLearner**, junt amb els seus mètodes.

Per poder realitzar les comprovacions, creem un dataset amb el que operarem. 
Seguit d’això agafem el vector del primer record del dataset, i trobem el seu vector augmentat. 
A continuació hem comprovat el funcionament correcte de la creació d’un model, aprofitem aquest per calcular la seva predicció i comprovar així aquest mètode, i comprovem finalment el valor dels paràmetres del model.
A continuació es comprova la creació d’un algorithm, on el learning rate val 0.001, i el stopping criterion val 0.000001. Aleshores calculem el vector gradient, i comprovem el mètode update duent-lo a terme un cop. Així mateix, comprovem la funció solve (on es du a terme més d’una vegada el mètode update). 
Finalment creem un supervised learner, realitzem el mètode solve i predict per a aquest classe, i imprimim els dos resultats, comprovant així el mètode toString.


## CLASES I METODES:
### Classe Model
En primer lloc tenim la classe ***Model***, que és l’objecte que emmagatzema el que s’ha après i que sap com fer prediccions basant-se en aquest aprenentatge. Aquest tindrà com únic atribut un vector (```Vector params```). Els mètodes d’aquesta classe són els següents:
1. Un constructor per poder crear una nova instancia de del tipus *Model*
2. ```Vector getParams()```, que retorna els paràmetres del model.
3. ```double predict(Vector v)```, que calcula el producte punt entre els paràmetres actuals i un vector augmentat, per així fer una predicció.
4. ```void update(Vector vectorGradient, double rate)```, que modifica/actualitza els paràmetres del model.


### Clase Algorithm
En segon lloc tenim la classe ***Algorithm***, que és el conjunt d'instruccions o l'estratègia que et diu com aprendre a partir de les dades. Aquesta classe es compon per dos atributs el (```double learningRate```) que determina determina la taxa d'aprenentatge i (```double stoppingCriterion```) que determina quan s'aturen les iteracions dels updates i obtenir un resultat suficientment bo per ser acceptat. En aquesta classe tenim els següents mètodes:
1. Un constructor per poder crear un ***Algorithm***.
2. ```Vector gradient(Dataset ds, Model m)```, que calcula el vector gradient.
3. ```Model solve(Dataset d)```, que realitza iterativament updates, per poder actualitzar els paràmetres de model fins arribar al stopping criterion.


### Classe SupervisedLearner
En tercer lloc tenim la classe ***SupervisedLearner***, que és la classe que coordina tot el procés d’aprenentatge, integrant tots els components (Dataset, Algorithm i Model) per realitzar la tasca d’aprenentatge supervisat. Aquesta classe disposa d’un (```Algorithm algorithm```), un (```Dataset dataset```) i un (```Model model```), ja que coordina totes tres classes. Els mètodes d’aquesta classe són els següents:

1. Un constructor per poder crear una nova instancia de del tipus *SupervisedLearner*
2. ```void solve()```, que executa el mètode ```solve()``` del Algorithm, modificant el model actual.
3. ```double predict(Vector v)```, que executa el mètode ```predict()``` del Model.
4. ```String toString()```, que utilitza el mètode ```toString()``` del Vector per retornar transformades en String les dades del ```params ```del array de Model.


### Clase TestLearner
La classe final ***TestLearner***, té la funció principal del programa. Aquesta classe no conté cap argument i l'únic mètode del que disposa és el ```void main(String[] args)``` per l'execució del programa final.

# DISCUSSIÓ:
A l’hora de resoldre aquest tercer lab, hem tingut algun inconvenient a l’hora de implementar el mètode augmented, el qual serveix per aconseguir el vector augmentat desitjat.
El problema ha radicat en que a causa de la declaració del nou vector que volíem retornar, ja que aquest copiava la referencia del ArrayList del vector original, de manera que modificàvem el vector original, i finalment ens sortien vectors de dimensions molt més elevades, perjudicant-nos a l’hora de fer operacions com sumes i restes amb vectores.
Finalment ho hem solucionat creant primerament una nova ArrayList, per després cridar al constructor.


# CONCLUSIÓ:
La solució funciona com esperàvem tot i la dificultat de saber si els valors que ens retornen els mètodes són els correctes. Podem observar que els mètodes de les classes duen a terme la seva funció. Com es pot veure en els diferents tests realitzats, les classes i els mètodes estan correctament implementats, ja que en l'execució de TestLearner, veiem una execució correcta, podent concloure que el programa funciona de manera eficaç.