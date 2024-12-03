import java.util.ArrayList;
import java.util.ListIterator;

public class Ballot {
    private ArrayList<Template> ballot;
    private String voterID;

    public Ballot(String voterID) {
        ballot = new ArrayList<>();
        this.voterID = voterID;
    }

    public void addTemplate(Template template){
        ballot.add(template);
    }

    public ListIterator<Template> getTemplates(){
        return ballot.listIterator();
    }

    public int size(){
        return ballot.size();
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(Template template : ballot){
            sb.append("Voter ID: ").append(voterID).append("\n").append(template.toString());
        }
        return sb.toString();
    }
}
