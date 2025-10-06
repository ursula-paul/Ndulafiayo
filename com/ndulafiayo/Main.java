package com.ndulafiayo;

//public class Main {
//    public static void main(String[] args){
//
//    }


import com.ndulafiayo.community.community;

    public class Main {
        public static void main(String[] args) {
            // Create a new Community object
            community enugu = new community(
                    "Enugu",
                    "Enugu",
                    "The Coal City State",
                    123000,
                    23
            );

            // Print the community details
            System.out.println("Welcome to ndulafiayo - Life, Health, and Joy for All!");
            System.out.println(enugu);


        }
    }
