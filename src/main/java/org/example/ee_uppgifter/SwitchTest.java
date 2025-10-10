package org.example.ee_uppgifter;

public class SwitchTest {
    public static void main(String[] args) {
        int day = 2;
        String dayName = "";

        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            default:
                dayName = "Unknown";
        }

        System.out.println(dayName);
    }
}
