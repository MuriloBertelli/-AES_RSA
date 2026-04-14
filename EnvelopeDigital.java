import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;


public class EnvelopeDigital {
    public static void main(String[] args) throws Exception{


        
        String mensagemOrginal = "Dados confidenciais do sistema: migracao autorizada";
        System.out.println("Mensagem Original: "+ mensagemOrginal);

        // criando e trancando o pacote


        // [passo 1] - Gere um par de chaves RSA-2048 (O destinatario)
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

        // Extraindo o IV gerado pelo Java (Necessário para o modo GCM)
        byte[] iv = aesCipher.getIV();
        byte[] mensagemCifrada = aesCipher.doFinal(mensagemOrginal.getBytes());

        // [Passo 4] Cifre a chave AES usando a Chave Pública RSA (Trancando o envelope)
        
        // Extraindo os bytes brutos da chave AES antes de cifrar com RSA
        // =====================================================================
        // DESTINATÁRIO (Abrindo e lendo o envelope)
        // =====================================================================

        // [Passo 5] Simule o destinatário: use a Chave Privada RSA para destrancar a chave AES...
        // Reconstruindo o objeto SecretKey para uso no Cipher AES
        // ... e então decifre a mensagem original
        // Utilizando o IV recebido e configurando o GCMParameterSpec com 128 bits de tag










    }
}