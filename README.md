# MiniAplicativosAndroid

Projeto Android (Jetpack Compose) **HubAppsCompose**, desenvolvido a partir do roteiro **"Hub de
Miniaplicativos"**, consolidando navegação reativa baseada em estado (`enum class Tela` + `when`),
sem uso de XML ou bibliotecas de navegação.

## Telas

- **TelaMenu**: menu principal com botões de acesso aos 3 miniaplicativos.
- **TelaContador**: contador de cliques com estado (`remember { mutableStateOf(0) }`).
- **TelaConversor** *(Desafio 1)*: converte Celsius para Fahrenheit.
- **TelaDado** *(Desafio 2)*: simula a rolagem de um dado virtual de 1 a 6.

## Navegação por estado

Uma variável `telaAtual` (do tipo `Tela`) é controlada na `MainActivity` com `remember { mutableStateOf(Tela.MENU) }`.
Um bloco `when` decide qual composable desenhar, e cada tela secundária recebe um `onVoltar` que
retorna o estado para `Tela.MENU`.

## Desafios resolvidos

### Desafio 1 — TelaConversor
- `OutlinedTextField` para captura da temperatura em Celsius (`textoCelsius`).
- Conversão segura com `.toDoubleOrNull()`, evitando crash em campo vazio ou inválido.
- Fórmula aplicada: `F = (C * 1.8) + 32`.
- Resultado exibido em `Text`, com mensagem de erro amigável caso a entrada seja inválida.
- Botão "Voltar ao Menu" chamando `onVoltar()`.

### Desafio 2 — TelaDado
- Estado inteiro `valorSorteado` (inicia em 1) e um booleano `jaJogou` para controlar a exibição inicial ("🎲").
- Sorteio aleatório com `(1..6).random()` ao clicar em "Rolar Dado".
- Número exibido em destaque (`fontSize = 72.sp`).
- **Desafio Extra**: se o valor sorteado for `6`, um texto comemorativo extra é exibido condicionalmente com `if`.
- Botão "Voltar ao Menu" chamando `onVoltar()`.

## Estrutura do projeto

```
MiniAplicativosAndroid/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/exemplo/hubappscompose/
│       │   └── MainActivity.kt
│       └── res/values/ (strings.xml, themes.xml)
├── build.gradle.kts
├── settings.gradle.kts
└── .gitignore
```

## Como rodar

1. Abra o projeto no Android Studio e aguarde a sincronização do Gradle.
2. Conecte um dispositivo físico (Depuração USB) ou inicie um emulador (AVD).
3. Clique em **Run 'app'**.

## Como subir para o GitHub (repositório público)

```bash
cd MiniAplicativosAndroid
git init
git add .
git commit -m "Hub de Apps: navegação por estado + contador, conversor e dado virtual"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/MiniAplicativosAndroid.git
git push -u origin main
```

⚠️ Lembre-se de marcar o repositório como **Público** antes de enviar o link.
