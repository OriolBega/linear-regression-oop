# INTRODUCCIÓ:
El laboratori consisteix en implementar el codi dels laboratoris anteriors (lab1, lab2, lab3, lab4), realitzats en el llenguatge Java, amb el nou llenguatge **C++**. L’objectiu d’aquest, és dissenyar el mateix projecte amb un llenguatge diferent i comprovar la seva correcte implementació. 
Aquest projecte, ja comptava amb les classes *Dataset*, *Vector*, *Record* i *Model*, i també amb el `main()` del programa *TestLearner*. Per tant caldrà desenvolupar les classes restants (*Algorithm*, *GradientDescent*, *StochasticGradientDescent*, *SupervisedLearner*). Cal destacar que falten les classes *StandardizedDataset* i *RawDataset*, ja que no estaven contemplades.


## CODI PRICIPAL:
El codi principal està conformat per la classe **TestLearner**, que és on es situa el main del programa.

Primerament creem tres vectors de dimensió 3 i els imprimim per pantalla. Després relitzem diverses operacions amb vectors i ho imprimim per veure que les diferents funcionalitats són correctes.

Seguit d’això verifiquem que el programa funcioni de manera correcte, comprovant que les diferents modificacions en el projecte s’hagin implementat bé, i per tant, comprovar que el conjunt del projecte funciona degudament com a l’anterior lab.

Per poder realitzar les comprovacions, creem un dataset, amb 50 records. 
A continuació crearem dos algorithms, un del tipus **GradientDescent**, i un del tipus **StochasticGradientDescent**. 
El primer tindrà un *learning rate* de 0.001 i un *stopping criterion* de 0.000001, els mateixos que en el lab anterior. En el cas del stochastic, hem deixat el *batch size* en 5 com a mida predeterminada, junt amb un *learning rate* lleugerament inferior de 0.0007 i un número de iteracions de 5000.

Seguidament hem creat 2 **SupervisedLearner** de manera que calcula els dos algoritmes a partir del mateix dataset.
Fem el `solve` de cada un i imprimim per pantalla el resultat. 


## CANVIS REALITZATS EN PASSAR A C++:
### Clase Algorithm
La classe **Algorithm** té relació amb les classes **Model** i **Dataset**. Per tant hem de incloure els dos fitxers respectius per què pugui dur a terme la seva funció correctament.
Aquesta classe pateix un canvi important en el seu constructor, ja que, tot i ser una classe abstracta, el seu atribut (*learning rate*) s’inicialitza igualment. Per aquest mateix fet, cal un *virtual* devant del mètode abstracte *solve* i igualar-lo a 0. 
Finalment hem de crear un destructor per a aquesta classe abstracta, ja que treballarem amb punters i memòria per poder inicialitzar instàncies d’aquesta classe. 

### Classe GradientDescent
En aquesta classe no hem introduït cap canvi significatiu. Cal remarcar les relacions amb les classes **Algorithm**, de la que hereda i per tant és una subclasse, la classe **Dataset** i la classe **Model**. De totes elles són inclosos els seus fitxers per poder realitzar correctament les diferents funcionalitats.

### Classe StochasticGradientDescent


### Classe SupervisedLearner
En primer lloc, hem definit l’atribut de tipus *Algorithm* com a un punter. D’aquesta manera aquest punter, tot i ser de una classe de tipus abstracta, apuntarà a una de les seves dues subclasses, podent implementar correctament tota la resta de funcionalitats. És per això que en el constructor, passem com a argument un punter de tipus *Algorithm*. 
Així mateix, pel fet d’utilitzar memòria, ens cal un destructor que elimini tot el que hagi sigut ocupat per l’atribut algorithm (per aquest motiu també ens cal el destructor a la classe **Algorithm**). 
Finalment, hem hagut de modificar el mètode predict, on pel fet de no tenir standardized datasets, no cla dur a terme cap mètode transform ni output, i simplement hem hagut de calcular el vector augmentat del vector d’entrada i fer la predicció en base a *Model*.

### Nous mètodes
A la classe Vector, per poder dur a terme certes funcions, hem hagut d’afegir un mètode getter que ens donés l’atribut, és a dir, el vector de doubles.

### Modificacions del codi
A la classe Model, en el constructor, hem hagut de sumar 1 a la dimensió de params, ja que sinó, no es podien realitzar correctament certs càlculs entre vectors a causa de la diferència de dimensions, produint-se errors de càlcul.


# DISCUSSIÓ:
En la resolució d’aquest últim lab, hem tingut algun dubte i dificultat a l’hora de computar l’aleatorietat dels records que fèiem ús per calcular el stochastic gradient descent. Finalment hem optat per fer la nostra pròpia implementació com bé hem mencionat abans. 
Així mateix, hem tingut algun inconvenient amb la implementació de la classe abstracta *Algorithm*, donat a una mala implementació del constructor i del destructor. Finalment ho hem solucionat i tot a funcionat com tocava.


# CONCLUSIÓ:


