# MESACERTA - App de Reserva de Restaurantes

Aplicativo Android para descoberta e reserva de mesas em restaurantes, desenvolvido com arquitetura MVVM moderna e padrões atuais do Android.

## 📋 Índice

- [Visão Geral](#visão-geral)
- [Arquitetura](#arquitetura)
- [Tecnologias](#tecnologias)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Fluxos Principais](#fluxos-principais)
- [Políticas de Sincronização](#políticas-de-sincronização)
- [Conectividade e Resiliência](#conectividade-e-resiliência)
- [Build e Deploy](#build-e-deploy)
- [Testes](#testes)
- [Métricas e Observabilidade](#métricas-e-observabilidade)

## 🎯 Visão Geral

O MESACERTA é um aplicativo que permite aos usuários:
- Buscar e filtrar restaurantes por tipo de culinária
- Visualizar detalhes de restaurantes
- Criar, editar e cancelar reservas
- Operar em modo offline com sincronização automática

## 🏗️ Arquitetura

O projeto segue a arquitetura **MVVM (Model-View-ViewModel)** com separação clara de responsabilidades:

```
┌─────────────────────────────────────────────────────────┐
│                    Presentation Layer                    │
│  (Activities/Fragments + Jetpack Compose)                │
│  - Observa ViewModels                                    │
│  - Renderiza UI                                           │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                    ViewModel Layer                       │
│  - Gerencia estado da UI                                 │
│  - Validação de dados                                     │
│  - Orquestra chamadas aos Repositories                  │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│              Domain/Repository Layer                      │
│  - Abstrai fontes de dados (Network, Local)             │
│  - Aplica políticas de cache e merge                     │
│  - Regras de negócio                                      │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                    Data Layer                            │
│  ┌──────────────┐          ┌──────────────┐             │
│  │   Network    │          │    Local     │             │
│  │  (Retrofit)  │          │   (Room)     │             │
│  └──────────────┘          └──────────────┘             │
│                                                           │
│  ┌──────────────────────────────────────┐                │
│  │      WorkManager (Background)        │                │
│  └──────────────────────────────────────┘                │
└─────────────────────────────────────────────────────────┘
```

### Camadas Detalhadas

#### 1. Presentation Layer
- **UI**: Jetpack Compose
- **Navegação**: Navigation Compose
- **Estado**: Observa ViewModels via StateFlow/LiveData

#### 2. ViewModel Layer
- **ViewModels**: Gerenciam estado da UI e lógica de apresentação
- **Scopes**: Usam `viewModelScope` para corrotinas
- **Estado**: Expõem `StateFlow` para observação reativa

#### 3. Domain/Repository Layer
- **Repositories**: Abstraem acesso a dados
- **Estratégia**: Cache-first com fallback para network
- **Sincronização**: Gerencia conflitos e merge de dados

#### 4. Data Layer
- **Network**: Retrofit + OkHttp com interceptors
- **Local**: Room Database com DAOs
- **Background**: WorkManager para sincronização

## 🛠️ Tecnologias

### Core
- **Kotlin**: Linguagem principal
- **Jetpack Compose**: UI declarativa
- **Material Design 3**: Design system

### Arquitetura
- **MVVM**: Padrão arquitetural
- **Hilt**: Injeção de dependências
- **Coroutines**: Concorrência assíncrona
- **Flow**: Streams reativos

### Persistência
- **Room**: Banco de dados local
- **DataStore** (futuro): Preferências

### Rede
- **Retrofit**: Cliente HTTP
- **OkHttp**: Interceptors e retry
- **Gson**: Serialização JSON

### Background
- **WorkManager**: Jobs persistentes
- **Hilt Work**: Integração com Hilt

### Testes
- **JUnit**: Testes unitários
- **Mockito**: Mocking
- **Espresso**: Testes de UI (futuro)

### Qualidade
- **LeakCanary**: Detecção de memory leaks

## 📁 Estrutura do Projeto

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/app_n2/
│   │   │   ├── data/
│   │   │   │   ├── local/
│   │   │   │   │   ├── entity/          # Entidades Room
│   │   │   │   │   ├── dao/             # Data Access Objects
│   │   │   │   │   └── MesacertaDatabase.kt
│   │   │   │   ├── remote/
│   │   │   │   │   ├── dto/             # Data Transfer Objects
│   │   │   │   │   ├── MesacertaApiService.kt
│   │   │   │   │   └── RetryInterceptor.kt
│   │   │   │   ├── mapper/             # Mappers (Entity ↔ Domain ↔ DTO)
│   │   │   │   └── repository/          # Repositories
│   │   │   ├── domain/
│   │   │   │   └── model/              # Modelos de domínio
│   │   │   ├── ui/
│   │   │   │   ├── home/               # Tela Home
│   │   │   │   ├── restaurantdetail/    # Detalhes do restaurante
│   │   │   │   ├── reservations/       # Lista de reservas
│   │   │   │   ├── editreservation/    # Editar reserva
│   │   │   │   ├── navigation/         # Navegação
│   │   │   │   └── theme/              # Tema do app
│   │   │   ├── di/                     # Módulos Hilt
│   │   │   ├── worker/                 # WorkManager Workers
│   │   │   ├── util/                   # Utilitários (ConnectivityManager)
│   │   │   ├── MainActivity.kt
│   │   │   └── MesacertaApplication.kt
│   │   └── res/
│   └── test/                          # Testes unitários
└── build.gradle.kts
```

## 🔄 Fluxos Principais

### 1. Buscar Restaurantes

```
User → HomeScreen → HomeViewModel → RestaurantRepository
                                              ↓
                                    ┌─────────┴─────────┐
                                    ↓                   ↓
                              Local (Room)        Network (API)
                                    ↓                   ↓
                              Cache Hit?          Sync & Update
                                    ↓                   ↓
                              └─────────┬─────────┘
                                        ↓
                              Update UI (StateFlow)
```

### 2. Criar Reserva

```
User → RestaurantDetailScreen → RestaurantDetailViewModel
                                        ↓
                              ReservationRepository
                                        ↓
                              ┌─────────┴─────────┐
                              ↓                   ↓
                        Save Local          API (if online)
                        (needsSync=true)         ↓
                                        ┌────────┴────────┐
                                        ↓                 ↓
                                  Success          Queue for Sync
                                        ↓                 ↓
                                  Update Local      WorkManager
                                  (isSynced=true)    Sync Later
```

### 3. Sincronização em Background

```
WorkManager (Periodic: 15min)
        ↓
SyncWorker
        ↓
┌───────┴───────┐
↓               ↓
Sync            Sync
Restaurants    Reservations
        ↓
┌───────┴───────┐
↓               ↓
Update Local    Update Server
(if online)     (pending items)
```

## 🔄 Políticas de Sincronização

### Estratégia de Sincronização

1. **Cache-First**: Sempre busca dados locais primeiro
2. **Background Sync**: WorkManager sincroniza periodicamente (15 min)
3. **Incremental**: Apenas dados alterados são sincronizados
4. **Offline Queue**: Operações offline são enfileiradas e sincronizadas quando online

### Resolução de Conflitos

- **Server Wins**: Por padrão, dados do servidor têm prioridade
- **Client Wins**: Para reservas locais não sincronizadas, cliente tem prioridade
- **Merge Manual**: (Futuro) UI para resolução manual de conflitos

### Rate Limiting e Backoff

- **Retry**: Máximo de 3 tentativas
- **Backoff Exponencial**: 1s, 2s, 4s
- **Timeout**: 30s para conexão, leitura e escrita

## 📡 Conectividade e Resiliência

### Detecção de Rede

- **ConnectivityManager**: Monitora estado da rede
- **NetworkCallback**: Observa mudanças em tempo real
- **Fallback**: Wi-Fi → Móvel → Offline

### Estratégia de Fallback

1. **Wi-Fi**: Preferido para sincronização
2. **Móvel**: Usado se Wi-Fi indisponível
3. **Offline**: Operações locais, sincronização quando online

### Indicadores na UI

- **Status de Conexão**: Exibido na HomeScreen
- **Última Sincronização**: (Futuro) Timestamp da última sync
- **Fila Pendente**: (Futuro) Número de itens aguardando sync

## 🚀 Build e Deploy

### Pré-requisitos

- Android Studio Hedgehog ou superior
- JDK 11 ou superior
- Android SDK 24+ (minSdk: 24, targetSdk: 36)

### Configuração

1. **Clone o repositório**
   ```bash
   git clone <repository-url>
   cd app_n2
   ```

2. **Configure a URL da API**
   
   Edite `app/src/main/java/com/example/app_n2/di/AppModule.kt`:
   ```kotlin
   val baseUrl = "https://api.mesacerta.com/api/" // Substitua pela URL real
   ```

3. **Build do projeto**
   ```bash
   ./gradlew build
   ```

4. **Instalar no dispositivo**
   ```bash
   ./gradlew installDebug
   ```

### Variantes de Build

- **Debug**: Com logging e LeakCanary
- **Release**: Otimizado, sem logging

### ProGuard/R8

Regras de ofuscação estão em `app/proguard-rules.pro`. Para produção, configure adequadamente.

## 🧪 Testes

### Testes Unitários

```bash
./gradlew test
```

**Cobertura atual:**
- `HomeViewModelTest`: Testa lógica de busca e filtros
- `ReservationRepositoryTest`: Testa operações de reserva

### Testes de UI

```bash
./gradlew connectedAndroidTest
```

### Executar Testes Específicos

```bash
./gradlew test --tests "com.example.app_n2.HomeViewModelTest"
```

## 📊 Métricas e Observabilidade

### LeakCanary

LeakCanary está configurado para builds de debug. Ele detecta automaticamente memory leaks e exibe notificações.

**Como verificar:**
1. Execute o app em modo debug
2. Navegue pelo app
3. LeakCanary detectará leaks automaticamente
4. Notificações aparecerão quando leaks forem encontrados

### Logs

- **OkHttp**: Logging interceptor (apenas debug)
- **WorkManager**: Logs de sincronização
- **Repositories**: Logs de operações de dados

### Métricas Recomendadas (Futuro)

- **Tempo de startup**: Medir cold start
- **Taxa de sucesso de sync**: % de syncs bem-sucedidas
- **Fila pendente**: Número de itens aguardando
- **Uso de bateria**: Por feature
- **Crashlytics**: Para produção

## 🔒 Segurança

### Network Security

- **TLS obrigatório**: Todas as requisições via HTTPS
- **Network Security Config**: Configurado em `network_security_config.xml`
- **Cleartext Traffic**: Desabilitado por padrão

### Armazenamento

- **Room**: Dados locais criptografados (futuro: SQLCipher)
- **SharedPreferences**: (Futuro: EncryptedSharedPreferences para dados sensíveis)
- **Android Keystore**: (Futuro: Para tokens e credenciais)

### Privacidade

- **Consentimento**: (Futuro) UI para consentimento de sincronização
- **Opt-in/Opt-out**: (Futuro) Controles de privacidade

## 🐛 Troubleshooting

### Problemas Comuns

1. **App não sincroniza**
   - Verifique conectividade
   - Verifique logs do WorkManager
   - Force sync manualmente (futuro: botão na UI)

2. **Memory Leaks**
   - LeakCanary detectará automaticamente
   - Verifique referências a Context em ViewModels
   - Use `viewModelScope` para corrotinas

3. **Erros de Build**
   - Limpe o projeto: `./gradlew clean`
   - Invalide caches do Android Studio
   - Verifique versões das dependências

## 📝 Próximos Passos

- [ ] Implementar DatePicker e TimePicker nativos
- [ ] Adicionar paginação com Paging 3
- [ ] Implementar autenticação/autorização
- [ ] Adicionar Crashlytics
- [ ] Implementar métricas de performance
- [ ] Adicionar testes de UI com Espresso
- [ ] Implementar resolução manual de conflitos
- [ ] Adicionar notificações push
- [ ] Implementar busca avançada
- [ ] Adicionar favoritos

## 👥 Contribuindo

1. Crie uma branch para sua feature
2. Faça commit das mudanças
3. Abra um Pull Request
4. Aguarde revisão

## 📄 Licença

Este projeto é parte de um trabalho acadêmico.

## 📞 Contato

Para dúvidas ou sugestões, abra uma issue no repositório.

---

**Desenvolvido com ❤️ usando arquitetura MVVM moderna e melhores práticas do Android**

