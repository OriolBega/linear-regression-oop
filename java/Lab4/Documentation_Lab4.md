# INTRODUCCIÓ:
El laboratori inclou tres classes noves i diverses modificacions en les classes ja creades. L’objectiu d’aquest laboratori és generar dos tipus de dataset i comprovar que funcionin les algorismes d’aprenentatge sobre aquests. Les noves classes són les següents (**StochasticGradientDescent**, **RawDataset** i **GradientDescent**) i comprovar la seva correcte implementació.

## CODI PRICIPAL:
El codi principal està conformat per la classe **TestLearner**, que és on es situa el main del programa.
En aquest verifiquem que el programa funcioni de manera correcte, comprovant que les diferents modificacions en el projecte s’hagin implementat bé, i per tant, comprovar que el conjunt del projecte funciona degudament.

Per poder realitzar les comprovacions, creem dos datasets, un del tipus **RawDataset**, i a partir d’aquell mitjançant el mètode `standardize()`, un del tipus **StandardizedDataset**, amb 50 records cada un. 
A continuació crearem dos algorithms, un del tipus **GradientDescent**, i un del tipus **StochasticGradientDescent**. 
El primer tindrà un *learning rate* de 0.001 i un *stopping criterion* de 0.000001, els mateixos que en el lab anterior. En el cas del stochastic, hem provat amb diverses mides del *batch size*, i des de mida 1, obtenim un *bias* de +/- $10^{-4}$. L’hem deixat en 5 com a mida predeterminada, junt amb un *learning rate* lleugerament inferior de 0.0007 i un número de iteracions de 5000.

Seguidament hem creat 4 **SupervisedLearner** de manera que es calcula amb els dos algoritmes ambdós tipus de datasets.
Fem el solve de cada un i imprimim per pantalla el resultat. 
Com bé hem mencionat, amb un *batch size* de 5 o inferior junt amb aquest learning rate obtenim uns grans resultats, amb un *bias* de +/- $10^{-4}$. Tot i això encara podem fer-ho més exacte si augmentem el *learning rate* a 0,0008, que ens permet tenir un *bias* de +/- $10^{-5}$.


## CLASES I METODES:
### Clase GradientDescent (new)
La classe ***GradientDescent*** és un tipus d'algorisme, i pertant una **subclasse de Algorithm**, que entrena models de machine learning de forma precisa utilitzant un dataset com a base. Aquesta classe té l’atribut (`double stoppingCriterion`) que indica el punt de parada del entrenament del model i hereda l'atribut *learningRate*. 
En aquesta classe tenim els següents mètodes:

1. Un constructor per poder crear un *GradientDescent*.
2. `Vector gradient(Dataset ds, Model m)`, que calcula el vector gradient.
3. `Model solve(Dataset d)`, que realitza iterativament updates, per poder actualitzar els paràmetres de model fins arribar al stopping criterion.

### Classe StochasticGradientDescent (new)
La classe ***StochasticGradientDescent*** és un tipus d'algorisme, i pertant una **subclasse de Algorithm**, que és un algorisme que entrena models de machine learning d'una forma més ràpida i eficient que el **GradientDescent**. Aquest tindrà tres atributs, el primer és la quantitat de dades, del dataset original, que utilitzarà l’algorisme per realitzar la predicció (`int batchSize`), el segon defineix quantes vegades l’algorisme actualitzarà el model usant diferents minibatches (`int iterations`)i l'últim es fa servir per generar un nombre aleatori en l'interval `[0, DATASET_LENGTH]` (`Random random`). També hereda l'atribut *learningRate*. 
Els mètodes d’aquesta classe són els següents:
1. Un constructor per poder crear una nova instancia de del tipus *StochasticGradientDescent*
2. `Vector stochasticGradient(Dataset d, Model m)`, que retorna un vector gradient estocàstic descendent.
3. `Model solve(Dataset d)`, que entrena el model repetint el procés.

### Classe RawDataset (new)
La classe ***RawDataset*** és un tipus de dataset, i per tant una **subclasse de Dataset**, on hereda un atribut el qual és un *ArrayList* on guardar els records, i té un segon atribut que és la dimensió de cada input dels records guardats a l’array.
Els mètodes d’aquesta classe són els següents:

