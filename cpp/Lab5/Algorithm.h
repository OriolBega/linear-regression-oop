#ifndef __ALGORITHM__
#define __ALGORITHM__

#include "Model.h"
#include "Dataset.h"

class Algorithm {

protected:
    double learningRate;

public:
    Algorithm(double lr) : learningRate(lr) {}
    
    virtual Model solve(Dataset ds) = 0;
    
    virtual ~Algorithm() {}
};

#endif