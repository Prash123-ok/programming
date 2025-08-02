public class Tutor extends Teacher{
    private double salary;
    private String specialization;
    private String academicQualifications;
    private int performanceIndex;
    private boolean isCertified;
   
    //  creating parameterized constructor
    public Tutor(int teacherID, String teacherName, String address, String workingType,
    String employmentStatus, int workingHours, double salary, String specialization, String academicQualifications, int performanceIndex)
    {
        super(teacherID,teacherName,address,workingType,employmentStatus);
        super.setworkingHours(workingHours);
        this.salary = salary;
        this.specialization = specialization;
        this.academicQualifications = academicQualifications;
        this.performanceIndex = performanceIndex;
        this.isCertified = false;
    }
   
    // using accessor method/getter method
    public double getsalary(){
        return this.salary;
    }
    public String getspecialization(){
        return this.specialization;
    }
    public String getacademicQualifications(){
        return this.academicQualifications;
    }
    public int getperformanceIndex(){
        return this.performanceIndex;
    }
    public boolean getisCertified(){
        return this.isCertified;
    }
   
    // using mutator method for salary
    public void setSalary(double newSalary, int newPerformanceIndex){
     if (newPerformanceIndex > 5 && getworkingHours() > 20){
         double appraisal = 0.0;
         if (newPerformanceIndex >=5 && newPerformanceIndex <= 7){
             appraisal= 0.05;
            }
            else if (newPerformanceIndex >= 8 && newPerformanceIndex <=9){
                appraisal = 0.1;
            }
            else if (newPerformanceIndex == 10){
                appraisal =0.2;
            }
            this.salary += appraisal * this.salary;
            isCertified = true;
        } else{
            System.out.println(" Tutor cannot be certified. Salary approval conditions not met.");
        }
    }
   
    public void removeTutor(){
        if (!isCertified){
            this.salary = 0;
            this.specialization = "";
            this.academicQualifications = "";
            this.performanceIndex = 0;
            isCertified = false;
        }
    }
   
    public void display(){
        super.display();
        if (isCertified){
            System.out.println("Salary is : "+ salary);
            System.out.println("Specialization in : "+ specialization);
            System.out.println("Academic Qualifications is: " + academicQualifications);
            System.out.println("Performance Index is: " + performanceIndex);
        }
        else{
            System.out.println("Not certified.");
        }
    }
}


    