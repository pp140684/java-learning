package com.university.techcorp.engine;

import com.university.techcorp.domain.*;
import com.university.techcorp.events.*;
import com.university.techcorp.ui.ConsoleUI;

import java.util.List;
import java.util.Random;

public class GameEngine {

    private Company company;
    private ConsoleUI ui;
    private int turn = 1;
    private boolean running = true;

    private Random random = new Random();

    public GameEngine(Company company, ConsoleUI ui) {
        this.company = company;
        this.ui = ui;
    }

    public void run() {

        while (running) {

            ui.showTurn(turn);

            if (turn != 1) {
                triggerEvent();
            }

            ui.showCompanyStatus(company);
            ui.showProjectsProgress(company);
            ui.showMenu();

            int choice = ui.readChoice();

            switch (choice) {
                case 1 -> {
                    if (workOneTurn())
                        endTurn();
                }
                case 2 -> {
                    if (hireRandomEmployee())
                        endTurn();
                }
                case 3 -> {
                    if (fireRandomEmployee())
                        endTurn();
                }
                case 0 -> running = false;
            }

            company.paySalaries();
            checkWinLose();
        }
    }

    private boolean workOneTurn() {
        for (Project p : company.getProjects()) {
            p.workOneTurn(company.getEmployees());
        }
        return true;
    }

    private void triggerEvent() {
        GameEvent event;

        if (random.nextBoolean()) {
            event = new MarketSlowdownEvent();
        } else {
            event = new BonusEvent();
        }

        event.apply(company);

        ui.showMessage("Event: " + event.getClass().getSimpleName());
    }

    private void checkWinLose() {
        if (company.getCash() <= 0) {
            ui.showMessage("BANKRUPTCY! GAME OVER");
            running = false;
        }

        if (company.allProjectsCompleted()) {
            ui.showMessage("YOU WIN!");
            running = false;
        }
    }

    private boolean hireRandomEmployee() {
        int type = random.nextInt(3);

        Employee e;

        switch (type) {
            case 0 -> e = new Developer();
            case 1 -> e = new Tester();
            case 2 -> e = new Manager();
            default -> e = new Developer();
        }

        company.hire(e);
        ui.showMessage("Hired: " + e.getClass().getSimpleName());

        return true;
    }

    private boolean fireRandomEmployee() {
        List<Employee> employees = company.getEmployees();

        if (employees.isEmpty()) {
            ui.showMessage("No employees to fire.");
            return false;
        }

        int index = random.nextInt(employees.size());
        Employee removed = employees.remove(index);

        ui.showMessage("Fired: " + removed.getClass().getSimpleName());
        return true;
    }

    private void endTurn() {
        triggerEvent();
        company.paySalaries();
        checkWinLose();
        turn++;
    }

}