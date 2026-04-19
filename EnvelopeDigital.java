import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class EnvelopeDigital {

    public static void main(String[] args) throws Exception {
        
        String mensagemOriginal = "Dados confidenciais do sistema: migracao autorizada.";
        System.out.println("Mensagem Original: " + mensagemOriginal);

        // [Passo 1] Gere um par de chaves RSA-2048 (O destinatário)
        KeyPairGenerator rsaKeyGen = KeyPairGenerator.getInstance("RSA");
        rsaKeyGen.initialize(2048);
        KeyPair parDeChavesDestinatario = rsaKeyGen.generateKeyPair();
        PublicKey chavePublica = parDeChavesDestinatario.getPublic();
        PrivateKey chavePrivada = parDeChavesDestinatario.getPrivate();

        // [Passo 2] Gere uma chave simétrica AES-256 (A chave rápida)
        KeyGenerator aesKeyGen = KeyGenerator.getInstance("AES");
        aesKeyGen.init(256);
        SecretKey chaveAES = aesKeyGen.generateKey();

        // [Passo 3] Cifre uma mensagem de texto claro usando a chave AES
        Cipher aesCipher = Cipher.getInstance("AES/GCM/NoPadding");
        aesCipher.init(Cipher.ENCRYPT_MODE, chaveAES);
        
        // Extraindo o IV gerado pelo Java
        byte[] iv = aesCipher.getIV();
        byte[] mensagemCifrada = aesCipher.doFinal(mensagemOriginal.getBytes());


        Cipher rsaCipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        rsaCipher.init(Cipher.ENCRYPT_MODE, chavePublica);
        

        byte[] bytesDaChaveAES = chaveAES.getEncoded(); 
        byte[] chaveAESTrancada = rsaCipher.doFinal(bytesDaChaveAES);

        System.out.println("\n--- Dados Trafegados na Rede ---");
        System.out.println("Mensagem Cifrada (AES)   : " + Base64.getEncoder().encodeToString(mensagemCifrada));
        System.out.println("Vetor de Inicialização   : " + Base64.getEncoder().encodeToString(iv));
        System.out.println("Chave AES Trancada (RSA) : " + Base64.getEncoder().encodeToString(chaveAESTrancada));

        rsaCipher.init(Cipher.DECRYPT_MODE, chavePrivada);
        byte[] bytesDecifrados = rsaCipher.doFinal(chaveAESTrancada); //
        

        SecretKey chaveAESRecuperada = new SecretKeySpec(bytesDecifrados, "AES"); //



        aesCipher.init(Cipher.DECRYPT_MODE, chaveAESRecuperada, new GCMParameterSpec(128, iv));
        byte[] mensagemDecifradaBytes = aesCipher.doFinal(mensagemCifrada);
        String mensagemDecifrada = new String(mensagemDecifradaBytes);

        System.out.println("\n--- Resultado no Destinatário ---");
        System.out.println("Mensagem Lida: " + mensagemDecifrada);
    }
}