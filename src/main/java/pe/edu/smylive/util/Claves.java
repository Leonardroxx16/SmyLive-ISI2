package pe.edu.smylive.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.*;
import java.util.Base64;

public final class Claves {
    private Claves() {}
    public static String crear(String clave) {
        byte[] sal = new byte[16]; new SecureRandom().nextBytes(sal);
        return Base64.getEncoder().encodeToString(sal) + ":" + Base64.getEncoder().encodeToString(derivar(clave, sal));
    }
    public static boolean verificar(String clave, String hash) {
        try { String[] p = hash.split(":"); return MessageDigest.isEqual(derivar(clave, Base64.getDecoder().decode(p[0])), Base64.getDecoder().decode(p[1])); }
        catch (RuntimeException ex) { return false; }
    }
    private static byte[] derivar(String clave, byte[] sal) {
        PBEKeySpec spec = new PBEKeySpec(clave.toCharArray(), sal, 210000, 256);
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); }
        catch (GeneralSecurityException ex) { throw new IllegalStateException(ex); }
        finally { spec.clearPassword(); }
    }
}
