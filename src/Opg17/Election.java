package Opg17;

import java.util.ArrayList;

public class Election {
    ArrayList<Candidate> candidates;

    public Election(){
        candidates = new ArrayList<>();
    }

    public int getTotalVotes(){
        int totalVotes = 0;
        for (Candidate c : candidates){
            totalVotes += c.numberOfVotes;
        }
        return totalVotes;
    }

    public ArrayList<Candidate>getCandidatesFromParty(String party){
        ArrayList<Candidate>candidatesFromParty = new ArrayList<>();
        for(Candidate c : candidates){
            if(c.party.equals(party)){
                candidatesFromParty.add(c);
            }
        }
        return candidatesFromParty;
    }
}
