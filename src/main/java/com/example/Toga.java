/*
* File: Toga.java
* Author: Sallai András
* Copyright: 2026, Sallai András
* Group: szit.hu
* Date: 2026-03-03
* Github: https://github.com/oktatrefakt/
* Licenc: MIT
*/

/*
Neve: Fazekas Laura
Csoport: SZOFT_IIN
Refaktorálás: 2026-03-08 
*/

package com.example;

import java.util.Scanner;

public class Toga {

    public void sim() {
        
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingatlan települése: ");
            String cim = sc.nextLine();
            System.out.print("Ingatlan címe: ");
            String iranyitoszam = sc.nextLine();
            System.out.print("Ingatlan irányítószáma: ");
            String fem = sc.nextLine();
            Tal tal = new Tal();
            tal.név = cim;
            tal.anyag = iranyitoszam;
            tal.zip = Integer.parseInt(fem);
            System.out.println(tal.név + " " + tal.anyag + " " + tal.zip);
            Fem.getFem(tal.név + ":" + tal.anyag + ":" + tal.zip);
        }
    }
}
