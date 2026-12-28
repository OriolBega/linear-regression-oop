#ifndef __SUPERVISEDLEARNER__
#define __SUPERVISEDLEARNER__

#include "Algorithm.h"
#include "Dataset.h"
#include "Model.h"


class SupervisedLearner{
    
private:

    Algorithm *algorithm;
    Dataset dataset;
    Model model;

public:

    SupervisedLearner(Algorithm *a, const Dataset & d) 
    : algorithm(a), dataset(d), model(d.getDim()){
    }

    ~SupervisedLearner(){
        delete algorithm;
    }

    void solve(){
        model = algorithm->solve(dataset);
    }

    double predict(Vector v){
        Vector vector(v.augment().getVector());
        return model.predict(vector);
    }

    friend std::ostream & operator<<( std::ostream & os, SupervisedLearner & sl ) {
        return os << sl.model;
    }

    Dataset getDataset(){
        return dataset;
    }

};

#endif