public class Power {
    
    int baseNUmber, exponent;

    Power(int n, int e) {
        baseNUmber = n;
        exponent = e;
    }

    int powerBF() {
    int result = 1;
    for (int i = 0; i < exponent; i++) {
        result = result * baseNUmber;
    }
    return result;
}

    int powerDC(int n, int e) {
        if(e == 1) {
            return n;
        } else {
            if (e % 2 == 1) {
                return (powerDC(n, e/2)* powerDC(n, e/2) * n);
            } else {
                return (powerDC(n, e/2)* powerDC(n, e/2));
            }
        }
    }
}
