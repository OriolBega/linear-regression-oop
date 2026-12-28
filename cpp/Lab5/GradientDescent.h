#ifndef __GRADIENTDESCENT__
#define __GRADIENTDESCENT__

#include "Algorithm.h"
#include "Dataset.h"
#include "Model.h"

class GradientDescent: public Algorithm {

private:

    double stoppingCriterion;

public:

    GradientDescent(double lr, double sc) 
    : Algorithm(lr), stoppingCriterion(sc){
    }

    Vector gradient(Dataset d, Model m){
        double result;
        Vector vResult = Vector(d.getDim() + 1, 0.0);

        for(int i = 0; i < (int)d.getData().size(); i++) {
            std::vector<double> data = d.getData()[i].getInput().getVector();
            Vector vector(data);

            result = m.predict(vector);
            result = result - d.getData()[i].getOutput();

            vector = vector.augment();
            vector = vector.multiply(result);
            vResult = vResult.add(vector);
        }

        vResult = vResult.divide(d.getData().size());

        return vResult;
    }

    Model solve(Dataset d) {
        Model m(d.getDim());
        Vector vGradient = gradient(d, m);
        while(vGradient.norm() >= stoppingCriterion) {
            m.update(vGradient, learningRate);
            vGradient = gradient(d, m);
        }

        return m;
    }
};

#endif