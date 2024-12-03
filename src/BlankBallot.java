import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class BlankBallot {
    public static Ballot generateBallot(String voterID, String filePath) {
        System.out.println("Generating blank ballot for voter ID: " + voterID);
        Ballot ballot = new Ballot(voterID);

        ArrayList<Template> templates = loadBallotTemplates(filePath);

        // Add the templates to the ballot
        for (Template template : templates) {
            ballot.addTemplate(template);
        }

        return ballot;
    }

    private static ArrayList<Template> loadBallotTemplates(String filePath) {
        ArrayList<Template> templates = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String ballotHeader = reader.readLine(); // Read ballot name/header
            System.out.println("Ballot Header: " + ballotHeader);

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");
                if (parts.length < 3) continue; // Skip invalid lines

                Template template = new Template();
                template.setHeader(parts[0]); // Proposition name
                template.setConstraint(Integer.parseInt(parts[1])); // Constraint
                String[] options = new String[parts.length - 2];
                System.arraycopy(parts, 2, options, 0, options.length); // Extract options
                template.setOptions(options);
                template.setButtons("Back", "", "Next"); // Default buttons

                templates.add(template);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to load ballot templates. Returning an empty ballot.");
        }

        return templates;
    }
}
