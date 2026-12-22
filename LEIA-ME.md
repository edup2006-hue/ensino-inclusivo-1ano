# Ensino Inclusivo 1º Ano — app Android (offline)

App educativo do 1º ano para criança autista não verbal. Tudo fica dentro do APK: funciona **sem internet**.

## Gerar o APK — Android Studio (recomendado)
1. Instale o Android Studio.
2. Descompacte este zip e, no Android Studio: **File → Open** → escolha a pasta **`android`**.
3. Espere o Gradle sincronizar (precisa de internet só nessa primeira vez).
4. Menu **Build → Build Bundle(s) / APK(s) → Build APK(s)** → clique em "locate": o arquivo é o `app-debug.apk`.

## Gerar o APK — GitHub Actions (sem instalar nada)
1. Crie um repositório **privado** no GitHub e envie o conteúdo desta pasta.
   (Privado porque alguns sons — Mixkit — não podem ficar soltos num repositório público.)
2. Aba **Actions → Gerar APK → Run workflow**. No fim, baixe o artefato `ensino-inclusivo-apk`.

## Primeiro uso no tablet
1. Instale o `app-debug.apk` (permita "instalar apps desconhecidos" se o Android pedir).
2. Ao abrir pela primeira vez aparece a **Configuração inicial**: crie o **PIN do adulto** (4 a 6 números) e,
   se quiser, digite o nome da criança (para a atividade "Meu nome"). O nome fica só no aparelho.
3. O app **se fixa na tela sozinho** ao abrir e sempre que volta depois de minimizado.

## Fixar e desafixar a tela
- **Desafixar:** segure o botão **"adulto"** (canto superior direito) por 2 segundos → digite o PIN →
  **Desafixar tela**. Para fixar de novo: **📌 Fixar tela** (ou só minimize e volte ao app).
- **Trocar o PIN:** área do adulto → **Trocar PIN**.
- No Xiaomi/Poco: ative em Configurações → Segurança/Senhas → **Fixar app** (ou "Fixação de tela").
  Ative também **"Pedir senha/padrão antes de liberar"**, assim a criança não consegue sair pelos botões do sistema.
- Algumas versões do Android mostram uma confirmação ("Fixar app?") na primeira vez; é só tocar em OK.

## Fixação total (opcional)
Existe também o modo quiosque completo (sem nenhuma confirmação do Android e saída só com o PIN do app).
Ele exige configurar o tablet pelo computador (ADB) e um tablet sem contas Google; peça se quiser esse modo.

## Voz e sons
- A voz é a do próprio Android (mesma do app de Comunicação Alternativa). Para funcionar sem internet, instale a voz
  em português nas configurações de Texto para fala do Android.
- Sons: BigSoundBank/Kenney (CC0), Mixkit, DailySounds, GCompris (GPL). Figuras: Noto Animated Emoji (CC BY 4.0),
  Noto Emoji (Apache 2.0), Animated Fluent Emojis (MIT).

## Atualizar o conteúdo
Os arquivos do app ficam em `android/app/src/main/assets/public/` (index.html, img, som, k.json).
