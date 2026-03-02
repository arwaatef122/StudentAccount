public class Student {
    private String id;
    private String name;
    private double[] grades;
    private int count;

    public Student( String id, String name, int num){
        this.id = id;
        this.name = name;
        grades = new double[num];
        count = 0;
    };

    public void AddGrade(double grade){
        if ( grade >= 0 && grade <= 100 ){
            grades[count] = grade;
            count++;
            System.out.println("Grade added successfully");
        }
        else
            System.out.println("Invalid grade");
    };

    public double Average(){
        double sum = 0;
        for (int i = 0; i < count; i++)
            sum += grades[i];
        if (count == 0)
            return 0;
        return sum / count;
    };

    public void Report(){
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Grades: ");
        for (int i = 0; i < count; i++)
            System.out.println(grades[i]);
        System.out.println("Average: " + Average());
    };
}
