/*
* File: Fem.java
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

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;

public class Fem {
    public static void getFem(String fem) {
        try {
            FileWriter fw = new FileWriter("adat.txt", Charset.forName("utf-8"), true);
            fw.write(fem);
            fw.write("\n");
            fw.close();
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
