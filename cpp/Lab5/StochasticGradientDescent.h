#ifndef __STOCHASTICGRADIENTDESCENT__
#define __STOCHASTICGRADIENTDESCENT__

#include "Algorithm.h"


class StochasticGradientDescent: public Algorithm {

private:

    int batchSize;
    int iterations;
    std::mt19937 random;

public:

    StochasticGradientDescent(double lr, int bs, int it) 
    : Algorithm(lr), batchSize(bs), iterations(it), random(std::random_device{}()){
    }    

    Vector stochasticGradient(Dataset d, Model m){
        std::vector<Record> batch;  // Declara un vector buit, que guardarà els registres ordenats aleatoriament
        std::vector<Record> data = d.getData();     // Crea un nou vector de records amb els records del dataset
        std::uniform_int_distribution<int> dist(0, data.size() - 1);    // Crea un distribuidor de numeros aleatoris uniformement entre 0 i el (data.size() - 1) ordenats aleatoriament

        for(int i = 0; i < batchSize; i++) {
            int idx = dist(random);     // Genera un index aleatori utilitzant el distribuidor i el generador de numeros aleatoris
            batch.push_back(data[idx]);     // Afegeix al batch el registre que es troba en la posició 'idx' del dataset
        }

        double result;
        Vector vResult = Vector(d.getDim() + 1, 0.0);
        
        for(int i = 0; i < batchSize; i++) {
            result = m.predict(batch[i].getInput());
            result = result - batch[i].getOutput();

            Vector vector = batch[i].getInput().augment();
            vector = vector.multiply(result);
            vResult = vResult.add(vector);
        }

        vResult = vResult.divide(batchSize);

        return vResult;
    }

    Model solve(Dataset d) {
        Model m(d.getDim());
        Vector vSGradient(stochasticGradient(d, m));
        for(int i = 0; i < iterations; i++) {
            m.update(vSGradient, learningRate);
            vSGradient = stochasticGradient(d, m);
        }
        return m;
    }
};

#endif

