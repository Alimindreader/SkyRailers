import java.util.Scanner;
import java.util.Random;


class DistrictDemographics {
  private double budget;
  private String[] cabinetMembers = {"AC Ahsan Khan", "ADC Shahbaz Asif Rana", "CEO Health Riaz Gondal", "CEO Education Yasir"};
  private double publicRelations;
  private int population;

  public void setBudget(double budget){ this.budget = budget; }
  public double getBudget(){ return budget; }
  public void spend(double amount){ budget -= amount; }
  public void earn(double amount){ budget += amount; }

  public void showCabinetMembers(){
    System.out.println("---- Your Cabinet ----");
    for(int i=0; i<cabinetMembers.length; i++){ System.out.println((i+1)+". "+cabinetMembers[i]); }
  }
  public String getCabinetMember(int i){ return cabinetMembers[i]; }

  public void setPublicRelations(double publicRelations){
    if(publicRelations > 10){ publicRelations = 10; }
    if(publicRelations < 0){ publicRelations = 0; }
    this.publicRelations = publicRelations;
  }
  public double getPublicRelations(){ return publicRelations; }

  public void setPopulation(int population){ this.population = population; }
  public int getPopulation(){ return population; }
}

class Education {
  private double educationRate;
  private int numberOfSchools;
  private int numberOfUniversities;
  private int totalSeats;
  private int vacantSeats;

  public Education(double educationRate, int schools, int universities){
    setEducationRate(educationRate);
    numberOfSchools = schools;
    numberOfUniversities = universities;
    totalSeats = schools*500 + universities*2000;
    vacantSeats = totalSeats/10;
  }

  public void setEducationRate(double educationRate){
    if(educationRate > 100){
      System.out.println("Education Rate Cannot be greater than 100%");
      this.educationRate = 100;
    } else if(educationRate < 0){
      this.educationRate = 0;
    } else {
      this.educationRate = educationRate;
    }
  }
  public double getEducationRate(){ return educationRate; }
  public int getNumberOfSchools(){ return numberOfSchools; }
  public int getNumberOfUniversities(){ return numberOfUniversities; }
  public int getTotalSeats(){ return totalSeats; }
  public int getVacantSeats(){ return vacantSeats; }

  public boolean buildNewSchool(DistrictDemographics d){
    if(d.getBudget() < 150000){
      System.out.println("Not enough budget to build a school!");
      return false;
    }
    d.spend(150000);
    numberOfSchools++;
    totalSeats += 500;
    vacantSeats += 500;
    if(educationRate + 5 <= 100){ educationRate += 5; } else { educationRate = 100; }
    System.out.println("New school built! Education rate is now "+educationRate+"%");
    return true;
  }

  public boolean buildNewUniversity(DistrictDemographics d){
    if(d.getBudget() < 1500000){
      System.out.println("Not enough budget to build a university!");
      return false;
    }
    d.spend(1500000);
    numberOfUniversities++;
    totalSeats += 2000;
    vacantSeats += 2000;
    if(educationRate + 10 <= 100){ educationRate += 10; } else { educationRate = 100; }
    System.out.println("New university built! Education rate is now "+educationRate+"%");
    return true;
  }

  public void fillSeats(){
    vacantSeats -= vacantSeats/4;
  }

  public double getMonthlyCost(){
    return numberOfSchools*10000 + numberOfUniversities*50000;
  }
}

class Healthcare {
  private int citizenWellBeing;
  private int numberOfHospitals;

  public Healthcare(int wellBeing, int hospitals){
    citizenWellBeing = wellBeing;
    numberOfHospitals = hospitals;
  }

  public int getNumberOfHospitals(){ return numberOfHospitals; }
  public int getCitizenWellBeing(){ return citizenWellBeing; }
  public void changeWellBeing(int amount){
    citizenWellBeing += amount;
    if(citizenWellBeing > 100){ citizenWellBeing = 100; }
    if(citizenWellBeing < 0){ citizenWellBeing = 0; }
  }

