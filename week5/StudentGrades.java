public class StudentGrades {

    int[] midterm;  
    int[] finalExam;

    StudentGrades(int n) {
        midterm = new int[n];
        finalExam = new int[n];
    }

    int maxMidterm(int arr[], int l, int r) {
        if (l == r) {
            return arr[l];
        }

        int mid = (l + r)/2;
        int lmax = maxMidterm(arr, l, mid);
        int rmax = maxMidterm(arr, mid + 1, r);

        if (lmax > rmax) {
            return lmax;
        } else {
            return rmax;
        }
    }

    int minMidterm(int arr[], int l, int r) {
        if (l == r) {
            return arr[l];
        }

        int mid = (l + r)/2;
        int lmin = minMidterm(arr, l, mid);
        int rmin = minMidterm(arr, mid + 1, r);

        if (lmin < rmin) {
            return lmin;
        } else {
            return rmin;
        }
    }

    double avrgFinal() {
        int total = 0;
        for(int i = 0; i < midterm.length; i++) {
            total += finalExam[i];
        }
        return (double) total / finalExam.length;
    }
}