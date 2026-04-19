# Envelope Digital - Implementação de Criptografia Híbrida

## Visão Geral
Este repositório contém a implementação do padrão arquitetural conhecido como "Envelope Digital". O projeto demonstra a aplicação de criptografia híbrida em Java, combinando a alta performance da criptografia simétrica (AES) para o tráfego de dados com a segurança da criptografia assimétrica (RSA) para a troca segura de chaves.

A implementação simula o núcleo operacional de protocolos de rede seguros (como HTTPS/TLS), estabelecendo um túnel de comunicação confiável sobre um canal potencialmente inseguro.

## Arquitetura e Algoritmos
O sistema foi desenvolvido utilizando exclusivamente as bibliotecas criptográficas nativas do Java (`java.security` e `javax.crypto`), dispensando dependências externas.

* **Camada de Transporte (Segurança):** * **Algoritmo:** RSA (Rivest-Shamir-Adleman)
    * **Tamanho da Chave:** 2048 bits
    * **Transformação:** `RSA/ECB/OAEPWithSHA-256AndMGF1Padding`
    * **Objetivo:** Cifrar e transportar a chave de sessão temporária de forma segura.
* **Camada de Dados (Performance):** * **Algoritmo:** AES (Advanced Encryption Standard)
    * **Tamanho da Chave:** 256 bits
    * **Transformação:** `AES/GCM/NoPadding`
    * **Objetivo:** Cifrar o payload de dados. O modo GCM (Galois/Counter Mode) foi adotado por prover confidencialidade e autenticação da mensagem simultaneamente.

## Fluxo de Execução
O ciclo de vida da aplicação é dividido em duas etapas principais:

**1. Remetente (Empacotamento):**
1. Geração do par de chaves RSA (simulando as credenciais do destinatário).
2. Geração da chave simétrica AES (chave de sessão).
3. Cifragem da mensagem de texto claro utilizando AES-GCM, com extração do Vetor de Inicialização (IV).
4. Cifragem da chave simétrica AES utilizando a Chave Pública RSA do destinatário.

**2. Destinatário (Desempacotamento):**
1. Utilização da Chave Privada RSA para decifrar a chave simétrica recebida.
2. Reconstrução da instância da chave AES no ambiente local.
3. Decifragem do payload original utilizando a chave AES recuperada e o IV recebido.

## Requisitos
* Java Development Kit (JDK) 8 ou superior.

## Como Executar
Clone o repositório para o seu ambiente local e acesse o diretório do projeto.

Compile o código-fonte:
```bash
javac EnvelopeDigital.java
```
**Execute a aplicação:**
```bash
java EnvelopeDigital
```
## java EnvelopeDigital
A execução da aplicação demonstrará o estado da mensagem original, a codificação em Base64 dos artefatos trafegados (simulando a interceptação na rede) e o resultado final processado pelo destinatário.
```plaitext
Mensagem Original: Dados confidenciais do sistema: migracao autorizada.

--- Dados Trafegados na Rede ---
Mensagem Cifrada (AES)   : rVIXvaPLps946ZQx4rpNOnKEgkr4mnXZxmSp0I293sDkFN1jJVKROC+KsmQodX8Pxq2I2iQDOKVQKl2HRqO8sqzzKzk=
Vetor de Inicialização   : ligHPKJux2Br2YWr
Chave AES Trancada (RSA) : P4op7c9VJKbDHZ/buy04GgOrE+gF4FaQvDb6NrVJR3f9OWZ3O/o2vKT/rjq4Gs2yP9S9b4YttyseH4u/bYnq7ihHY2xBCxuJ7DLlZCvofItUKegz5zuaxCcrUP3IHh1NG4xp8CCgvHct6KpRkNDKys+ns14Gsx+2McJDoM9k5AyOcIOsFnqGYs3kI8182n/Jy21c6nVlkMnnZy+lridCHfBwPpZ0nanlokG0EHFVoIdfJIev59LQv83O7rMfihum9JasJOXZiShM1qq+iGblR0FmnzHsTzFV694F2P7lTDytIfmBFxnG1aKQGCgIbMcU5yIXGbag058tz43uFI/AQg==

--- Resultado no Destinatário ---
Mensagem Lida: Dados confidenciais do sistema: migracao autorizada.
```

## Contexto Acadêmico
Código desenvolvido como parte dos estudos práticos da disciplina de Segurança da Informação. O escopo foca na compreensão matemática e programática da distribuição segura de chaves.