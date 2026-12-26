import java.util.*;

import model.*;

public class Main {
    public static void main(String[] args) {
//        int size = 3;
//        int count = 0;
//        Car[] cars = new Car[size];
        List<Car> cars = new ArrayList<>();
        List<Employee> employees = new ArrayList<>();
        List<Showroom> showrooms = new ArrayList<>();
        Set<String> showroomNames = new HashSet<>();
        Map<String,Car> carByModel = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n1. Add a Car [" +  cars.size() + "]");
            System.out.println("2. View Cars");
            System.out.println("3. Add Showroom [" +  showrooms.size() + "]");
            System.out.println("4. View Showrooms");
            System.out.println("5. Add Employee [" +  employees.size() + "]");
            System.out.println("6. View Employees");
            System.out.println("7. Find car by model.");
            System.out.println("0. Exit");

            System.out.println("Enter your choice:");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }
            switch (choice){
                    case 1: {
//                        if(count < cars.length){
                        System.out.println("Enter model of the car.");
                        String model = sc.nextLine();
                        System.out.print("Enter price.\n");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        Car car = new Car(model,price);
                        cars.add(car);
                        carByModel.put(model,car);
                        break;
                    }
                    case 2:{


                        System.out.println("=============================== ");
//                        for(int i=0;i<count;i++) {
//                            cars[i].display();
//                        }
                        for (Car c : cars){
                            System.out.println(c);
                        }
                        System.out.println("Total cars created: " + Car.getCount());
                        System.out.println("=============================== ");
                        break;
                    }
                    case 3:{
                        Showroom s = new Showroom();
//                            showrooms[showroomCount]=new Showroom();
                            System.out.println("Enter name of the showroom");
                            String name = sc.nextLine().trim();
                            if(showroomNames.contains(name)){
                                System.out.println("Showroom name already exists");
                                break;
                            }else{
                            showroomNames.add(name);
                            }
                            System.out.println("Enter address of the showroom");
                            String address = sc.nextLine();
                            System.out.println("Enter name of the manager");
                            String managerName = sc.nextLine();
                            s.setData(name,address,managerName);
                            showrooms.add(s);
                        }
                    break;
                case 4: {
                    System.out.println("=============================== ");
                    for (Showroom s : showrooms){
                        System.out.println(s);
                    }
                    System.out.println("=============================== ");
                    break;
                }
                case 5: {
                    System.out.println("Enter name of the Employee");
                    String name = sc.nextLine();
                    System.out.println("Enter age of the employee");
                    int age = sc.nextInt();
                    sc.nextLine();
                    try {
                        System.out.println("Enter department (SALES, SERVICE, MANAGER)");
                        Department department = Department.valueOf(sc.nextLine().toUpperCase());
                        employees.add(new Employee(name, age, department));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid department! Please use SALES, SERVICE or MANAGER.");
                    }
                    break;
                }
                case 6: {
                    System.out.println("=============================== ");
                    for (Employee e : employees) {
                        System.out.println(e);
                    }
                    System.out.println("=============================== ");
                    break;
                }
                case 7: {
                    System.out.println("Enter the model name");
                    String modelName = sc.nextLine();
                    Car result = carByModel.get(modelName);
                    if (result == null){
                        System.out.println("Car not found");
                    }
                    else{
                        System.out.println("=============================== ");
                        System.out.println(result);
                        System.out.println("=============================== ");

                    }


                    break;
                }
                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice");
            }

        }


    }
}