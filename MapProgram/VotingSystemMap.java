import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class VotingSystemMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Integer> votes = new HashMap<>();

        System.out.print("How many candidates do you want to register? ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < count; i++) {
            System.out.print("Enter candidate name: ");
            String candidate = scanner.nextLine().trim();
            votes.put(candidate, 0);
        }

        while (true) {
            System.out.println("\n1. Cast vote");
            System.out.println("2. Show vote counts");
            System.out.println("3. Show winner");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = Integer.parseInt(scanner.nextLine().trim());

            if (option == 0) {
                break;
            }
            switch (option) {
                case 1 -> {
                    System.out.print("Enter candidate name to vote: ");
                    String candidate = scanner.nextLine().trim();
                    if (votes.containsKey(candidate)) {
                        votes.put(candidate, votes.get(candidate) + 1);
                        System.out.println("Vote recorded for " + candidate);
                    } else {
                        System.out.println("Candidate not found.");
                    }
                }
                case 2 -> {
                    System.out.println("Vote counts:");
                    for (Map.Entry<String, Integer> entry : votes.entrySet()) {
                        System.out.println(entry.getKey() + " = " + entry.getValue());
                    }
                }
                case 3 -> {
                    String winner = null;
                    int maxVotes = Integer.MIN_VALUE;
                    for (Map.Entry<String, Integer> entry : votes.entrySet()) {
                        if (entry.getValue() > maxVotes) {
                            maxVotes = entry.getValue();
                            winner = entry.getKey();
                        }
                    }
                    if (winner != null) {
                        System.out.println("Current winner: " + winner + " with " + maxVotes + " votes");
                    } else {
                        System.out.println("No votes cast yet.");
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
