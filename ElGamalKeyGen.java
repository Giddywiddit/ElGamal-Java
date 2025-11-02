/**
 * ElGamalKeyGen.java
 * --------------------------------------------
 * Generates ElGamal public and private keys for educational use
 *
 * Author: Gideon Odutayo
 * License: MIT
 * Repository: https://github.com/Giddywiddit/ElGamal-Java
 */

import java.math.BigInteger;
import java.security.SecureRandom;

public class ElGamalKeyGen {

    private static final SecureRandom random = new SecureRandom();

    // Generates a probable prime number of the specified bit length
    public static BigInteger generatePrime(int bitLength) {
        return BigInteger.probablePrime(bitLength, random);
    }

    public static void main(String[] args) {
        System.out.println("🔑 Generating ElGamal key pair...\n");

        int bitLength = 16; // demo size — increase for stronger keys
        BigInteger p = generatePrime(bitLength);

        BigInteger g = new BigInteger(bitLength - 2, random).add(BigInteger.TWO);
        g = g.mod(p.subtract(BigInteger.TWO)).add(BigInteger.TWO);

        BigInteger x = new BigInteger(bitLength - 2, random).add(BigInteger.TWO);
        x = x.mod(p.subtract(BigInteger.TWO)).add(BigInteger.TWO);

        BigInteger h = g.modPow(x, p);

        System.out.println("✅ Key generation complete!");
        System.out.println("\nPublic key (p g h):");
        System.out.println(p + " " + g + " " + h);

        System.out.println("\nPrivate key (p g x):");
        System.out.println(p + " " + g + " " + x);
    }
}
