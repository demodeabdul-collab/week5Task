public class HoursCalculator implements HourInterface{
  int day;
  int totalHours;
  public HoursCalculator(){
    
  }
  @Override
  //method to calculate the number of hours in a day
  public void calculateHours(int day){
    this.day = day;
    totalHours = hours_In_A_Day * day;

    
  }
  @Override
  //method to calculate the hours in a day
  public void calculateHoursToString(){
   System.out.println("The number of Hours in " +this.day+ " days is "+totalHours);
  }
}