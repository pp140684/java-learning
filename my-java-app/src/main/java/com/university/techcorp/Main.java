package com.university.techcorp;

import com.university.techcorp.domain.*;
import com.university.techcorp.engine.GameEngine;
import com.university.techcorp.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {

        Company company = new Company("TechCorp", 250000);

        company.hire(new Developer());
        company.hire(new Tester());
        company.hire(new Manager());
        company.hire(new Designer());

        company.addProject(new Project("Mobile App", 1000));

        ConsoleUI ui = new ConsoleUI();
        GameEngine engine = new GameEngine(company, ui);

        engine.run();
    }
}