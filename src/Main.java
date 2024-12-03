import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Template> templates = new ArrayList<>();;

    public static void main(String[] args) throws IOException, InterruptedException {
        Voting voting = new Voting();
        voting.newVoter(1);
    }
}