  public boolean buildNewHospital(DistrictDemographics d){
    if(d.getBudget() < 1500000){
      System.out.println("Not enough budget to build a hospital!");
      return false;
    }
    d.spend(1500000);
    numberOfHospitals++;
    changeWellBeing(8);
    System.out.println("New hospital built! Citizen well being is now "+citizenWellBeing+"/100");
    return true;
  }

  public double getMonthlyCost(){
    return numberOfHospitals*40000;
  }
}

class Infrastructure {
  private int numberOfPublicPlaces;
  private int numberOfEdInstituions;
  private int numberOfHealthInstituions;
  private int numberOfGovtInstituions;
  private int numberOfTouristSites;

  public Infrastructure(int publicPlaces, int edInst, int healthInst, int govtInst, int touristSites){
    numberOfPublicPlaces = publicPlaces;
    numberOfEdInstituions = edInst;
    numberOfHealthInstituions = healthInst;
    numberOfGovtInstituions = govtInst;
    numberOfTouristSites = touristSites;
  }

  public int getInfrastructure(){
    return (numberOfPublicPlaces+numberOfEdInstituions+numberOfHealthInstituions+numberOfGovtInstituions+numberOfTouristSites);
  }
  public int getNumberOfTouristSites(){ return numberOfTouristSites; }
  public int getNumberOfPublicPlaces(){ return numberOfPublicPlaces; }

  public void addEdInstitution(){ numberOfEdInstituions++; }
  public void addHealthInstitution(){ numberOfHealthInstituions++; }

  public boolean buildNewTouristSite(DistrictDemographics d){
    if(d.getBudget() < 200000){
      System.out.println("Not enough budget to build a tourist site!");
      return false;
    }
    d.spend(200000);
    numberOfTouristSites++;
    System.out.println("New tourist site built! Tourists will bring more money now.");
    return true;
  }

  public boolean buildNewPark(DistrictDemographics d){
    if(d.getBudget() < 100000){
      System.out.println("Not enough budget to build a park!");
      return false;
    }
    d.spend(100000);
    numberOfPublicPlaces++;
    System.out.println("New park built! People are happy.");
    return true;
  }

  public double getMonthlyCost(){
    return numberOfTouristSites*10000 + numberOfPublicPlaces*5000 + numberOfGovtInstituions*20000;
  }
}

public class DistrictAdministration {

  static Scanner scan = new Scanner(System.in);
  static Random rand = new Random();

  static DistrictDemographics distInfo = new DistrictDemographics();
  static Education edu = new Education(45, 10, 1);
  static Healthcare health = new Healthcare(50, 3);
  static Infrastructure infra = new Infrastructure(5, 11, 3, 4, 2);

  static int month = 1;
  static double salaries = 250000;

