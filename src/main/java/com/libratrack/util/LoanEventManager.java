package com.libratrack.util;

import java.util.ArrayList;
import java.util.List;

import com.libratrack.model.Loan;

public class LoanEventManager {

    private final List<LoanObserver> observers = new ArrayList<>();

    public void addObserver(LoanObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(LoanObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Loan loan, String action) {
        for (LoanObserver observer : observers) {
            observer.onLoanUpdated(loan, action);
        }
    }
}