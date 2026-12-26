import java.util.*;
abstract class Member {
    private final String name,id;
    Member(String name,String id) {
        this.name=name;
        this.id=id;
    }
    public String getName() {
        return name;
    }
    public String getId() {
        return id;
    }
    abstract String role();
    abstract String responsibility();
    abstract List<String> permissions();
    public boolean canPerform(String action) {
        return permissions().contains(action);
    }
}
class President extends Member {
    President(String n,String i) {
        super(n,i);
    }
    @Override
    String role() {
        return "President";
    }
    @Override
    String responsibility() {
        return "Leads the club";
    }
    @Override
    List<String> permissions() {
        return List.of("Manage Members","Approve Budget","Organize Events");
    }
}
class VicePresident extends Member {
    VicePresident(String n,String i) {
        super(n,i);
    }
    @Override
    String role() {
        return "Vice President";
    }
    @Override
    String responsibility() {
        return "Helps manage club activities";
    }
    @Override
    List<String> permissions() {
        return List.of("Manage Members","Organize Events");
    }
}
class Treasurer extends Member {
    Treasurer(String n,String i) {
        super(n,i);
    }
    @Override
    String role() {
        return "Treasurer";
    }
    @Override
    String responsibility() {
        return "Looks after club money";
    }
    @Override
    List<String> permissions() {
        return List.of("Approve Budget","View Finances");
    }
}
class Secretary extends Member {
    Secretary(String n,String i) {
        super(n,i);
    }
    @Override
    String role() {
        return "Secretary";
    }
    @Override
    String responsibility() {
        return "Keeps club records";
    }
    @Override
    List<String> permissions() {
        return List.of("Manage Records","Manage Attendance");
    }
}
class EventCoordinator extends Member {
    EventCoordinator(String n,String i) {
        super(n,i);
    }
    @Override
    String role() {
        return "Event Coordinator";
    }
    @Override
    String responsibility() {
        return "Plans club events";
    }
    @Override
    List<String> permissions() {
        return List.of("Organize Events","Manage Event Schedule");
    }
}
class Volunteer extends Member {
    Volunteer(String n,String i) {
        super(n,i);
    }
    @Override
    String role() {
        return "Volunteer";
    }
    @Override
    String responsibility() {
        return "Helps during events";
    }
    @Override
    List<String> permissions() {
        return List.of("Support Events");
    }
}
public class Notes {
    public static void main(String[] args) {
        List<Member> members=new ArrayList<>(List.of(
            new President("Himanshu Gupta","CLB101"),
            new Treasurer("Aarav Mehta","CLB102"),
            new Volunteer("Riya Sharma","CLB103"),
            new VicePresident("Kunal Patel","CLB104"),
            new Secretary("Neha Shah","CLB105"),
            new EventCoordinator("Aditya Verma","CLB106")
        ));
        String[] actions={
            "Manage Members","Approve Budget","Organize Events",
            "View Finances","Manage Records","Manage Attendance",
            "Manage Event Schedule","Support Events"
        };
        Scanner sc=new Scanner(System.in);
        System.out.println("========== COLLEGE CLUB ==========");
        System.out.printf("%-12s %-22s %-20s %-30s%n","ID","NAME","ROLE","RESPONSIBILITY");
        System.out.println("--------------------------------------------------------------------------");
        for(Member m:members) {
            System.out.printf("%-12s %-22s %-20s %-30s%n",
                m.getId(),m.getName(),m.role(),m.responsibility());
        }
        while(true) {
            System.out.print("\nEnter ID (or EXIT): ");
            String id=sc.nextLine().trim();
            if(id.equalsIgnoreCase("EXIT"))
                break;
            Member selected=null;
            for(Member m:members) {
                if(m.getId().equalsIgnoreCase(id)) {
                    selected=m;
                    break;
                }
            }
            if(selected==null) {
                System.out.println("Member not found!");
                continue;
            }
            System.out.println("\nHi, "+selected.getName());
            System.out.println("Role: "+selected.role());
            System.out.println("Work: "+selected.responsibility());
            System.out.println("\nChoose an activity:");
            for(int i=0;i<actions.length;i++)
                System.out.println((i+1)+". "+actions[i]);
            System.out.print("Your choice: ");
            try {
                int choice=Integer.parseInt(sc.nextLine());
                if(choice<1 || choice>actions.length) {
                    System.out.println("Invalid choice!");
                    continue;
                }
                String action=actions[choice-1];
                System.out.println("\nActivity: "+action);
                if(selected.canPerform(action))
                    System.out.println("Allowed!");
                else
                    System.out.println("Not allowed for your role.");
            } catch(NumberFormatException e) {
                System.out.println("Enter a valid number!");
            }
        }
        System.out.println("\nBye! Portal closed.");
        sc.close();
    }
}
