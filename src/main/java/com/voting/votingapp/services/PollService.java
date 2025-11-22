package com.voting.votingapp.services;


import com.voting.votingapp.model.OptionVote;
import com.voting.votingapp.model.Poll;
import com.voting.votingapp.repositoryies.PollRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PollService {

    private final PollRepository pollRepository;

    public PollService(PollRepository pollRepository) {
        this.pollRepository = pollRepository;
    }

    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public ResponseEntity<Poll> getPollById(Long id) {
        return pollRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void vote(Long pollId, int optionIndex) {
        //get poll for bd
        Poll poll = pollRepository.findById(pollId).orElseThrow(() -> new RuntimeException("Poll not found"));

        //get options
        List<OptionVote> options =poll.getOptions();

        //get users vote then increment the vote

        if(optionIndex <0 || optionIndex >= options.size() ){
            throw new IllegalArgumentException("Invalid option index");
        }

        //select the option

        OptionVote selectOption = options.get(optionIndex);

        //increment the vote for selected option

        selectOption.setVoteCount(selectOption.getVoteCount()+1);

        //save the increment data
        pollRepository.save(poll);
    }
}
