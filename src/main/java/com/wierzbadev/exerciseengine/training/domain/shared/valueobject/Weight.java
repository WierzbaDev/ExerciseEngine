package com.wierzbadev.exerciseengine.training.domain.shared.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.weight.WeightError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.weight.WeightException;
import lombok.Getter;

@Getter
public class Weight {
    private double weight;

    public Weight(double weight) {
        if (weight < 0 || weight > 1000) {
            throw new WeightException(WeightError.WEIGHT_INVALID_RANGE);
        }
        this.weight = weight;
    }

    public void regress() {
        weight = round(weight * 0.95);
    }

    public void regress(double percent) {
        weight = round(weight * (1.0 - percent));
    }

    public void increaseLoad(Weight loadIncrement) {
        weight = round(weight + loadIncrement.getWeight());
    }

    private double round(double value) {
        return Math.round(value * 2.0) / 2.0;
    }
}