1. Un constructor poder crear una nova instancia de del tipus *RawDataset*
2. `Vector meanInput()`, que calcula la mitjana d’entrada.
3.`Vector stdInput()`, que calcula la desviació estandard d’entrada.
4. `double meanOutput()`, que calcula la mitjana de sortida.
5.`double stdOutput()`, que calcula la desviació estandard de sortida.
6.`StandardizedDataset standardize()`, que crea i retorna una instancia d’un _StandardizedDataset_, calculant també els atributs que necesita la nova instancia.
7. `Record transform(Record record)`, que retorna el mateix record d’entrada.
8. `double output(double d)`, que retorna el mateix double d’entrada.

### Classe SupervisedLearner (modified)
En la classe ***SupervisedLearner*** s’ha modificat el mètode `predict()`. Aquest ara crearà temporalment un _record_ per transformar-lo amb el mètode `transform()`. Per utilitzar el mètode `output()` (del propi dataset) i finalment retornar aquest resultat .


### Classe StandardizedDataset (modified)
La classe ***StandardizedDataset*** és una classe filla de **Dataset**, per tant, hereda els seus mètodes. Aquesta classe ha de sobre escriure, de la seva superclasse, els _mètodes abstractes_:
1. `Record transform(Record record)`, que transforma una instancia de Record, de manera que l’estandaritzem.
2. `double output(double v)`, que realitza la operacio contraria al mètode `transform()`.


### Classe Algorithm (modified)
La classe ***Algorithm*** perd l’atribut `double stoppingCriterion`, ja que la classe **StochasticGradientDescent ** no el necessita, per tant, no l’ha d’heredar, aquest atribut anirà directament a la nova classe **GradientDescent **, que sí que ho necessita. Aquesta classe també perd el mètode `Vector gradient(Dataset ds, Model m)`, per la mateixa raò que abans (només el necessita el GradientDescent). Finalment, es quedarà, únicament, amb el _mètode abstracte_ `abstract Model solve(Dataset d)`, ja que els seus dos fills necessiten el mateix mètode calculant-ho de diferent manera.


### Classe Dataset (modified)
La classe ***Dataset*** ha perdut les classes `Vector meanInput()`, `Vector stdInput()`, `double meanOutput()`, `double stdOutput()` i el `StandardizedDataset standardize()`. Aquestes classes s’han mogut a la classe **RawDataset**, ja que la classe **StandardizedDataset** no les necessita. No obstant això, ha aconseguit dos mètodes abstractes nous `abstract Record transform(Record record)` i `abstract double output(double d)`, que seran sobreescrites en les seves classes filles.


### Clase TestLearner
La classe final ***TestLearner***, té la funció principal del programa. Aquesta classe no conté cap argument i l'únic mètode del que disposa és el `void main(String[] args)` per l'execució del programa final, explicada anteriorment.


# DISCUSSIÓ:
A l’hora de resoldre aquest quart lab, hem tingut algun dubte sobre el significat d’alguns termes a implementar com el minibatch. Tot i això ho hem resolt de manera efectiva, mitjançant l’enteniment previ i implementació de l’atribut random, que conté una selecció (evidentment aleatòria) d'indexs del dataset. 
Així mateix, hem tingut un petit problema amb un error d’un lab anterior. Concretament, el mètode `transform()` de la classe actual **RawDataset**, no acabava de dur a terme la transformació correcta a *standardized dataset*. D’aquesta manera, un cop resolt aquest inconvenient, el mètode, i en conseqüència el programa, ja duen a terme la seva funció correctament.

# CONCLUSIÓ:
En conclusió, podem determinar que tot funciona correctament després d’haver fet les proves pertinents, i realitza les tasques esperades. El programa al complet, és a dir totes les classes, incloent tots els seus mètodes, realitzen les seves funcions pertinents de manera òptima.
En definitiva, el resultat final és l’esperat, obtenint com hem vist unes molt bones prediccions amb una selecció de valors realment petita. 

