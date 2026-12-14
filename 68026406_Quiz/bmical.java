public class bmical {
    public double calculateBmi(weightKg: double, heightCm: double){
        if (weightKg < 20 || weightKg > 300 || heightCm < 100 || heightCm > 250) {
            throw IllegalArgumentException;
        } else {
            let bmi = weightKg / (heightCm/100)^2;
            return bmi;
        }
    }
}

public static class BmiCategory {
    if (bmi >= 25.0) {
        return "OBESE" ;
    } if (bmi >= 23.0) {
        return "OVERWEIGHT" ;
    } if (bmi >= 18.5) {
        return "NORMAL" ;
    } if (bmi < 18.5) {
        return "UNDERWEIGHT" ;
    }
}
   
