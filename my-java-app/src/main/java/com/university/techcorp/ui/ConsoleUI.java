package com.university.techcorp.ui;

import com.university.techcorp.domain.Company;
import com.university.techcorp.domain.Project;

import java.util.Scanner;

public class ConsoleUI {

    private Scanner scanner = new Scanner(System.in);

    public void showTurn(int turn) {
        System.out.println("\nTURN: " + turn);
    }

    public void showCompanyStatus(Company company) {
        System.out.println("Cash: " + company.getCash());
    }

    public void showMenu() {
        System.out.println("1. Work");
        System.out.println("2. Hire employee");
        System.out.println("3. Fire employee");
        System.out.println("0. Exit");
    }

    public int readChoice() {
        return scanner.nextInt();
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showProjectsProgress(Company company) {
        for (Project p : company.getProjects()) {
            System.out.println(
                    p.getName() + ": " +
                            p.getProgress() + " / " +
                            p.getRequiredWork());
        }
    }

}