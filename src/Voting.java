public class Voting {
    private boolean votingDone = false;

    public void newVoter(int voterID){
        Ballot blankBallot = BlankBallot.generateBallot(voterID);

        Ballot filledBallot = VotingProcess.processBallot(blankBallot);

        VoteRecording.submitVote(filledBallot);

        votingDone = true;
    }

    public boolean votingDone(){
        return votingDone;
    }

    public void endThread(){
        // TODO interrupt
    }

    public void failureDetected(){
        // TODO
    }
}
