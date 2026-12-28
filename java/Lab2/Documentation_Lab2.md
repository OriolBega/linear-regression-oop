# INTRODUCCIÓ:
El laboratori es compon de tres clases noves i dues utilitzades en el laboratori. L’objectiu d’aquest laboratori és preparar les classes principals (Dataset i StandardizedDataset) i comprovar la seva correcte implementació.

## CODI PRICIPAL:
El codi principal el forma la classe **TestDataset**, que és on es troba el main del programa.
Allà verifiquem que el programa funcioni de manera correcte, comprovant així les classes **Dataset** i **StandardizedDataset**, junt amb els seus mètodes.

Per dur a terme les comprovacions, creem un dataset i l’imprimim per comprovar que estigui correcte tant la construcció, l’acció d’afegir records al dataset, i la transformació a string. 
També comprovem els càlculs del Mean i el Std, tant l’input com l’output, i els imprimim per veure el resultat.
Finalment comprovem que es crea correctament un StandardizedDataset, i verifique que el mètode standardize, funciona correctament, i computa correctament la transformació del dataset.

## CLASES I METODES:
### Clase Dataset
En primer lloc tenim la classe ***Dataset***, que representa una base de dades de diferents objectes del tipus Record, on tots _son de la mateixa dimensió_.
Aquesta tindrà com atributs la dimensió dels objectes tipus Record (```int dim```) i una llista on emmagatzema tots els objectes del tipus Record (```ArrayList<Record> data```).
Així mateix, haurà de contenir diferents mètodes per poder amb operara amb vectors. Els mètodes d’aquesta classe són els següents:
1. Un constructori poder crear una nova instancia de del tipus *Dataset*
2.```int getDim()```, que retorna la dimensió dels objectes del tipus Record.
3. ```ArrayList<Record> getData()```, que retorna la llista dels objectes del tipus Record.
4. ```void addRecord(Record record)```, que afegeix un Record a la array. 
5. ```Vector meanInput()```, que calcula la mitjana d’entrada.
6.```Vector stdInput()```, que calcula la desviació estandard d’entrada.
7. ```double meanOutput()```, que calcula la mitjana de sortida.
8.```double stdOutput()```, que calcula la desviació estandard de sortida.
9.```StandardizedDataset standardize()```, que crea i retorna una instancia d’un _StandardizedDataset_, calculant també els atributs que necesita la nova instancia.
10.```String toString()```, que mostra per terminal les dades del Dataset, com una _String_. 

### Classe StandardizedDataset
En segon lloc tenim la classe ***StandardizedDataset***, la qual té com a atributs mi (Mean Input), si (Std Input), mo (Mean Output) i so (Std Output). Així mateix, ***StandardizedDataset*** és una subclasse de Dataset, i per tant hereda l’atribut dim (Dimensió).
En aquesta classe tenim els següents mètodes:
1. Un constructor per poder crear un ***StandardizedDataset***.
2. ```Record transform(Record record)```, que transforma una instancia de Record, de manera que l’estandaritzem.
3. Mètode getter: ```Vector getMeanInput()``` que retorna el MeanInput
4. Mètode getter: ```Vector getStdInput()``` que retorna el StdInput
5. Mètode getter: ```double getMeanOutput()``` que retorna el MeanOutput
6. Mètode getter: ```double getStdOutput() ``` que retorna el StdOutput

### Classe TestDataset
La classe final ***TestDatset***, té la funció principal del programa. Aquesta classe no conté cap argument i l'únic mètode del que disposa és el ```void main(String[] args)``` per l'execució del programa final.

# DISCUSSIÓ:
A l’hora de resoldre aquest segon lab, hem tingut algun dubte sobre diferents maneres de implementar certs mètodes.

En primer lloc, en el moment de fer el càlcul del **mean input**, ens va sorgir el dubte d’emprar uns mètodes getter auxiliars que ens ajudaven a poder anar recollint les dades necessàries de la classe ***Record***, ja que els atributs d’aquesta són privats. Finalment vam trobar la manera de implementar els mètodes del còmput de **mean** i **std**, de forma que no hem hagut de crear aquests mètodes auxiliars.

També hem utilitzat el la anotació ```@Override``` per reutilitzar un mètode i modificar-lo segons les necessitats de la classe actual, per a poder tenir un mètode toString. 

Per últim, per comprovar que el constructor de ***StandardizedDataset*** funciona correctament, i per tant es crea de manera eficient una instància d’aquesta classe, hem creat uns mètodes getter per a cada atribut, per així poder-los imprimir i comprovar que els eu valor és correcte.

# CONCLUSIÓ:
La solució funciona com esperàvem i podem observar que els mètodes de les classes duen a terme la seva funció. Com es pot veure en els diferents tests realitzats, les classes i els mètodes estan correcatament implementats, ja que en l'execució de TestDataset, veiem resultats correctes per a cada solució esperada, podent concloure que el programa funciona de manera correcte.
