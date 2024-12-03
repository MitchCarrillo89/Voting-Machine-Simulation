public class Voting {
    private boolean votingDone = false;
    private boolean endThread = false;

    public void newVoter(String voterID){
        System.out.println("Voter ID: " + voterID);
        String filePath = "resources/ballot.txt";
        Ballot blankBallot = BlankBallot.generateBallot(voterID, filePath);

        if(endThread){return;}

        Ballot filledBallot = null;
        try {
            filledBallot = VotingProcess.vote(blankBallot);
            System.out.println("Voting complete: filled ballot for voter ID: " + voterID);
            System.out.println(filledBallot);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
            // TODO alert monitor
        }

        if(endThread){return;}

        VoteRecording.submitVote(filledBallot);

        votingDone = true;
    }

    public boolean votingDone(){
        return votingDone;
    }

    public void endThread(){
        endThread = true;
    }

    public void failureDetected(){
        endThread();
    }
}
