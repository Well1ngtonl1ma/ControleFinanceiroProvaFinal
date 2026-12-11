# Controle Financeiro

Aplicativo Android para controle de despesas pessoais, desenvolvido para a avaliação final da disciplina de Programação Mobile. Na primeira etapa o app foi feito com Views/XML. Nesta etapa toda a interface foi refeita em Jetpack Compose.

## Funcionalidades

- Lista de despesas com o total gasto e o valor que ainda falta pagar.
- Tela de detalhes da despesa, onde é possível marcar como paga, editar ou excluir.
- Formulário para cadastrar ou editar uma despesa, com validação dos campos obrigatórios (título, valor maior que zero e data).
- Os dados ficam salvos em um arquivo JSON no armazenamento interno do app, então continuam lá depois de fechar e abrir de novo.
- Na primeira execução o app já vem com 5 despesas de exemplo.

## Telas e navegação

O app tem uma única Activity (`MainActivity`) e a navegação é feita com Navigation 3 (`NavDisplay` + back stack).

| Rota | Tela | Argumento |
|------|------|-----------|
| `ListRoute` | Lista de despesas | nenhum |
| `DetailRoute` | Detalhes da despesa | `id: Long` |
| `FormRoute` | Cadastro / edição | `id: Long?` (`null` = nova despesa) |

Fluxo: Lista → Detalhes → Editar (Formulário). O botão **+** da lista abre o formulário vazio para cadastrar uma nova despesa.

## Estrutura do projeto

```
app/src/main/java/com/example/controlefinanceiro/
├── MainActivity.kt          Activity única, NavDisplay e back stack
├── Routes.kt                Rotas tipadas (@Serializable + NavKey)
├── data/
│   ├── Expense.kt           Modelo de dados (@Serializable)
│   ├── MockData.kt          Despesas de exemplo
│   └── ExpenseRepository.kt Leitura e gravação do arquivo JSON
└── ui/
    ├── ExpenseUiState.kt    Estados: Loading, Success, Empty, Error
    ├── ExpenseViewModel.kt  StateFlow com o estado da tela e as ações do usuário
    ├── ExpenseListScreen.kt
    ├── ExpenseDetailScreen.kt
    ├── ExpenseFormScreen.kt
    ├── Format.kt            Formatação de valores em R$
    └── theme/               Cores e tema do app
```

## Como os requisitos foram atendidos

| Requisito | Onde está |
|-----------|-----------|
| 3 telas em Compose, sem layouts XML | `ExpenseListScreen`, `ExpenseDetailScreen`, `ExpenseFormScreen` |
| `LazyColumn` | Lista de despesas em `ExpenseListScreen` |
| `ViewModel` | `ExpenseViewModel`, com `StateFlow` lido pela UI com `collectAsStateWithLifecycle` |
| Coroutines | `ExpenseRepository` lê e grava o arquivo com `withContext(Dispatchers.IO)`, chamado pelo `viewModelScope.launch` |
| Estados da operação | `ExpenseUiState`: indicador de carregamento, lista, mensagem de lista vazia e mensagem de erro com botão "Tentar novamente" |
| Navigation 3 em uma Activity | `MainActivity` com `NavDisplay`, `rememberNavBackStack` e rotas com argumentos |
| Valores opcionais | `description: String?`, `FormRoute(id: Long?)`, valor convertido com `toDoubleOrNull()` (`Double?`) e uso de `?:` e `?.` |
| `kotlinx.serialization` | Rotas da navegação e lista de despesas salva/lida em JSON (`despesas.json`) |
| Dados sensíveis | O projeto não usa API, chave ou senha, e não escreve nada no Logcat |

O estado é mantido ao girar a tela porque fica no `ViewModel`, e os campos do formulário usam `rememberSaveable`.

## Ferramentas e versões

