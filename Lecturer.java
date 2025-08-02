//creating a child class of parentclass Teacher
public class Lecturer extends Teacher  
{
    private String department;
    private int yearsOfExperience;
    private int gradedScore;
    private boolean hasGraded;
   
    //  creating parameterized constructor
    public Lecturer(int teacherID, String teacherName, String address, String workingType,
                    String employmentStatus, String department, int yearsOfExperience, int workingHours)
    {
         super(teacherID,teacherName,address,workingType,employmentStatus);
            super.setworkingHours(workingHours);
         this.department = department;
         this.yearsOfExperience = yearsOfExperience;
         this.gradedScore = 0;
         this.hasGraded = false;
    }
   
     // using getter method
     public String getdepartment()
     {
         return this.department;
     }
     
     public int getyearsOfExperience()
     {
         return this.yearsOfExperience;
     }
     
     public int getgradedScore()
     {
         return this.gradedScore;
     }
     
     public boolean gethasGraded()
     {
         return this.hasGraded;
     }
     
     public void setgradedScore(int gradedScore)
     {
         this.gradedScore = gradedScore;
     
     }
     
     public void gradeAssignment(int gradedScore, String department, int yearsOfExperience){
         if (yearsOfExperience >= 5 && department==department){
             if (gradedScore >= 70){
                 System.out.print("Grade assigned is A");
             }
             else if (gradedScore >= 60){
                  System.out.print("Grade assigned is B");
             }
             else if (gradedScore >= 50){
                  System.out.print("Grade assigned  is C");
            }
            else if (gradedScore >= 40){
                 System.out.print("Grade assigned is D ");
            }
            else{ 
    
                 System.out.print("Grade assigned is E"); 
            }
            hasGraded = true;
            this.gradedScore=gradedScore;
         }
         else {
             
             System.out.println("Lecturer has either already graded or not eligible to grade assignments.");
         }
       
    }
     
    // to display / display method
    public void display()
     {
        super.display();
        System.out.println("Department is: " + getdepartment());
        System.out.println("Years Of Experience are: " + getyearsOfExperience());
        if(hasGraded){
            System.out.println("Graded Score is " + gradedScore);
        }
        else{
            System.out.println("Graded Score: Not graded yet");
        }
    }
}  
  

