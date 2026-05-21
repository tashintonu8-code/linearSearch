import java.util.Scanner;
public class LinearSearch{ 
    public static void main(String [] args){
        int arr[] = new int[10];
    Scanner sc = new Scanner (System.in);
    for(int i = 0; i < 10; i++){
        System.out.print("Enter a number:");
        arr[i] = sc.nextInt();
    }
     int key = sc.nextInt();
     for(int i = 0; i < 10; i++){
        if (arr[i]==key){
        System.out.print ("Found");
        }    
     }
    }
    
}