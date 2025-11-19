package com.example.oinetinho.quiz

object DataProvider {

    fun easyQuestions(): List<Question> {
        return listOf(
            Question(1, "Para que serve o botão de Ligar/Desligar do celular?", listOf(
                Option(1,"Tirar fotos", false),
                Option(2,"Aumentar o volume", false),
                Option(3,"Ligar ou apagar a tela", true)
            )),
            Question(2, "O que significa o ícone de cadeado no navegador?", listOf(
                Option(1,"Vídeo carregando", false),
                Option(2,"Site mais seguro", true),
                Option(3,"Site fora do ar", false)
            )),
            Question(3, "Qual aplicativo usamos para enviar mensagens para amigos e família?", listOf(
                Option(1,"Calculadora", false),
                Option(2,"WhatsApp", true),
                Option(3,"Relógio", false)
            )),
            Question(4, "O que você deve fazer antes de aceitar uma conexão Wi-Fi pública?", listOf(
                Option(1,"Usar para acessar banco", false),
                Option(2,"Usar para compras online", false),
                Option(3,"Evitar digitar senhas importantes", true)
            )),
            Question(5, "Qual ação é considerada perigosa?", listOf(
                Option(1,"Abrir fotos da família", false),
                Option(2,"Clicar em links de desconhecidos", true),
                Option(3,"Aumentar o brilho da tela", false)
            )),
            Question(6, "O que é um “print”?", listOf(
                Option(1,"Uma ligação de vídeo", false),
                Option(2,"Uma foto da tela do celular", true),
                Option(3,"Uma mensagem de texto", false)
            )),
            Question(7, "O que você deve fazer se receber um código por SMS que não pediu?", listOf(
                Option(1,"Passar o código para quem pedir", false),
                Option(2,"Ignorar o código", true),
                Option(3,"Desligar o celular para sempre", false)
            )),
            Question(8, "Uma oferta “boa demais para ser verdade” geralmente é…", listOf(
                Option(1,"Muito confiável", false),
                Option(2,"Um grande desconto normal", false),
                Option(3,"Suspeita", true)
            )),
            Question(9, "Para fazer uma videochamada, você deve tocar no ícone de:", listOf(
                Option(1,"Lixeira", false),
                Option(2,"Câmera", true),
                Option(3,"Relógio", false)
            )),
            Question(10, "Se uma mensagem pede pressa e causa medo, é sinal de:", listOf(
                Option(1,"Atualização nova", false),
                Option(2,"Golpe", true),
                Option(3,"Recado da operadora", false)
            ))
        )
    }

    fun mediumQuestions(): List<Question> {
        return listOf(
            Question(11, "Qual a maneira correta de recuperar uma senha esquecida?", listOf(
                Option(1,"Pedir para um desconhecido", false),
                Option(2,"Tocar em “Esqueci minha senha”", true),
                Option(3,"Criar uma conta nova sempre", false)
            )),
            Question(12, "O que NÃO deve ser compartilhado com ninguém?", listOf(
                Option(1,"Foto da família", false),
                Option(2,"Código de verificação", true),
                Option(3,"Nome completo", false)
            )),
            Question(13, "Qual é um sinal comum de FAKE NEWS?", listOf(
                Option(1,"Texto calmo e informativo", false),
                Option(2,"Fonte confiável (jornal)", false),
                Option(3,"Tom alarmista e pedido para “compartilhar agora”", true)
            )),
            Question(14, "Antes de pagar uma compra online, você deve:", listOf(
                Option(1,"Conferir o valor e o frete", true),
                Option(2,"Clicar rápido", false),
                Option(3,"Ignorar o nome da loja", false)
            )),
            Question(15, "Como agir ao receber uma mensagem de “familiar” pedindo dinheiro?", listOf(
                Option(1,"Enviar o valor imediatamente", false),
                Option(2,"Confirmar por ligação ou vídeo", true),
                Option(3,"Ignorar e bloquear sempre", false)
            )),
            Question(16, "O que significa ativar “verificação em duas etapas”?", listOf(
                Option(1,"O celular trava", false),
                Option(2,"É necessário um código extra para acessar a conta", true),
                Option(3,"O celular não precisa mais de senha", false)
            )),
            Question(17, "Ao criar uma senha segura, qual é a melhor opção?", listOf(
                Option(1,"123456", false),
                Option(2,"Seu nome", false),
                Option(3,"Mistura de letras e números", true)
            )),
            Question(18, "O que pode indicar que um site é falso?", listOf(
                Option(1,"Vários erros de escrita", true),
                Option(2,"Cadeado na barra de endereço", false),
                Option(3,"Nome da loja conhecido", false)
            )),
            Question(19, "Qual é a principal função de um gerenciador de senhas?", listOf(
                Option(1,"Apagar contatos", false),
                Option(2,"Guardar senhas com segurança", true),
                Option(3,"Bloquear chamadas", false)
            )),
            Question(20, "O que você deve fazer ao ver um pop-up oferecendo “prêmio imediato”?", listOf(
                Option(1,"Clicar", false),
                Option(2,"Tirar print", false),
                Option(3,"Fechar imediatamente", true)
            ))
        )
    }

