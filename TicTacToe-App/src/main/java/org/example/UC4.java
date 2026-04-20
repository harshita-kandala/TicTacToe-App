package org.example;

public class UC4 {
    public static void main(String[] args){
        int slot =7;
        System.out.println("Row: "+ getRowFromSlot(slot));
        System.out.println("Column: "+ getColFromSlot(slot));
    }
    static int getRowFromSlot(int slot){
        int row = (slot -1)/3;
        return row;
    }

    static int getColFromSlot(int slot){
        int col = (slot -1)%3;
        return col;
    }
}
