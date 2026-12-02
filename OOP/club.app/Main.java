import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        
        Membership[] members = new Membership[4];
        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (int i = 0; i < members.length; i++) {
            System.out.println("Created: " + members[i].receipt());
        }

                try {
            Membership invalid = new BasicMembership("Tina", 0);
            System.out.println("Created: " + invalid.receipt());
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        
        int[] targetIndex = { 2, 2, 3, 0 };
        int[] freezeDays = { 20, 15, 30, 10 };

        for (int i = 0; i < targetIndex.length; i++) {
            Membership m = members[targetIndex[i]];
            int days = freezeDays[i];

            if (m instanceof Freezable) {
                Freezable f = (Freezable) m;
                try {
                    f.freeze(days);
                    System.out.println(m.getName() + ": frozen " + days + " day(s)");
                } catch (FreezeLimitException e) {
                    System.out.println(m.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(m.getName() + ": freezing not available for " + m.type());
            }
        }


        double totalFees = 0;
        for (int i = 0; i < members.length; i++) {
            totalFees += members[i].totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", totalFees));
    }
}
