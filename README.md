# 🌦️ WeatherViewer App
  
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![API](https://img.shields.io/badge/API-REST-blue?style=for-the-badge)
  
  **Aplicativo Android de Previsão do Tempo**
  
  *Consumo de Web Service REST com AsyncTask e JSON*

---
## 👨‍🎓 Informações Acadêmicas

| Campo | Informação |
|-------|------------|
| **Aluna** | Leticia Gomes dos Santos |
| **RA** | 241210041 |
| **Curso** | Sistemas de Informação |
| **Disciplina** | Programação III - 2025/02 |
| **Instituição** | UEMG - Unidade Passos |
| **Professor** | Eduardo Henrique Marques Ferreira |

---

## 📱 Sobre o Aplicativo

O **WeatherViewer** é uma aplicação Android desenvolvida como trabalho prático da disciplina de Programação III, baseada no **Capítulo 7** do livro "*Android: How to Program*" (Deitel & Deitel).

A aplicação consome um **Web Service REST** de previsão do tempo, realizando requisições HTTP em uma thread separada (AsyncTask), processando dados em formato **JSON** e exibindo as informações em uma lista personalizada.

### 🎯 Funcionalidades

- ✅ Busca de previsão do tempo por cidade
- ✅ Exibição de 7 dias de previsão
- ✅ Temperaturas mínimas e máximas
- ✅ Percentual de umidade
- ✅ Descrição das condições climáticas
- ✅ Interface Material Design com FloatingActionButton
- ✅ Tratamento de erros de conexão

### 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java
- **IDE:** Android Studio
- **API Level:** Mínimo 23 (Android 6.0 Marshmallow)
- **Bibliotecas:**
  - `AsyncTask` para requisições assíncronas
  - `org.json` para parsing de JSON
  - `HttpURLConnection` para comunicação HTTP
  - Material Design Components (FloatingActionButton, Snackbar)

---

## 🌐 API Utilizada

### Endpoint Base
```
http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/api/weather
```

### Documentação Swagger
```
http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/swagger-ui/index.html
```

### Parâmetros da Requisição

| Parâmetro | Tipo | Obrigatório | Descrição | Exemplo |
|-----------|------|-------------|-----------|---------|
| `city` | String | ✅ Sim | Nome da cidade no formato "Cidade, Estado, País" | `Passos, MG, BR` |
| `days` | Integer | ✅ Sim | Número de dias de previsão (1-16) | `7` |
| `APPID` | String | ✅ Sim | Chave de autenticação da API | `AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6` |

### 📝 Exemplo de URL Completa

```
http://agent-weathermap-env-env.eba-6pzgqekp.us-east-2.elasticbeanstalk.com/api/weather?city=Passos%2C%20MG%2C%20BR&days=7&APPID=AgentWeather2024_a8f3b9c1d7e2f5g6h4i9j0k1l2m3n4o5p6
```

### 📦 Exemplo de Resposta JSON

```json
{
  "city": "Passos, MG, Brasil",
  "days": [
    {
      "date": "2025-12-04",
      "minTempC": 20.5,
      "maxTempC": 28.9,
      "description": "Céu parcialmente nublado",
      "humidity": 0.75,
      "icon": "⛅"
    },
    {
      "date": "2025-12-05",
      "minTempC": 19.2,
      "maxTempC": 31.5,
      "description": "Sol com algumas nuvens",
      "humidity": 0.68,
      "icon": "🌤️"
    }
  ]
}
```

---

## 🚀 Instruções para Execução

### Pré-requisitos

- ✅ **Android Studio** (versão Arctic Fox ou superior)
- ✅ **JDK 11** ou superior
- ✅ **Dispositivo Android** (físico ou emulador) com Android 6.0+ (API 23)
- ✅ **Conexão com a internet**

### Passo a Passo

#### 1️⃣ Clone o Repositório

```bash
git clone https://github.com/leticiags/weatherviewer-app.git
cd weatherviewer-app
```

#### 2️⃣ Abra o Projeto no Android Studio

- Abra o Android Studio
- Clique em `File > Open`
- Selecione a pasta do projeto
- Aguarde o Gradle sincronizar as dependências

#### 3️⃣ Configure o Emulador ou Dispositivo

**Opção A - Emulador:**
- `Tools > Device Manager`
- Crie um AVD (Android Virtual Device) com API 23+

**Opção B - Dispositivo Físico:**
- Ative o **Modo Desenvolvedor** no Android
- Ative a **Depuração USB**
- Conecte o dispositivo via USB

#### 4️⃣ Execute o Aplicativo

- Clique no botão ▶️ **Run** (ou pressione `Shift + F10`)
- Selecione o dispositivo/emulador
- Aguarde a instalação

#### 5️⃣ Teste o Aplicativo

1. Digite uma cidade no formato: `Cidade, Estado, País`
   - Exemplos: 
     - `Passos, MG, BR`
     - `Sao Paulo, SP, BR`
     - `Cordeiropolis, SP, BR`
2. Clique no botão flutuante (✓)
3. Visualize a previsão de 7 dias

---

## 📂 Estrutura do Projeto

```
WeatherViewer/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/deitel/weatherviewer/
│   │   │   │   ├── MainActivity.java          # Activity principal
│   │   │   │   ├── Weather.java               # Modelo de dados
│   │   │   │   └── WeatherArrayAdapter.java   # Adapter customizado
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml      # Layout principal
│   │   │   │   │   ├── content_main.xml       # Layout do conteúdo
│   │   │   │   │   └── list_item.xml          # Layout do item da lista
│   │   │   │   ├── values/
│   │   │   │   │   ├── strings.xml            # Strings do app
│   │   │   │   │   └── dimens.xml             # Dimensões
│   │   │   │   └── drawable/                  # Ícones e imagens
│   │   │   └── AndroidManifest.xml            # Configurações do app
│   └── build.gradle                            # Dependências
├── gradle/
└── README.md                                   # Este arquivo
```

---

## 🔧 Configurações Importantes

### AndroidManifest.xml

O app requer as seguintes permissões e configurações:

```xml
<!-- Permissão para acessar a Internet -->
<uses-permission android:name="android.permission.INTERNET" />

<application
    ...
    android:usesCleartextTraffic="true">  <!-- Permite HTTP -->
```

### Conversões Realizadas

A API retorna dados que são adaptados para o formato brasileiro:

| Dado Original | Adaptação Brasileira |
|---------------|----------------------|
| Temperatura em Celsius | ✅ **MANTIDA EM CELSIUS** (não converte para Fahrenheit afim de manter uma experiência melhor para o usuário) |
| Dia da semana | ✅ **Exibido em PORTUGUÊS** (Segunda-feira, Terça-feira, etc.) |
| Umidade decimal (0.0-1.0) | Convertida para percentual (0%-100%) |
| String date → timestamp | Parsing com `SimpleDateFormat` e Locale pt_BR |

---

## 🎨 Screenshot

![Screenshot 1](docs/printTelaFuncionando.png)

---

## 📚 Referências

- **Livro Base:** *Android: How to Program* (3rd Edition) - Paul Deitel, Harvey Deitel, Abbey Deitel
- **Capítulo:** 7 - WeatherViewer App
- **Documentação Android:** [developer.android.com](https://developer.android.com)
- **Material Design:** [material.io](https://material.io)

---

## 🇧🇷 Adaptações Brasileiras

Este projeto mantém a estrutura original do Capítulo 7 do livro, com **pequenas adaptações** para o contexto brasileiro:

### 🌡️ **Temperaturas em Celsius**

**Mudança no `Weather.java`:**
```java
// ANTES (livro original):
this.minTemp = numberFormat.format(minTemp) + "\u00B0F";
this.maxTemp = numberFormat.format(maxTemp) + "\u00B0F";

// AGORA (adaptação brasileira):
this.minTemp = numberFormat.format(minTemp) + "°C";
this.maxTemp = numberFormat.format(maxTemp) + "°C";
```

**Mudança no `MainActivity.java`:**
```java
// NÃO converte Celsius para Fahrenheit
// Apenas mantém os valores como vieram da API
double minTempC_final = minTempC;  // mantém em Celsius
double maxTempC_final = maxTempC;  // mantém em Celsius
```

---

### 📅 **Dias da Semana em Português**

**Mudança no `Weather.java`:**
```java
// ANTES (livro original):
SimpleDateFormat dateFormatter = new SimpleDateFormat("EEEE");

// AGORA (adaptação brasileira):
SimpleDateFormat dateFormatter = new SimpleDateFormat("EEEE", 
    new Locale("pt", "BR"));
```

**Resultado:** Segunda-feira, Terça-feira, Quarta-feira...

---

### 💬 **Textos em Português**

**Mudança no `strings.xml`:**
```xml
<!-- ANTES (livro original): -->
<string name="high_temp">High: %s</string>
<string name="low_temp">Low: %s</string>

<!-- AGORA (adaptação brasileira): -->
<string name="high_temp">Máxima: %s</string>
<string name="low_temp">Mínima: %s</string>
```

**Resultado na tela:**
```
☀️ Quinta-feira: Sol com algumas nuvens
    Mínima: 20°C    Máxima: 30°C    Umidade: 66%
```

---

## 📝 Adaptações Realizadas

Este projeto foi adaptado do Capítulo 7 do livro para consumir a **API Agent Weather** fornecida pelo professor, mantendo a estrutura original mas com as seguintes modificações:

### Diferenças da API Original (OpenWeatherMap) vs API Agent Weather

| Aspecto | OpenWeatherMap | API Agent Weather |
|---------|----------------|-------------------|
| **Endpoint** | `/forecast/daily` | `/api/weather` |
| **Parâmetro cidade** | `q=` | `city=` |
| **Parâmetro dias** | `cnt=` | `days=` |
| **Unidades** | `units=metric` | ❌ Não existe (sempre Celsius) |
| **Unidade de temperatura** | Fahrenheit | **Celsius** ✅ |
| **Idioma dos dias** | Inglês | **Português** ✅ |
| **Campo data** | `dt` (timestamp) | `date` (String "yyyy-MM-dd") |
| **Temperatura** | `temp.min` / `temp.max` | `minTempC` / `maxTempC` |
| **Umidade** | Percentual (0-100) | Decimal (0.0-1.0) |
| **Ícone** | Código para URL | Emoji Unicode |

---

## ⚙️ Troubleshooting

### Erro: "Unable to connect"
- ✅ Verifique a conexão com a internet
- ✅ Confirme que `android:usesCleartextTraffic="true"` está no Manifest
- ✅ Teste a URL no navegador ou Postman

### Erro: "Invalid city"
- ✅ Use o formato correto: `Cidade, Estado, País`
- ✅ Verifique se a cidade existe na API

### App não compila
- ✅ `Build > Clean Project`
- ✅ `Build > Rebuild Project`
- ✅ Sincronize o Gradle

---

## 📄 Licença

Este projeto foi desenvolvido para fins **educacionais** como parte da disciplina de Programação III da UEMG - Unidade Passos.

---

## 👤 Autora

**Leticia Gomes dos Santos**

- 📚 **RA:** 241210041
- 🎓 **Curso:** Sistemas de Informação - UEMG Passos
- 💼 **GitHub:** [@LeticiaGS](https://github.com/leticiaGS)
- 💼 **LinkedIn:** [Leticia Gomes dos Santos](https://www.linkedin.com/in/let%C3%ADcia-gomes002/)

