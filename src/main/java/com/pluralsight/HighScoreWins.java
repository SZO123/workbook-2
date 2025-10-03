package com.pluralsight;

import java.util.Scanner;

public class HighScoreWins {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the game score (format Home:Visitor|HomeScore:VisitorScore):");
        String input = scanner.nextLine().trim();

        String[] parts = input.split("\\|");
        String teamsPart = parts[0];
        String scoresPart = parts[1];

        String[] teams = teamsPart.split(":");
        String homeTeam = teams[0];
        String visitorTeam = teams[1];

        String[] scores = scoresPart.split(":");
        int homeScore = Integer.parseInt(scores[0].trim());
        int visitorScore = Integer.parseInt(scores[1].trim());

        String winner;
        if (homeScore > visitorScore) {
            winner = homeTeam;
        } else if (visitorScore > homeScore) {
            winner = visitorTeam;
        } else {
                winner = "No winner";
            }
        System.out.println("The winner is: " + winner);
        }
    }


