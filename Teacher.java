public class Teacher
  {
    private int teacherID;
    private String teacherName;
    private String address;
    private String workingType;
    private String employmentStatus;
    private int workingHours;
   
    //creating parameterized constructor
    public Teacher( int teacherID,String teacherName,String address,String workingType,String employmentStatus)
    {
        this.teacherID = teacherID;
        this.teacherName = teacherName;
        this.address = address;
        this.workingType = workingType;
        this.employmentStatus = employmentStatus;
    }
   
    // using getter method/accessor method
    public int getteacherID() {
        return this.teacherID;
    }
   
    public String getteacherName() {
        return this.teacherName;
    }
   
    public String getaddress(){
        return this.address;
    }
   
    public String getworkingType(){
        return this.workingType;
    }
   
    public String getemploymentStatus(){
        return this.employmentStatus;
    }
   
    public int getworkingHours(){
        return this.workingHours;
    }
     //using setter method
    public void setworkingHours(int workingHours)
     { this.workingHours = workingHours;
     
     }
   
     //to display output
    public void display()
      {
        System.out.println("Teacher ID is: " + getteacherID());
        System.out.println("Teacher Name is: " + getteacherName());
        System.out.println("Address is: " + getaddress());
        System.out.println("Working Type is: " + getworkingType());
        System.out.println("Employment Status is: " + getemploymentStatus());
        
        if (workingHours > 0){
            //if it meets the condition it prints 
            System.out.println("Working Hours is:"+ workingHours);
        }else{
            //if not then it prints that the the working hour is not assigned.
            System.out.println("Working Hours: Not assigned");
        }
      }
  }

