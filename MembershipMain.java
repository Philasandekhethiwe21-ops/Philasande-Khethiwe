import java.util.Scanner;       // This is the only main() method in t public static void main(String[] args) {
        // Create an input object     MembershipInput input = new MembershipInput();
     // Collect the member's full name
        String fullName = input.getFullName();

        // Collect the member ID
        String memberID = input.getMemberID();

        // Collect the number of months
        int months = input.getMonths();

        // Create a Membership object
        Membership member = new Membership(memberID, fullName, months);

        // Display the company motto
        MembershipCalculator.displayMotto();

        // Display membership details
        displayMembershipDetails(member);
    }

    // Displays all membership information
    public static void displayMembershipDetails(Membership member)     System.out.println("\n----- GYMFLEX MEMBERSHIP DETAILS -----");

        System.out.println("Member Name: " + member.getFullName())     System.out.println("Member ID: " + member.getMemberID());
        System.out.println("Number of Months: " + member.getMonths());
     System.out.printf(
                "Fee per M
                    Membership.FEE_PER_MO
                System.out.printf(
                "Total Fee
                    member.get
                            member.isPremium())     System.out.println(
                    "Premi
                se {     Syste
                            "Premium St                hip {
    // Constants shared by all 
                    c fina
                te membership data
                        int months;a  efault constructor
    public Membership() {
                     = "";Name  months = 0;
        totalFee = 0.0;
                    eterised constructor
    publi setM setFullName(fullName);
        setMonths(months);
                    
    // Setter for member ID
    public void setMemberID(String memberID) {
 

    // Setter for full name
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // Setter for months
    // The total fee is calculated automatically
    public void setMonths(int months) {
        this.months = months;
        this.totalFee = months * FEE_PER_MONTH;
    }

    // Getter for member ID
    public String getMemberID() {
        return memberID;
    }

    // Getter for full name
    public String getFullName() {
        return fullName;
    }

    // Getter for months
    public int getMonths() {
        return months;
    }

    // Getter for total fee
    public double getTotalFee() {
        return totalFee;
    }

    // Checks if the member qualifies for premium status
    public boolean isPremium() {
        return months >= PREMIUM_CUTOFF;
    }
}

class MembershipInput {
    private Scanner input;

    public MembershipInput() {
        input = new Scanner(System.in);
    }

    public String getName() {
        String name;

        while (true) {
            System.out.print("Enter your name: ");
            name = input.nextLine().trim();

            // Check that the name is not empty
            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be empty.");
            }
            // Check that the name contains letters only
            else if (!name.matches("[\\p{L}' -]+")) {
                System.out.println(
                        "Error: Name must contain letters only.");
            } else {
                return name;
            }
        }
    }

    public String getSurname() {
        String surname;

        while (true) {
            System.out.print("Enter your surname: ");
            surname = input.nextLine().trim();

            // Check that the surname is not empty
            if (surname.isEmpty()) {
                System.out.println("Error: Surname cannot be empty.");
            }
            // Check that the surname contains letters only
            else if (!surname.matches("[\\p{L}' -]+")) {
                System.out.println(
                        "Error: Surname must contain letters only.");
            } else {
                return surname;
            }
        }
    }

    public String getFullName() {
        String name = getName();
        String surname = getSurname();

        return name + " " + surname;
    }

    public String getMemberID() {
        int idNumber = 0;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print("Enter your member ID number: ");
                idNumber = Integer.parseInt(input.nextLine());

                if (idNumber > 0) {
                    valid = true;
                } else {
                    System.out.println(
                            "Invalid input. The ID number must be greater than zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input. Please enter a valid whole number.");
            }
        }

        return "GF" + idNumber;
    }

    public int getMonths() {
        int months = 0;
        boolean valid = false;

        while (!valid) {
            try {
                System.out.print(
                        "Enter the number of months you want to sign up for: ");

                months = Integer.parseInt(input.nextLine());

                if (months > 0) {
                    valid = true;
                } else {
                    System.out.println(
                            "Invalid input. The number of months must be greater than zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input. Please enter a valid whole number.");
            }
        }

        return months;
    }
}

class MembershipCalculator {
    // Calculates the total membership fee
    public static double calculateTotalFee(int months) {
        return months * Membership.FEE_PER_MONTH;
    }

    // Displays the company motto
    public static void displayMotto() {
        System.out.println("\nFit for Life, Every Day!!");
    }
}
