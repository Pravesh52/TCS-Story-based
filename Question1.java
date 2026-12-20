// Ek highway par toll plaza hai. Gaadi ke type aur din ke hisaab se charge lagta hai:

// Car: ₹100
// Bus: ₹200
// Truck: ₹300
// Agar din Sunday hai to har gaadi par 10% discount milta hai.
// Agar gaadi ka number even hai to ₹20 ka extra tax lagta hai (discount ke baad).

// Aapko ek gaadi ka type (C, B, T), din (1 se 7, jahan 7 = Sunday) aur vehicle number diya jayega. Final toll amount print karo.

import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        char vantype=sc.next().charAt(0);
        int day=sc.nextInt();
        int vannumber=sc.nextInt();
        int amount=0;

        if(vantype=='C'||vantype=='c'){
            amount=100;
        }else if(vantype=='B'|| vantype=='b'){
            amount=200;

        }else if(vantype=='t'|| vantype=='T'){
            amount=300;
        }

        if(day<1 || day>7){
            System.out.println("invalid");
        }

        if(day==7){
            int discount=amount*10/100;
            amount=amount-discount;
        }

        if(vannumber%2==0){
            amount=amount+20;
        }

        System.out.println(amount);

        sc.close();



    }
}
