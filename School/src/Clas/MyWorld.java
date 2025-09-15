package Clas;

import java.util.Random;

public class MyWorld {

public static void main(String[] args) {
Random rd = new Random();
int [] array = new int [100];
int sum=0;

for(int i=0;i<100;i++) {
int a= rd.nextInt((100-1)+1)+1;
array[i] = a; 
}
for(int number:array) {
sum += number;
}
System.out.println("ЦђБе :"+sum/100);
}

}
