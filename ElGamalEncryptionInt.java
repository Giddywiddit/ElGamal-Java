/**
 * ElGamalEncryptionInt.java
 * --------------------------------------------
 * Educational implementation of ElGamal public-key encryption in Java
 * 
 * This class allows encrypting an integer message using Bob's public key (p, g, h)
 * 
 * Author: Gideon Odutayo
 * License: MIT
 * Repository: https://github.com/Giddywiddit/ElGamal-Java
 * 
 * DISCLAIMER:
 * This implementation is for educational and demonstration purposes only.
 * It is NOT secure for real-world cryptography due to small key sizes and
 * lack of cryptographically secure randomness
 */

import java.util.Scanner;
import java.util.Random;

public class ElGamalEncryptionInt {

    // Efficient modular exponentiation using exponentiation by squaring
    public static int modExp(int base, int exp, int mod) {
        int result = 1;
        base = base % mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % mod;
            }
            exp = exp >> 1;
            base = (base * base) % mod;
        }
        return result;
    }

    // Encrypts integer message m using public key (p, g, h)
    public static int[] encrypt(int m, int p, int g, int h) {
        Random rand = new Random();
        int y = rand.nextInt(p - 3) + 2;  // random y ∈ [2, p−2]

        // Compute c1 = g^y mod p
        int c1 = modExp(g, y, p);

        // Compute shared secret s = h^y mod p
        int s = modExp(h, y, p);

        // Compute ciphertext c2 = (m * s) mod p
        int c2 = (m * s) % p;

        return new int[]{ c1, c2 };
    }

    // Main method for user interaction
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Bob's public key (p g h) separated by spaces:");
        String[] publicKeyParts = sc.nextLine().split(" ");
        int p = Integer.parseInt(publicKeyParts[0]);
        int g = Integer.parseInt(publicKeyParts[1]);
        int h = Integer.parseInt(publicKeyParts[2]);

        System.out.println("Enter the message (as an integer) to encrypt:");
        int m = sc.nextInt();

        int[] ciphertext = encrypt(m, p, g, h);

        System.out.println("Ciphertext (c1 c2):");
        System.out.println(ciphertext[0] + " " + ciphertext[1]);

        sc.close();
    }
}
