import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.IOException;

public class PolicyDemo 
{
    public static void main(String[] args) throws IOException 
    {
        File file = new File("PolicyInformation.txt");
        Scanner scanner = new Scanner(file);

        ArrayList<Policy> policies = new ArrayList<>();
        int smokerCount = 0;
        int nonSmokerCount = 0;

        while (scanner.hasNext()) 
        {
            int pNum = scanner.nextInt();
            scanner.nextLine();

            String provider = scanner.nextLine();
            
            String firstName = scanner.nextLine();
            
            String lastName = scanner.nextLine();
            
            int age = scanner.nextInt();
            scanner.nextLine();

            String smoke = scanner.nextLine();
            
            double height = scanner.nextDouble();
            
            double weight = scanner.nextDouble();
            
            if (scanner.hasNextLine()) 
            {
                scanner.nextLine();
            }
            
            if (scanner.hasNextLine()) 
            {
                scanner.nextLine();
            }

            PolicyHolder holder = new PolicyHolder(firstName, lastName, age, smoke, height, weight);
            Policy policy = new Policy(pNum, provider, holder);
            policies.add(policy);

            if (smoke.equalsIgnoreCase("smoker")) 
            {
                smokerCount++;
            } 
            else 
            {
                nonSmokerCount++;
            }
        }

        // Output using Traditional For-Loop
        for (int i = 0; i < policies.size(); i++) 
        {
            System.out.println(policies.get(i));
            System.out.println();
        }

        System.out.println("There were " + Policy.getPolicyCount() + " Policy objects created.");
        System.out.println("The number of policies with a smoker is: " + smokerCount);
        System.out.println("The number of policies with a non-smoker is: " + nonSmokerCount);
        
        scanner.close();
    }
}