package org.dsa.extra.problem;

import java.util.Arrays;

public class PrimeNumber {
    public static void main(String[] args) {
        int n = 6;
//        System.out.println("Number is Prime : "+PrimeNumber(n));

        System.out.println(countPrimesSieve(7));
    }

//    Sieve of Eratosthenes
    public static int countPrimesSieve(int n){
        boolean[] primes = new boolean[n+1];
        Arrays.fill(primes,true);
        int counter =0;
        for(int i=2; i<n; i++){
            if(primes[i]){
                counter++;
                for (int j=2*i; j<n; j=j+i){
                    primes[j]=false;
                }
            }
        }
        return counter;
    }

    public static int countPrimes(int n){
        int counter = 0;
        if(n<=1) return 0;

        for(int i=2; i<n; i++){
           if (primeNumber(i)){
               counter++;
           }
        }
        return counter;
    }

    public static boolean primeNumber(int n){

        for (int i=2; i * i<=n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
