


public class GradeTracker 
{
    public static void main(String[] args)
    {
        Student std1 = new Student("Ali", 1, new  double[]{85, 75, 88});
        Student std2 = new  Student("Maaz", 2, new double[]{88,85, 93});
        Student std3 = new  Student("Faiz", 3, new double[]{67, 81, 73});


        System.out.printf("\n\n----- Students Averages Marks ----------\n\n");
        System.out.printf("Student 1 average: ", std1.average());
        System.out.printf("Student 2 average: ", std2.average());
        System.out.printf("Student 3 average: ", std3.average());
    }

}
