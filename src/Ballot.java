import java.util.ArrayList;
import java.util.Iterator;

public class Ballot {
    private ArrayList<Template> ballot;
    private int voterID;

    public Ballot(int voterID, String ballotData) {
        ballot = new ArrayList<>();
        this.voterID = voterID;
    }

    public void addTemplate(Template template){
        ballot.add(template);
    }

    public Iterator<Template> getTemplates(){
        return ballot.iterator();
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(Template template : ballot){
            sb.append("Voter ID: ").append(voterID).append("\n").append(template.toString());
        }
        return sb.toString();
    }
}
