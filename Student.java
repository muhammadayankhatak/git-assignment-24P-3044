

public class Student 
{
    private String name;
    private int rollNo;
    private double[] marks;
    
    public Student(String name, int rollNo, double[] marks)
    {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public double average()
    {
        if (marks == null || marks.length == 0) 
        {
            return 0.0;            
        }

        double total = 0.0;

        for (double mark: marks) total += mark;

        return (total / marks.length);
    }


    public String Grade()
    {
        double avg = average();

        if (avg >= 90) return "A";
        else if (avg >= 80 && avg < 90) return "B";
        else if (avg >= 70 && avg < 80) return "C";
        else if (avg >= 60 && avg < 70) return  "D";
        else return "F";
    }
}