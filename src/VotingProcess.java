import java.util.Iterator;

public class VotingProcess {
    public static Ballot processBallot(Ballot blankBallot) {
        System.out.println("Starting voting process for voter ID: " + blankBallot);

        Iterator<Template> templates = blankBallot.getTemplates();

        // Simulate processing each Template
        while (templates.hasNext()) {
            Template template = templates.next();
            processTemplate(template);
        }

        System.out.println("Voting process completed for voter ID.");
        return blankBallot;
    }

    private static void processTemplate(Template template) {
        System.out.println("Processing template: " + template.getHeader());
        System.out.println(template.getDescription());
        System.out.println(template.getConsdesc());

        // Simulate user selections
        for (int i = 0; i < template.getOptions().size(); i++) {
            if (i < template.getConstraint()) {
                template.getOptions(i).setSecond(true); // Select options up to the constraint
            }
        }

        System.out.println("Selected options for template: " + template);
    }
}
