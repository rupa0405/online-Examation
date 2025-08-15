package com;

import java.util.Scanner;

public class User {
	   String username;
	    String password;

	    User(String username, String password) {
	        this.username = username;
	        this.password = password;
	    }

	    void updateProfile(String newUsername, String newPassword) {
	        this.username = newUsername;
	        this.password = newPassword;
	        System.out.println("Profile updated successfully.");
	    }
	}

	 class OnlineExamSystem {
	    static Scanner sc = new Scanner(System.in);
	    static User user = new User("admin", "1234");

	    public static void main(String[] args) {
	        if (login()) {
	            System.out.println("\nLogin successful!");
	            int choice;
	            do {
	                System.out.println("\n--- Online Examination Menu ---");
	                System.out.println("1. Update Profile");
	                System.out.println("2. Start Exam");
	                System.out.println("3. Logout");
	                System.out.print("Choose an option: ");
	                choice = sc.nextInt();

	                switch (choice) {
	                    case 1:
	                        updateProfile();
	                        break;
	                    case 2:
	                        startExam();
	                        break;
	                    case 3:
	                        System.out.println("Logged out successfully.");
	                        break;
	                    default:
	                        System.out.println("Invalid option.");
	                }
	            } while (choice != 3);
	        } else {
	            System.out.println("Login failed.");
	        }
	    }

	    static boolean login() {
	        System.out.print("Enter username: ");
	        String uname = sc.next();
	        System.out.print("Enter password: ");
	        String pass = sc.next();
	        return uname.equals(user.username) && pass.equals(user.password);
	    }

	    static void updateProfile() {
	        System.out.print("Enter new username: ");
	        String newUname = sc.next();
	        System.out.print("Enter new password: ");
	        String newPass = sc.next();
	        user.updateProfile(newUname, newPass);
	    }

	    static void startExam() {
	        System.out.println("\nChoose Subject:");
	        System.out.println("1. Java\n2. Python");
	        int subject = sc.nextInt();

	        int score = 0;
	        long startTime = System.currentTimeMillis();
	        long endTime = startTime + 30 * 1000; // 30 seconds timer

	        String[][] questions = {
	            {"Java is platform independent? (yes/no)", "yes"},
	            {"Inheritance supports code reusability? (yes/no)", "yes"},
	            {"Java supports pointers? (yes/no)", "no"}
	        };

	        for (int i = 0; i < questions.length; i++) {
	            if (System.currentTimeMillis() > endTime) {
	                System.out.println("Time up! Auto-submitted.");
	                break;
	            }
	            System.out.print("Q" + (i + 1) + ": " + questions[i][0] + " ");
	            String answer = sc.next();
	            if (answer.equalsIgnoreCase(questions[i][1])) {
	                score++;
	            }
	        }

	        System.out.println("Exam finished. Score: " + score + "/" + questions.length);
	    }

}
