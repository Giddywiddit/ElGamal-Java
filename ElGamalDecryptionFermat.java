/**
 * ElGamalDecryptionFermat.java
 * --------------------------------------------
 * Educational implementation of ElGamal decryption using Fermat's Little Theorem
 * 
 * This class allows decrypting an ElGamal ciphertext (c1, c2)
 * using Bob's private key (p, g, x)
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

public class ElGamalDecryptionFermat {

    // Efficient modular exponentiation (base^exp mod mod)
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

    // Decrypts ElGamal ciphertext (c1, c2) using private key (p, x)
    public static int decrypt(int c1, int c2, int p, int x) {
        // Shared secret: s = c1^x mod p
        int s = modExp(c1, x, p);

        // Compute modular inverse using Fermat's Little Theorem: s^(p−2) mod p
        int sInverse = modExp(s, p - 2, p);

        // Recover original message: m = (c2 * sInverse) mod p
        int m = (c2 * sInverse) % p;
        return m;
    }

    // Main method for user interaction
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your private key (p g x) separated by spaces:");
        String[] privateKeyParts = sc.nextLine().split(" ");
        int p = Integer.parseInt(privateKeyParts[0]);
        int g = Integer.parseInt(privateKeyParts[1]);
        int x = Integer.parseInt(privateKeyParts[2]);

        System.out.println("Enter the ciphertext (c1 c2) separated by spaces:");
        String[] ciphertextParts = sc.nextLine().split(" ");
        int c1 = Integer.parseInt(ciphertextParts[0]);
        int c2 = Integer.parseInt(ciphertextParts[1]);

        int m = decrypt(c1, c2, p, x);
        System.out.println("Recovered message: " + m);

        sc.close();
    }
}
