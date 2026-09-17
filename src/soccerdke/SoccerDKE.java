/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package soccerdke;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Contributor
 */
public class SoccerDKE {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int count = 0;
        String result = "";

        String team = "", team1 = "";
        int score = 0;
        int oa = 0, oa1 = 0;
        int loop = 0, w = 0, l = 0, d = 0;

        for (loop = 1; loop <= 3; loop++) {
            oa = 0;
            w = 0;
            l = 0;
            d = 0;
            team = JOptionPane.showInputDialog("Please enter the team name");
            for (count = 1; count <= 3; count++) {

                result = JOptionPane.showInputDialog("Please enter the result for the match (W/L/D)");

                switch (result.toUpperCase()) {

                    case "W":
                        score = 5;
                        w++;
                        break;
                    case "L":
                        score = 1;
                        l++;
                        break;
                    case "D":
                        score = 2;
                        d++;
                    default:
                }
                oa = score + oa;

                if (oa > oa1) {
                    oa1 = oa;
                    team1 = team;
                }
            }
            JOptionPane.showMessageDialog(null, "Team Name: " + team.toUpperCase() + "\t Team score: " + oa
                    + "\nWins: " + w + "\t Losses " + l + "\t Draws " + d);

        }
        JOptionPane.showMessageDialog(null, "The winning team is: " + team1.toUpperCase() + "\n With " + oa1 + " score");

    }

}
