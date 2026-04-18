package org.spanner.clone.replication;

public class PaxosNode {
    private long proposalNumber;
    private Object value;
    private State state;

    private enum State {
        PROPOSER,
        ACCEPTOR,
        LEARNER
    }

    public PaxosNode(State state) {
        this.state = state;
        this.proposalNumber = 0;
    }

    public void propose(Object value) {
        this.value = value;
        // Implement Paxos propose logic
    }
}