    fun hardQuestions(): List<Question> {
        return listOf(
            Question(21, "Qual destes é um sinal de vídeo falso gerado por IA?", listOf(
                Option(1,"Som claro e nítido", false),
                Option(2,"Boca fora de sincronia", true),
                Option(3,"Imagem bem iluminada", false)
            )),
            Question(22, "Quando alguém diz ser suporte técnico e pede acesso remoto ao seu celular, você deve:", listOf(
                Option(1,"Permitir para “verificar vírus”", false),
                Option(2,"Desligar e recusar", true),
                Option(3,"Informar sua senha para agilizar", false)
            )),
            Question(23, "Qual é a forma mais segura de acessar sua conta bancária?", listOf(
                Option(1,"Por link enviado no WhatsApp", false),
                Option(2,"Pelo aplicativo oficial do banco", true),
                Option(3,"Diretamente por Wi-Fi público", false)
            )),
            Question(24, "Se você cair em um golpe, o primeiro passo é:", listOf(
                Option(1,"Ficar em silêncio", false),
                Option(2,"Trocar suas senhas imediatamente", true),
                Option(3,"Desinstalar o WhatsApp", false)
            )),
            Question(25, "O que significa uma mensagem com erros de português, tom agressivo e sem fonte?", listOf(
                Option(1,"Informação confiável", false),
                Option(2,"Propaganda", false),
                Option(3,"Alta chance de fake News", true)
            )),
            Question(26, "Quando uma loja online é suspeita?", listOf(
                Option(1,"Tem avaliações e contatos", false),
                Option(2,"Preços muito abaixo do normal", true),
                Option(3,"Informações claras sobre devolução", false)
            )),
            Question(27, "Por que não se deve usar a mesma senha em tudo?", listOf(
                Option(1,"Para dar mais trabalho", false),
                Option(2,"Porque, se uma for descoberta, todas as contas ficam em risco", true),
                Option(3,"Porque o celular não aceita", false)
            )),
            Question(28, "Ao receber um QR Code desconhecido, o que fazer?", listOf(
                Option(1,"Escanear para descobrir", false),
                Option(2,"Compartilhar com amigos", false),
                Option(3,"Não escanear e ignorar", true)
            )),
            Question(29, "Qual é o principal objetivo do golpista no golpe do WhatsApp?", listOf(
                Option(1,"Enviar vídeos", false),
                Option(2,"Conversar com você", false),
                Option(3,"Pedir dinheiro fingindo ser um conhecido", true)
            )),
            Question(30, "Como confirmar se uma notícia é verdadeira?", listOf(
                Option(1,"Checar se também aparece em veículos confiáveis (G1, UOL, jornais, TV)", true),
                Option(2,"Ver se muitos amigos compartilharam", false),
                Option(3,"Acreditar se o texto tiver muitas letras maiúsculas", false)
            ))
        )
    }
}
