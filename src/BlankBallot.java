import java.io.IOException;

public class BlankBallot {
    public static Ballot generateBallot(int voterID) {
        System.out.println("Generating blank ballot for voter ID: " + voterID);

        // Create a new Ballot object
        Ballot blankBallot = new Ballot(voterID, "");

        // Simulate reading ballot data and creating Templates
        SDCard sdCard = new SDCard("ballotStore.txt", 'r');
        try {
            String ballotData = sdCard.readFile();

            // Example: Parse ballot data to create Templates
            String[] templatesData = ballotData.split("\n");
            for (String templateData : templatesData) {
                Template template = createTemplate(templateData);
                blankBallot.addTemplate(template);
            }
        } catch (IOException e) {
            System.err.println("Failed to read ballot data: " + e.getMessage());
            throw new RuntimeException(e);
        }

        System.out.println("Blank ballot generated: " + blankBallot);
        return blankBallot;
    }

    private static Template createTemplate(String data) {
        // Example template creation (data parsing can be improved)
        Template template = new Template();
        template.setHeader("Header: " + data);
        template.setDescription("Description for " + data);
        template.setConstraint(2); // Example: Select at most 2 options
        template.setOptions("Option A", "Option B", "Option C", "Option D", "Option E");
        template.setButtons("Back", "", "Next");
        return template;
    }
}