| Ferramenta | Versão |
|------------|--------|
| Android Studio | Rabbit 1 \| 2026.2.1 (Build #AI-262.9437.185.2621.16467767) |
| Gradle JDK | jbr-21 (JetBrains Runtime 21.0.11) |
| Gradle | 9.5.0 (via Gradle Wrapper, já incluído no projeto) |
| Android Gradle Plugin (AGP) | 9.3.1 |
| Kotlin | 2.2.10 |
| compileSdk | 37 |
| targetSdk | 37 |
| minSdk | 33 (Android 13) |
| Java (source/target) | 11 |

Testado em Windows.

## Bibliotecas utilizadas

As versões ficam centralizadas em `gradle/libs.versions.toml`.

| Biblioteca | Versão | Para que é usada |
|------------|--------|------------------|
| `androidx.compose:compose-bom` | 2026.02.01 | Define as versões compatíveis de todas as bibliotecas do Compose |
| `androidx.compose.ui:ui`, `ui-graphics` | (BOM) | Base do Jetpack Compose para montar a interface |
| `androidx.compose.material3:material3` | (BOM) | Componentes visuais (Scaffold, Card, Button, TextField etc.) |
| `androidx.compose.ui:ui-tooling-preview` / `ui-tooling` | (BOM) | Visualizar as telas com `@Preview` no Android Studio |
| `androidx.activity:activity-compose` | 1.13.0 | Permite usar `setContent` com Compose na Activity |
| `androidx.core:core-ktx` | 1.19.0 | Extensões Kotlin básicas do Android |
| `androidx.lifecycle:lifecycle-runtime-ktx` | 2.11.0 | Suporte a ciclo de vida e coroutines |
| `androidx.lifecycle:lifecycle-viewmodel-compose` | 2.11.0 | Função `viewModel()` para obter o ViewModel dentro do Compose |
| `androidx.lifecycle:lifecycle-runtime-compose` | 2.11.0 | Função `collectAsStateWithLifecycle()` para ler o `StateFlow` na tela |
| `androidx.navigation3:navigation3-runtime` | 1.0.0 | Back stack e rotas (`NavKey`, `rememberNavBackStack`, `entryProvider`) |
| `androidx.navigation3:navigation3-ui` | 1.0.0 | Componente `NavDisplay`, que mostra a tela do topo da pilha |
| `org.jetbrains.kotlinx:kotlinx-serialization-json` | 1.9.0 | Converter a lista de despesas para JSON e de volta, e salvar as rotas da navegação |

Plugins do Gradle:

| Plugin | Versão | Para que é usado |
|--------|--------|------------------|
| `com.android.application` | 9.3.1 | Compilar o app Android |
| `org.jetbrains.kotlin.plugin.compose` | 2.2.10 | Compilador do Jetpack Compose |
| `org.jetbrains.kotlin.plugin.serialization` | 2.2.10 | Gera o código do `@Serializable` |
| `org.gradle.toolchains.foojay-resolver-convention` | 1.0.0 | Resolução de toolchains Java (mesma configuração do projeto da disciplina) |

## Como rodar o projeto

### Pré-requisitos

- Android Studio Rabbit 1 | 2026.2.1 (ou mais recente).
- Conexão com a internet na primeira vez (para o Gradle baixar as dependências).
- Um emulador ou celular com Android 13 (API 33) ou superior.

### 1. Clonar o repositório

```bash
git clone https://github.com/Well1ngtonl1ma/ControleFinanceiroProvaFinal.git
```

Também dá para baixar pelo GitHub em **Code > Download ZIP** e descompactar.

### 2. Abrir no Android Studio

1. Abra o Android Studio.
2. Clique em **File > Open** (ou **Open** na tela inicial).
3. Selecione a pasta `ControleFinanceiroProvaFinal` (a pasta que contém o arquivo `settings.gradle.kts`) e clique em **OK**.
4. Se aparecer a pergunta "Trust Gradle Project?", clique em **Trust Project**.

### 3. Conferir o Gradle JDK

O projeto foi feito usando o JDK 21 que vem com o Android Studio.

1. Abra **File > Settings** (no macOS: **Android Studio > Settings**).
2. Vá em **Build, Execution, Deployment > Build Tools > Gradle**.
3. Em **Gradle JDK**, selecione **jbr-21** (JetBrains Runtime 21.0.11). Normalmente aparece como `jbr-21 JetBrains Runtime version 21.0.11`.
4. Confira se em **Distribution** está marcado **Wrapper**.
5. Clique em **Apply** e depois em **OK**.

Se a opção jbr-21 não aparecer, escolha **Download JDK...** e baixe a versão 21 (JetBrains Runtime), ou selecione qualquer outro JDK 21 instalado.

### 4. Gradle Sync

1. Clique em **File > Sync Project with Gradle Files** (ou no ícone do elefante no canto superior direito).
2. Aguarde o fim do Sync na barra inferior. Na primeira vez pode demorar alguns minutos, porque o Gradle 9.5.0 e as bibliotecas são baixados.
3. Se o Android Studio avisar que falta o **Android SDK Platform 37**, clique no link de instalação que aparece na mensagem de erro, ou instale por **Tools > SDK Manager > SDK Platforms** marcando **Android 37** e clicando em **Apply**. Depois rode o Sync de novo.

Se aparecer o erro **"SDK location not found"**, o Android Studio não encontrou o Android SDK. Para resolver:

1. Abra **File > Project Structure > SDK Location**.
2. Em **Android SDK location**, informe a pasta do SDK (no Windows normalmente é `C:\Users\<seu usuário>\AppData\Local\Android\Sdk`; o caminho certo aparece em **Tools > SDK Manager**).
3. Clique em **Apply > OK** e faça o Sync de novo.

O arquivo `local.properties`, onde esse caminho fica salvo, não vai para o repositório porque muda de um computador para outro.

### 5. Criar um emulador (se ainda não tiver)

1. Abra **Tools > Device Manager**.
2. Clique em **+ > Create Virtual Device**.
3. Escolha um aparelho (por exemplo, Pixel 8) e clique em **Next**.
4. Escolha uma imagem de sistema com API 33 ou superior, baixe se necessário e clique em **Next > Finish**.

Para usar um celular físico, ative as **Opções do desenvolvedor** e a **Depuração USB** e conecte o aparelho por cabo.

### 6. Executar

1. Na barra superior, confira se a configuração selecionada é **app** e escolha o emulador ou celular.
2. Clique em **Run** (botão ▶) ou use **Shift + F10**.
3. O app abre na lista de despesas. Na primeira vez aparece o indicador de carregamento por cerca de 1 segundo.

### Pela linha de comando (opcional)

Na pasta do projeto:

```bash
gradlew.bat assembleDebug      # Windows
./gradlew assembleDebug        # Linux / macOS
```

O APK é gerado em `app/build/outputs/apk/debug/`.

## Como testar os estados da tela

- **Carregamento:** aparece toda vez que o app abre.
- **Conteúdo:** lista com as despesas salvas.
- **Lista vazia:** exclua todas as despesas pela tela de detalhes.
- **Erro:** aparece se o arquivo `despesas.json` não puder ser lido. Na tela de erro, o botão "Tentar novamente" carrega os dados de novo.

Para voltar às despesas de exemplo, desinstale o app ou limpe os dados em **Configurações > Apps > Controle Financeiro > Armazenamento > Limpar dados**.

## Segurança

O app não usa nenhuma API externa, chave ou senha, então não existe arquivo de credenciais. O `.gitignore` já ignora `local.properties` e `secrets.properties`. O código não escreve nenhuma informação no Logcat.
