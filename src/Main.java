import java.util.Scanner;

public class Main {



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BuildingDAO dao = new BuildingDAO();
        while (true) {  //Infinite loop: keeps showing the menu until the user chooses to exit
            System.out.print("\n1) List  2) Add  3) Delete  0) Exit: ");
            String c = sc.nextLine();

            if (c.equals("1")) dao.listBuildings();

            else if (c.equals("2")) {
                //new
                System.out.print("Name: ");
                String n = sc.nextLine();
                while (n.trim().isEmpty()) {  //name must be not empty
                    System.out.println("Error, name should not be empty");
                    System.out.print("Name: ");
                    n = sc.nextLine();
                }


                System.out.print("Code (optional): ");
                String co = sc.nextLine();


                //new
                System.out.print("Street: ");
                String s = sc.nextLine();
                while (s.trim().isEmpty()) {  //street also not empty
                    System.out.println("Error , Street name should not be empty");
                    System.out.print("Street: ");
                    s = sc.nextLine();
                }


                //new
                System.out.print("Floors: ");
                String f = sc.nextLine();

                while (true) {
                    try {
                        int floorsValue = Integer.parseInt(f);
                        if (floorsValue > 0) {
                            break; // valid
                        } else {
                            System.out.println("Error, floors should be > 0");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error, please give a valid number");
                    }
                    System.out.print("Floors: ");
                    f = sc.nextLine();
                }


                //new
                System.out.print("Rooms: ");
                String r = sc.nextLine();

                while (true) {
                    try {
                        int roomsValue = Integer.parseInt(r);

                        if (roomsValue > 0) {
                            break; // valid
                        } else {
                            System.out.println("Error, rooms should be > 0");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error, please give a valid number");
                    }
                    System.out.print("Rooms: ");
                    r = sc.nextLine();
                }


                //new
                String code = co.trim().isEmpty() ? null : co;
                int floors = Integer.parseInt(f);
                int rooms = Integer.parseInt(r);

                dao.insertBuilding(n, code, s, floors, rooms);  //calling the insert method with set parameters

            }

            else if (c.equals("3")) {
                System.out.print("ID: ");
            //new
                int id;
                while (true) {
                    try {
                        id = Integer.parseInt(sc.nextLine());
                        break;  // valid number
                    } catch (NumberFormatException e) {
                        System.out.print("Error, please give a valid number\n");
                    }
                }

                dao.deleteBuilding(id);
            }



            else if (c.equals("0")) break;
            else System.out.println("Error, give a number between 0 and 3\n");
        }
        sc.close();
    }
}
