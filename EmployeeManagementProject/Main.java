package EmployeeManagementProject;

public class Main {
    public static void main(String[] args) {
        EmployeeController controller = new EmployeeController(10);
        EmployeeView view = new EmployeeView();

        controller.addEmployee(1, "Aman");
        controller.addEmployee(2, "Bina");
        controller.addEmployee(3, "Chirag");

        while (true) {
            view.showMenu();
            int choice = view.getChoice();

            switch (choice) {
                case 1:
                    view.displayEmployees(controller.getEmployees(), controller.getCount());
                    break;
                case 2:
                    String search = view.getName("Enter employee name: ");
                    if (controller.findEmployee(search) != null)
                        view.showMessage("Employee Found");
                    else
                        view.showMessage("Employee Not Found");
                    break;
                case 3:
                    String assign = view.getName("Enter employee name to assign: ");
                    view.showMessage(controller.assignEmployee(assign));
                    break;
                case 4:
                    String release = view.getName("Enter employee name to release: ");
                    view.showMessage(controller.releaseEmployee(release));
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
