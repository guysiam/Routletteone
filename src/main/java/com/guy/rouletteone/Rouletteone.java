/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.guy.rouletteone;

import java.util.Scanner;

/**
 *
 * @author gsiam
 */
public class Rouletteone {

    public static void main(String[] args) {
        player Player = new player();
        Player.convert();
        Player.bet();
        
       
             
    }
    

    public Rouletteone(){
        
        
    }
    
    
    private void table(){
        
        
        
        
    }//class table

}

class player{
    int money;
    int Pchips;
    int Bchips;
    int Gchips;
    int Blchips;
    int Rchips;
    int totalChip;
    
    public player(){
        
        money = 1000;
        Pchips = 0;
        Bchips = 0;
        Gchips = 0;
        Blchips = 0;
        Rchips = 0;
        totalChip = 0;

        
    }
    
    public void cashCounter(){
        
        totalChip = (Pchips*500)+(Bchips*100)+(Gchips*25)+(Blchips*5)+(Rchips);
        
    }
    public void convert(){
        
        Scanner scanner = new Scanner(System.in);
        // purple = 500, black = 100, green = 25, blue = 5, red = 1
        
        System.out.println("You CURRENTLY HAVE: ");
        System.out.println("");
        System.out.println("PURPLE CHIPS - "+Pchips+" $"+Pchips*500);
        System.out.println("BLACK CHIPS - "+Bchips+" $"+Bchips*100);
        System.out.println("GREEN CHIPS - "+Gchips+" $"+Gchips*25);
        System.out.println("BLUE CHIPS - "+Blchips+" $"+Blchips*5);
        System.out.println("GREEN CHIPS - "+Rchips+" $"+Rchips*1);
        System.out.println("");
                
        System.out.println("");
        System.out.println("");
               
        System.out.println("You currently have: "+money+ " dollars.");
        System.out.println("Here are the chip values;");
        System.out.println("PURPLE --- $500");
        System.out.println("BLACK --- $100");      
        System.out.println("GREEN --- $25");
        System.out.println("BLUE --- $5");
        System.out.println("RED --- $1");
        
        System.out.println("How much money will you bet?");
        
        int moneyInput = scanner.nextInt();
        while(moneyInput > money){
            System.out.println("Insufficient balance.");
            System.out.println("How much money will you bet?");
            moneyInput = scanner.nextInt();
        }
        
        System.out.println("Confirmed.");
        
        
            Pchips = moneyInput/500;
            moneyInput = moneyInput - Pchips*500;
            Bchips = moneyInput/100;
            moneyInput = moneyInput - Bchips*100;
            Gchips = moneyInput/25;
            moneyInput = moneyInput - Gchips*25;
            Blchips = moneyInput/5;
            moneyInput = moneyInput - Blchips*5;
            Rchips = moneyInput/1;
            moneyInput = moneyInput - Rchips;
                       
        
        
        System.out.println("");
        System.out.println("You CURRENTLY HAVE: ");
        System.out.println("");
        System.out.println("PURPLE CHIPS - "+Pchips+" $"+Pchips*500);
        System.out.println("BLACK CHIPS - "+Bchips+" $"+Bchips*100);
        System.out.println("GREEN CHIPS - "+Gchips+" $"+Gchips*25);
        System.out.println("BLUE CHIPS - "+Blchips+" $"+Blchips*5);
        System.out.println("GREEN CHIPS - "+Rchips+" $"+Rchips*1);
        System.out.println("");
        
        
        
        
        
        
        
        
    }
    public int[] bet(){
        Scanner scanner = new Scanner(System.in);
        cashCounter();
        
        System.out.println("What would you like to bet on:");
        System.out.println("------------------------------");
        System.out.println("");
        System.out.println("1 - STRAIGHT UP");
        System.out.println("2 - SPLIT");
        System.out.println("3 - ODD / EVEN");
        System.out.println("4 - RED / BLACK");
        System.out.println("");

        
        int betType = scanner.nextInt();
        while(betType < 1 || betType > 4){
            
            System.out.println("Invalid option. Retry.");
            betType = scanner.nextInt();
            
        }
        
        System.out.print("BETTING - ");
        switch(betType){
            case 1:
                System.out.println("STRAIGHT");
                break;
            case 2:
                System.out.println("SPLIT");               
                break;
            case 3:
                System.out.println("ODD / EVEN");
                break;
            case 4:
                System.out.println("RED / BLACK");
        }
        
        System.out.println("");
        
        System.out.println("How much will you bet?");
        System.out.println("Your chips have a value of: "+totalChip);
        System.out.println("");
        System.out.print("$");
        int betAmount = scanner.nextInt();
        while(betAmount > totalChip){
            System.out.println("Insufficient funds.");
        }
             
        return new int[]{betType, betAmount};
        
        
    }
    

    
    
    
  
}//class player


   
    
    
    
    


