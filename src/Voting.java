public class Voting {
    private boolean votingDone = false;
    private boolean endThread = false;

    public void newVoter(String voterID){
        Ballot blankBallot = BlankBallot.generateBallot(voterID);

        if(endThread){return;}

        Ballot filledBallot = null;
        try {
            filledBallot = VotingProcess.vote(blankBallot);
        } catch (InterruptedException e) {
            Monitor.getInstance().sdIssue();
            throw new RuntimeException(e);
            // TO DO alert monitor
        }

        if(endThread){return;}

        VoteRecording.submitVote(filledBallot);

        CardReader.getInstance().eraseEjectCard();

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
