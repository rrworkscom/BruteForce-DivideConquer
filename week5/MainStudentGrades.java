public class MainStudentGrades {
    public static void main(String[] args) {
        
        int midterm[] = {78, 85, 90, 76, 92, 88, 80, 82};
        int finalExam[] = {82, 88, 87, 79, 95, 85, 83, 84};

        StudentGrades gr = new StudentGrades(8);

        for(int i = 0; i < 8; i++) {
            gr.midterm[i] = midterm[i];
            gr.finalExam[i] = finalExam[i];
        }

        System.out.println("Highest Midterm Grade Using DC: " + gr.maxMidterm(gr.midterm, 0, gr.midterm.length - 1));
        System.out.println("Lowest Midterm Grade Using DC: " + gr.minMidterm(gr.midterm, 0, gr.midterm.length - 1));
        System.out.println("Average Final Exam Grade Using BF: " + gr.avrgFinal());
    }
}