  public static void main(String[] args){
    distInfo.setBudget(5000000);
    distInfo.setPublicRelations(5);
    distInfo.setPopulation(1200000);

    System.out.println("====================================");
    System.out.println("      DISTRICT ADMINISTRATION");
    System.out.println("====================================");
    System.out.println("Hello. Please state your name: ");
    String name = scan.nextLine();
    if(name.trim().equals("")){ name = "Sahab"; }

    System.out.println("\n"+name+", You have been appointed as the Deputy Commissioner of our district. The district,");
    System.out.println("unfortunately, is not doing well, and it is up to you to save it.");
    System.out.println("Be careful with the money. If the budget runs out, you get transferred and its game over.\n");
    System.out.println("The district has the following demographics:");
    showStats();
    distInfo.showCabinetMembers();

    boolean quit = false;

    while(distInfo.getBudget() > 0 && !quit){
      System.out.println("\n========== MONTH "+month+" ==========");
      System.out.println("Budget: "+money(distInfo.getBudget())+"   |   Public Relations: "+round(distInfo.getPublicRelations())+"/10");
      System.out.println("What do you want to do?");
      System.out.println("1. Build a School (Rs. 150,000)");
      System.out.println("2. Build a University (Rs. 1,500,000)");
      System.out.println("3. Build a Hospital (Rs. 1,500,000)");
      System.out.println("4. Build a Tourist Site (Rs. 200,000)");
      System.out.println("5. Build a Park (Rs. 100,000)");
      System.out.println("6. Hold a Khuli Kutchery (Rs. 50,000)");
      System.out.println("7. Raise Taxes");
      System.out.println("8. Show District Stats");
      System.out.println("9. Show Cabinet Members");
      System.out.println("10. End Month");
      System.out.println("0. Resign (Quit)");
      System.out.print("Enter choice: ");

      int choice = readInt();

      switch(choice){
        case 1:
          if(edu.buildNewSchool(distInfo)){ infra.addEdInstitution(); distInfo.setPublicRelations(distInfo.getPublicRelations()+0.3); }
          break;
        case 2:
          if(edu.buildNewUniversity(distInfo)){ infra.addEdInstitution(); distInfo.setPublicRelations(distInfo.getPublicRelations()+0.8); }
          break;
        case 3:
          if(health.buildNewHospital(distInfo)){ infra.addHealthInstitution(); distInfo.setPublicRelations(distInfo.getPublicRelations()+0.8); }
          break;
        case 4:
          infra.buildNewTouristSite(distInfo);
          break;
        case 5:
          if(infra.buildNewPark(distInfo)){ distInfo.setPublicRelations(distInfo.getPublicRelations()+0.2); }
          break;
        case 6:
          holdKhuliKutchery();
          break;
        case 7:
          raiseTaxes();
          break;
        case 8:
          showStats();
          break;
        case 9:
          distInfo.showCabinetMembers();
          break;
        case 10:
          endMonth();
          break;
        case 0:
          System.out.println("Are you sure you want to resign? (y/n)");
          String ans = scan.next();
          if(ans.equalsIgnoreCase("y")){ quit = true; }
          break;
        default:
          System.out.println("Invalid choice, try again.");
      }
    }

    System.out.println("\n====================================");
    if(quit){
      System.out.println("You resigned from your post.");
    } else {
      System.out.println("The district has run out of money!");
      System.out.println("The government has transferred you to OSD. GAME OVER.");
    }
    System.out.println("You lasted "+(month-1)+" months as DC.");
    System.out.println("Final Stats:");
    showStats();
    System.out.println("Thanks for playing, "+name+"!");
    System.out.println("====================================");
  }

  static int readInt(){
    while(!scan.hasNextInt()){
      System.out.println("Please enter a number!");
      scan.next();
    }
    return scan.nextInt();
  }

  static String money(double amount){
    return "Rs. " + String.format("%,.0f", amount);
  }

  static double round(double x){
    return Math.round(x*10)/10.0;
  }

  static void showStats(){
    System.out.println("------------------------------------");
    System.out.println("Budget = "+money(distInfo.getBudget()));
    System.out.println("Population = "+distInfo.getPopulation());
    System.out.println("Public Relations = "+round(distInfo.getPublicRelations())+"/10");
    System.out.println("Education Rate = "+round(edu.getEducationRate())+"%");
    System.out.println("Schools = "+edu.getNumberOfSchools()+", Universities = "+edu.getNumberOfUniversities());
    System.out.println("Total Seats = "+edu.getTotalSeats()+", Vacant Seats = "+edu.getVacantSeats());
    System.out.println("Hospitals = "+health.getNumberOfHospitals());
    System.out.println("Citizen Well Being = "+health.getCitizenWellBeing()+"/100");
    System.out.println("Tourist Sites = "+infra.getNumberOfTouristSites()+", Parks = "+infra.getNumberOfPublicPlaces());
    System.out.println("Total Infrastructure = "+infra.getInfrastructure());
    System.out.println("------------------------------------");
  }

  static void holdKhuliKutchery(){
    if(distInfo.getBudget() < 50000){
      System.out.println("Not enough budget!");
      return;
    }
    distInfo.spend(50000);
    double boost = 0.5 + rand.nextInt(6)/10.0;
    distInfo.setPublicRelations(distInfo.getPublicRelations()+boost);
    System.out.println("You held a khuli kutchery and listened to peoples problems.");
    System.out.println("Public Relations went up by "+boost);
  }

  static void raiseTaxes(){
    double tax = distInfo.getPopulation()*0.5;
    distInfo.earn(tax);
    distInfo.setPublicRelations(distInfo.getPublicRelations()-1.5);
    System.out.println("You raised taxes and collected "+money(tax)+".");
    System.out.println("People are not happy about it. Public Relations -1.5");
  }

