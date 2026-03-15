public class Factorial {
    
    int n;

    int FactorialBF(int n) {
        int facto = 1;
        for (int i = 1; i <= n; i++) {
            facto = facto * i;
        }
        return facto;
    }

    int FactorialDC(int n) {
        if (n == 1) {
            return 1;
        } else {
            int facto = n * FactorialDC(n-1);
            return facto;
        }
    }
}
