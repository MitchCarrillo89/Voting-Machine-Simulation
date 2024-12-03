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

        SDCard sdCard = new SDCard(filePath, 'R'); // Use SDCard for reading
        try {
            sdCard.openFileForReading();
            String fileContents = sdCard.readFile();

            if (fileContents != null) {
                String[] lines = fileContents.split("\n");
                String ballotHeader = lines[0]; // First line is the header
                System.out.println("Ballot Header: " + ballotHeader);

                for (int i = 1; i < lines.length; i++) {
                    String[] parts = lines[i].split(", ");
                    if (parts.length < 3) continue;

                    Template template = new Template();
                    template.setHeader(parts[0]);
                    template.setConstraint(Integer.parseInt(parts[1]));

                    String[] options = new String[parts.length - 2];
                    System.arraycopy(parts, 2, options, 0, options.length);
                    template.setOptions(options);
                    template.setButtons("Back", "", "Next");

                    templates.add(template);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to load ballot templates. Returning an empty ballot.");
        } finally {
            try {
                sdCard.closeFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return templates;
    }
}