  static void endMonth(){
    System.out.println("\n----- End of Month "+month+" Report -----");

    double taxIncome = 300000 + distInfo.getPublicRelations()*20000;
    double tourismIncome = infra.getNumberOfTouristSites()*30000;
    double totalIncome = taxIncome + tourismIncome;

    double expenses = salaries + edu.getMonthlyCost() + health.getMonthlyCost() + infra.getMonthlyCost();

    System.out.println("Tax Income: "+money(taxIncome));
    System.out.println("Tourism Income: "+money(tourismIncome));
    System.out.println("Salaries: "+money(salaries));
    System.out.println("Running Costs: "+money(expenses-salaries));

    distInfo.earn(totalIncome);
    distInfo.spend(expenses);

    double net = totalIncome - expenses;
    if(net >= 0){
      System.out.println("Net this month: +"+money(net));
    } else {
      System.out.println("Net this month: -"+money(-net));
    }

    randomEvent();

    salaries = salaries*1.03;
    distInfo.setPopulation(distInfo.getPopulation() + 2000 + rand.nextInt(3000));
    edu.fillSeats();

    if(health.getNumberOfHospitals()*100000 < distInfo.getPopulation()/4){
      health.changeWellBeing(-2);
    }
    if(edu.getEducationRate() < 50){
      distInfo.setPublicRelations(distInfo.getPublicRelations()-0.2);
    }
    if(health.getCitizenWellBeing() < 40){
      distInfo.setPublicRelations(distInfo.getPublicRelations()-0.3);
    }

    System.out.println("Budget left: "+money(distInfo.getBudget()));
    if(distInfo.getBudget() > 0 && distInfo.getBudget() < 500000){
      System.out.println("WARNING: Budget is very low!!");
    }
    month++;
  }

  static void randomEvent(){
    if(rand.nextInt(100) >= 40){
      System.out.println("Nothing special happened this month.");
      return;
    }

    int event = rand.nextInt(6);
    System.out.println("\n*** NEWS ***");

    if(event == 0){
      System.out.println("Heavy monsoon rains caused flooding in low areas!");
      System.out.println("Relief work cost Rs. 300,000");
      distInfo.spend(300000);
      health.changeWellBeing(-5);
    } else if(event == 1){
      System.out.println("Dengue outbreak in the district!");
      if(health.getNumberOfHospitals() >= 5){
        System.out.println(distInfo.getCabinetMember(2)+": We have enough hospitals, we handled it sir.");
        distInfo.setPublicRelations(distInfo.getPublicRelations()+0.5);
      } else {
        System.out.println(distInfo.getCabinetMember(2)+": Sir hospitals are full! We need more hospitals.");
        System.out.println("Emergency spray campaign cost Rs. 200,000");
        distInfo.spend(200000);
        health.changeWellBeing(-8);
        distInfo.setPublicRelations(distInfo.getPublicRelations()-1);
      }
    } else if(event == 2){
      System.out.println("The provincial govt was happy with you and sent a grant of Rs. 500,000!");
      distInfo.earn(500000);
    } else if(event == 3){
      System.out.println("Teachers are protesting outside your office for salary increase.");
      if(edu.getEducationRate() > 70){
        System.out.println(distInfo.getCabinetMember(3)+": Sir they calmed down since our schools are doing good.");
      } else {
        distInfo.setPublicRelations(distInfo.getPublicRelations()-1);
        System.out.println("Public Relations -1");
      }
    } else if(event == 4){
      System.out.println("A cricket match was held at the local stadium! Lots of visitors came.");
      double extra = 100000 + infra.getNumberOfTouristSites()*20000;
      distInfo.earn(extra);
      System.out.println("Extra income: "+money(extra));
    } else {
      System.out.println("Corruption scandal! Some funds went missing from the "+distInfo.getCabinetMember(1)+"'s office.");
      System.out.println("Rs. 250,000 lost.");
      distInfo.spend(250000);
      distInfo.setPublicRelations(distInfo.getPublicRelations()-1.5);
    }
  }
}
