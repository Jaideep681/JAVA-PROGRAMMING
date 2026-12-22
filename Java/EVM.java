import java.util.Scanner;

public class EVM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] candidates = { "Candidate 1", "Candidate 2", "Candidate 3", "Candidate 4" };
        int n = candidates.length;
        int[] votes = new int[n];
        int total_votes = 0;
        int choice;

        do {
            System.out.println("\n====== ELECTRONIC VOTING MACHINE ======");
            System.out.println("1. Cast Vote");
            System.out.println("2. Display Results");
            System.out.println("0. Exit");
            System.out.print("Enter your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n------ Candidate List ------");
                    for (int i = 0; i < n; i++) {
                        System.out.println((i + 1) + ". " + candidates[i]);
                    }
                    System.out.print("Enter your vote (1-" + n + "): ");
                    int vote = sc.nextInt();
                    
                    if (vote >= 1 && vote <= n) {
                        votes[vote - 1]++;
                        total_votes++;
                        System.out.println("Vote Cast Successfully!!");
                    } else {
                        System.out.println("Wrong Choice, Please try again...");
                    }
                    break;

                case 2:
                    System.out.println("\n------ Display Results ------");
                    System.out.println("Total Votes: " + total_votes);
                    for (int i = 0; i < n; i++) {
                        System.out.println(candidates[i] + " : " + votes[i]);
                    }

                    System.out.println("\n------ Result Time ------");
                    if (total_votes == 0) {
                        System.out.println("Total Votes is 0.");
                        System.out.println("No winner this time!!");
                    } else {
                        // Find the maximum number of votes
                        int max_votes = votes[0];
                        for (int i = 1; i < n; i++) {
                            if (votes[i] > max_votes) {
                                max_votes = votes[i];
                            }
                        }

                        // Check if there is a tie for the maximum votes
                        int winnerCount = 0;
                        for (int i = 0; i < n; i++) {
                            if (votes[i] == max_votes) {
                                winnerCount++;
                            }
                        }

                        // Print results based on tie or clear winner
                        if (winnerCount > 1) {
                            System.out.println("There is a tie between the following candidates:");
                            for (int i = 0; i < n; i++) {
                                if (votes[i] == max_votes) {
                                    System.out.println(candidates[i] + " with " + votes[i] + " votes.");
                                }
                            }
                        } else {
                            // Find the single winner's index
                            int winnerIndex = 0;
                            for (int i = 0; i < n; i++) {
                                if (votes[i] == max_votes) {
                                    winnerIndex = i;
                                    break;
                                }
                            }
                            System.out.println(candidates[winnerIndex] + " is the Winner!");
                            System.out.println("Votes received: " + votes[winnerIndex]);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting EVM...");
                    break;

                default:
                    System.out.println("Invalid Choice! Please try again!");
                    break;
            }
        } while (choice != 0);

        sc.close();
    }
}

/* OUTPUT

====== ELECTRONIC VOTING MACHINE ======
1. Cast Vote
2. Display Results
0. Exit
Enter your Choice: 1

------ Candidate List ------
1. Candidate 1
2. Candidate 2
3. Candidate 3
4. Candidate 4
Enter your vote (1-4): 1
Vote Cast Successfully!!

====== ELECTRONIC VOTING MACHINE ======
1. Cast Vote
2. Display Results
0. Exit
Enter your Choice: 
1

------ Candidate List ------
1. Candidate 1
2. Candidate 2
3. Candidate 3
4. Candidate 4
Enter your vote (1-4): 2
Vote Cast Successfully!!

====== ELECTRONIC VOTING MACHINE ======
1. Cast Vote
2. Display Results
0. Exit
Enter your Choice: 1

------ Candidate List ------
1. Candidate 1
2. Candidate 2
3. Candidate 3
4. Candidate 4
Enter your vote (1-4): 1
Vote Cast Successfully!!

====== ELECTRONIC VOTING MACHINE ======
1. Cast Vote
2. Display Results
0. Exit
Enter your Choice: 2

------ Display Results ------
Total Votes: 3
Candidate 1 : 2
Candidate 2 : 1
Candidate 3 : 0
Candidate 4 : 0

------ Result Time ------
Candidate 1 is the Winner!
Votes received: 2

====== ELECTRONIC VOTING MACHINE ======
1. Cast Vote
2. Display Results
0. Exit
Enter your Choice: 1

------ Candidate List ------
1. Candidate 1
2. Candidate 2
3. Candidate 3
4. Candidate 4
Enter your vote (1-4): 2
Vote Cast Successfully!!

====== ELECTRONIC VOTING MACHINE ======
1. Cast Vote
2. Display Results
0. Exit
Enter your Choice: 2

------ Display Results ------
Total Votes: 4
Candidate 1 : 2
Candidate 2 : 2
Candidate 3 : 0
Candidate 4 : 0

------ Result Time ------
There is a tie between the following candidates:
Candidate 1 with 2 votes.
Candidate 2 with 2 votes.

====== ELECTRONIC VOTING MACHINE ======
1. Cast Vote
2. Display Results
0. Exit
Enter your Choice: 0
Exiting EVM...

=== Code Execution Successful ===

*/