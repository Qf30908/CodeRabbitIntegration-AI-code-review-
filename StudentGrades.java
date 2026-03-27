public class StudentGrades {

    public static void main(String[] args) {
        int[] grades = {85, 90, 78, 92, 88};
        
        double average = calculateAverage(grades);
        System.out.println("Average grade: " + average);

        int max = findMax(grades);
        System.out.println("Highest grade: " + max);

        if (average > 90) {
            System.out.println("Excellent performance!");
        } else if (average > 80) {
            System.out.println("Good job!");
        } else {
            System.out.println("Needs improvement.");
        }
    }

    public static double calculateAverage(int[] grades) {
        int sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        return (double) sum / grades.length;
    }

    public static int findMax(int[] grades) {
        int max = grades[0]; 
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] > max) { 
                max = grades[i];
            }
        }

        
        return max;
    }
}
