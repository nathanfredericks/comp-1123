package Assignment4Fredericks0300722;/*
 Course: COMP 1123 FA01, 2022
 Assignment 4
 Author: Nathan Fredericks
 Student ID: 0300722
 email address: 0300722f@acadiau.ca
 Date: 2023-02-16
 I certify that this code is my own. I have not broken any rules concerning Academic Dishonesty.
*/

import java.util.ArrayList;
import java.util.Scanner;

public class Assignment4Fredericks0300722 {
    // Get a list of players based on their position
    private static ArrayList<Player> findPosition(ArrayList<Player> players, char position) {
        ArrayList<Player> positionPlayers = new ArrayList<>();
        for (Player player : players) {
            if (player.position == position) { // Check if position matches position specified in function arguments
                positionPlayers.add(player);
            }
        }
        return positionPlayers;
    }

    private static void printTeam(ArrayList<Player> players, String teamName) {
        System.out.println(teamName + "'s roster");
        ArrayList<Player> forwards = findPosition(players, 'F');
        ArrayList<Player> defence = findPosition(players, 'D');
        ArrayList<Player> goalies = findPosition(players, 'G');
        // Loop through each position in order printing their players
        for (Player player : forwards) {
            System.out.println(player);
        }
        for (Player player : defence) {
            System.out.println(player);
        }
        for (Player player : goalies) {
            System.out.println(player);
        }
    }

    // Calculate total number of points for a team
    private static int calculateTeamPoints(ArrayList<Player> players) {
        int totalPoints = 0;
        for (Player player : players) {
            totalPoints += player.getTotalPoints(); // Add player's points to total
        }
        return totalPoints;
    }

    private static ArrayList<Player> fillTeam(String teamName) {
        ArrayList<Player> players = new ArrayList<>(); // Empty list of players
        int numGoalies = 0; // Number of goalies on the team
        System.out.println("Please enter " + teamName + "'s roster");
        while (true) {
            Scanner scan = new Scanner(System.in);
            // Get surname
            String playerSurname;
            if (players.size() < 1) { // If there is already a player added, change wording to "another" player
                System.out.println("Enter \"None\" for the surname to quit");
            } else {
                System.out.println("Please enter another player name (\"None\" to quit)");
            }
            playerSurname = scan.nextLine();
            if (playerSurname.equals("None")) break; // Stop asking for input when "None" is inputted
            // Get valid player number
            int playerNumber;
            boolean invalidNumber = false;
            while (true) {
                if (invalidNumber) {
                    System.out.println("Please enter a valid number (4-79)");
                } else {
                    System.out.println("Please enter " + playerSurname + "'s number (between 4-79)");
                }
                String numberStr = scan.nextLine();
                int number = Integer.parseInt(numberStr);
                if (number >= 4 && number <= 79) { // Ensure the number inputted is between 0 and 79 inclusive
                    playerNumber = number;
                    break;
                } else { // Handle invalid number (bad input)
                    invalidNumber = true;
                }
            }
            // Get valid player position
            char playerPosition;
            boolean invalidPosition = false;
            boolean tooManyGoalies = false;
            while (true) {
                if (invalidPosition) {
                    System.out.println("Please enter a valid position [F, D, G]");
                } else if (tooManyGoalies) {
                    System.out.println("We already have 3 goalies, try another position");
                } else {
                    System.out.println("Please enter a position (one of [F, D, G])");
                }
                String position = scan.nextLine();
                if (position.equals("G")) { // Check if player is a goalie
                    if (numGoalies == 3) { // If there are already too many goalies, retry
                        tooManyGoalies = true;
                    } else {
                        numGoalies++; // Increment one to numGoalies
                        playerPosition = position.charAt(0); // Set playerPosition to char 'F', 'D', or 'G'
                        break;
                    }
                } else if (position.equals("F") || position.equals("D")) { // Check if player is any of the other two options
                    playerPosition = position.charAt(0); // Set playerPosition to char 'F', 'D', or 'G'
                    break;
                } else { // Handle invalid position (bad input)
                    invalidPosition = true;
                }
            }
            // Get valid player goals
            int playerGoals;
            boolean invalidGoals = false;
            while (true) {
                if (invalidGoals) {
                    System.out.println("Please enter a number between 0 and 40");
                } else {
                    System.out.println("Please enter " + playerSurname + "'s goal total");
                }
                String goalsStr = scan.nextLine();
                int goals = Integer.parseInt(goalsStr);
                if (goals >= 0 && goals <= 40) { // Ensure the number inputted is between 0 and 40 inclusive
                    playerGoals = goals;
                    break;
                } else { // Handle invalid assists total (bad input)
                    invalidGoals = true;
                }
            }
            // Get valid player assists
            int playerAssists;
            boolean invalidAssists = false;
            while (true) {
                if (invalidAssists) {
                    System.out.println("Please enter a number between 0 and 60");
                } else {
                    System.out.println("Please enter " + playerSurname + "'s assist total");
                }
                String assistsStr = scan.nextLine();
                int assists = Integer.parseInt(assistsStr);
                if (assists >= 0 && assists <= 60) { // Ensure the number inputted is between 0 and 60 inclusive
                    playerAssists = assists;
                    break;
                } else { // Handle invalid assists total (bad input)
                    invalidAssists = true;
                }
            }
            // Add player to players ArrayList
            Player player = new Player(playerSurname, playerPosition, playerNumber, playerGoals, playerAssists);
            players.add(player);
        }
        return players;
    }

    public static void main(String[] args) {
        // Prompt for team name input
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter team 1 name");
        String teamName1 = scan.nextLine();
        System.out.println("Enter team 2 name");
        String teamName2 = scan.nextLine();
        // Prompt for players
        ArrayList<Player> team1 = fillTeam(teamName1);
        ArrayList<Player> team2 = fillTeam(teamName2);
        // Print teams
        printTeam(team1, teamName1);
        printTeam(team2, teamName2);
        // Calculate points and print winning team
        int teamPoints1 = calculateTeamPoints(team1);
        int teamPoints2 = calculateTeamPoints(team2);
        if (teamPoints1 > teamPoints2) {
            System.out.println(teamName1 + " had more points (" + teamPoints1 + "-" + teamPoints2 + ")");
        } else {
            System.out.println(teamName2 + " had more points (" + teamPoints2 + "-" + teamPoints1 + ")");
        }
    }
}
