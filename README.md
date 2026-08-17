# Space Lab Patterns

Projeto em Java para o desafio técnico LabTIME, com execução interativa no terminal e implementação de três tickets usando Design Patterns.

## Visão geral

O projeto foi dividido em três partes independentes dentro da mesma aplicação:

- `Ticket 1`: contingência do núcleo da nave com `Observer`
- `Ticket 2`: troca dinâmica de função da tripulação com `Strategy`
- `Ticket 3`: armamento modular com `Strategy` para arma base e `Decorator` para modificadores

O objetivo foi manter cada requisito isolado, testável pelo terminal e modelado com baixo acoplamento.

## Ticket 1 - Observer

### Problema resolvido

Quando o núcleo entra em estado crítico de energia, outros sistemas da nave precisam reagir automaticamente:

- escudos mudam o foco de defesa
- luzes são apagadas
- painéis exibem alerta

Ao mesmo tempo, o núcleo não pode depender diretamente dessas classes concretas.

### Por que Observer

O problema é de notificação 1:N. O `EnergyCore` detecta a mudança de estado e publica esse evento. Os demais sistemas apenas observam e decidem como reagir.

Isso permite:

- desacoplar o núcleo dos sistemas reativos
- adicionar novos observadores sem alterar o núcleo
- manter cada reação encapsulada em sua própria classe

### Papéis no padrão

- `EnergyCore`: Subject
- `CoreObserver`: Observer
- `ShieldSystem`: Concrete Observer
- `LightSystem`: Concrete Observer
- `NavigationPanel`: Concrete Observer

### Escolha de modelagem

O `EnergyCore` conhece apenas a abstração `CoreObserver`. Ele controla o nível de energia, identifica a transição entre estado normal e crítico e notifica os observadores somente quando essa transição acontece.

## Ticket 2 - Strategy

### Problema resolvido

Um mesmo NPC precisa mudar de função em tempo de execução, por exemplo:

- `Operador de Canhoes`
- `Mecanico`

Essa troca não deve recriar o objeto do tripulante e a classe principal não deve depender de `if/else` ou `switch` para definir o comportamento da função.

### Por que Strategy

O comportamento variável é a função do tripulante, não a identidade do tripulante.

`Strategy` resolve isso ao separar cada papel em uma implementação própria e permitir que o contexto troque a estratégia ativa em runtime.

Isso permite:

- reutilizar o mesmo `CrewMember`
- trocar comportamento por composição
- adicionar novas funções sem modificar a lógica central do tripulante

### Papéis no padrão

- `CrewMember`: Context
- `CrewRole`: Strategy
- `CannonOperatorRole`: Concrete Strategy
- `MechanicRole`: Concrete Strategy

### Escolha de modelagem

O `CrewMember` mantém nome e função atual. Quando o usuário troca o papel pelo terminal, o objeto continua o mesmo; apenas a estratégia é substituída. A execução da tarefa é delegada para a `CrewRole` ativa.

## Ticket 3 - Strategy + Decorator

### Problema resolvido

A nave precisa:

- trocar a arma base dinamicamente, como `Laser` ou `Misseis`
- adicionar modificadores em runtime, como `Fogo` e `Perfuracao`

Sem isso, a modelagem tenderia a criar subclasses demais, como:

- `LaserComFogo`
- `LaserComPerfuracao`
- `LaserComFogoEPerfuracao`

### Por que Strategy para arma base

A nave deve depender de uma abstração comum de armamento e simplesmente disparar a arma atual. A decisão entre `LaserWeapon` e `MissileWeapon` é uma variação de comportamento intercambiável.

### Por que Decorator para modificadores

Os efeitos extras precisam ser combináveis em qualquer ordem e quantidade razoável. `Decorator` permite empilhar responsabilidades sobre a arma atual sem explodir o número de subclasses.

### Papéis no padrão

- `ShipArmament`: Context do armamento atual
- `Weapon`: Strategy base comum
- `LaserWeapon`: Concrete Strategy
- `MissileWeapon`: Concrete Strategy
- `WeaponModifier`: Decorator base
- `FireDamageModifier`: Concrete Decorator
- `PiercingModifier`: Concrete Decorator

### Escolha de modelagem

`ShipArmament` mantém a arma equipada. Trocar a arma base substitui a strategy atual. Adicionar `Fogo` ou `Perfuracao` envolve a arma corrente com decorators, preservando o disparo anterior e acrescentando comportamento.

## Estrutura

```text
src/main/java/labtime/spaceship/
├── Main.java
├── core/
│   ├── CoreObserver.java
│   ├── EnergyCore.java
│   ├── LightSystem.java
│   ├── NavigationPanel.java
│   └── ShieldSystem.java
├── crew/
│   ├── CannonOperatorRole.java
│   ├── CrewMember.java
│   ├── CrewRole.java
│   └── MechanicRole.java
└── weapon/
    ├── FireDamageModifier.java
    ├── LaserWeapon.java
    ├── MissileWeapon.java
    ├── PiercingModifier.java
    ├── ShipArmament.java
    ├── Weapon.java
    └── WeaponModifier.java
```

## Instrucoes de execucao

### 1. Clonar o repositorio

```bash
git clone <URL_DO_REPOSITORIO>
cd space-lab-patterns
```

### 2. Verificar o ambiente

O projeto requer JDK 17 ou superior. Verifique se `java` e `javac` estao disponiveis:

```bash
java -version
javac -version
```

### 3. Compilar e executar

#### Opcao 1: script local

Compila e executa usando apenas `javac` e `java`.

```bash
bash run.sh
```

#### Opcao 2: Maven

Se o ambiente tiver Maven instalado:

```bash
mvn compile
mvn exec:java -Dexec.mainClass=labtime.spaceship.Main
```

## Testes automatizados

Se o ambiente tiver Maven:

```bash
mvn test
```

Os testes atuais cobrem:

- regras de transição do `EnergyCore`
- troca de função do `CrewMember`
- troca de arma base e composição de decorators em `ShipArmament`

## Requisito de ambiente

Para rodar o projeto, o ambiente precisa ter um JDK 17 ou superior com `java` e `javac` disponíveis.

## Menus do console

### Menu principal

- `1`: abrir Ticket 1
- `2`: abrir Ticket 2
- `3`: abrir Ticket 3
- `4`: encerrar a aplicação

### Ticket 1 - Núcleo

- `1`: ver status do núcleo
- `2`: reduzir energia
- `3`: recarregar energia
- `4`: mostrar menu novamente
- `5`: voltar ao menu principal

### Ticket 2 - Tripulação

- `1`: ver status do tripulante
- `2`: definir função como `Operador de Canhoes`
- `3`: definir função como `Mecanico`
- `4`: executar tarefa atual
- `5`: mostrar menu novamente
- `6`: voltar ao menu principal

### Ticket 3 - Armamento

- `1`: ver status do armamento
- `2`: equipar `Laser`
- `3`: equipar `Misseis`
- `4`: adicionar `Fogo`
- `5`: adicionar `Perfuracao`
- `6`: disparar arma atual
- `7`: mostrar menu novamente
- `8`: voltar ao menu principal
