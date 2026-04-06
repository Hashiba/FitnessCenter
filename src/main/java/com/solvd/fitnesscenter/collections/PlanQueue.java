package com.solvd.fitnesscenter.collections;

import com.solvd.fitnesscenter.model.Plan;

import java.util.ArrayDeque;
import java.util.Queue;

public class PlanQueue<T extends Plan> {
    private Queue<T> plans;

    public PlanQueue() {
        plans = new ArrayDeque<>();
    }

    public void addPlan(T plan) {
        plans.offer(plan);
    }

    public T processNextPlan() {
        return plans.poll();
    }

    public T peekNextPlan() {
        return plans.peek();
    }

    public boolean isEmpty() {
        return plans.isEmpty();
    }

    public int size() {
        return plans.size();
    }
}
