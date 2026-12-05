
##  Mini Desafio em Java: A Taverna e o Quadro de Missões

Crie um pacote novo e construa esse sistema do absoluto zero, aplicando Encapsulamento, Composição, ArrayList e Enums (um recurso muito usado em Java para estados e categorias).

---

### 1. Enum `RankMissao`:

Crie um `enum` para representar a dificuldade das missões disponíveis na taverna:
-   `FACIL`
-   `MEDIO`
-   `DIFICIL`
---

### 2. Classe `Missao`:

Crie uma classe `Missao` com os atributos privados:
-   `titulo` (`String`)
-   `rank` (`RankMissao`)
-   `recompensaOuro` (`int`)
-   `concluida` (`boolean`) — começa sempre como `false`

O que a classe deve ter:
-   Construtor que recebe `titulo`, `rank` e `recompensaOuro`.
-   Getters necessários.
-   Método `concluir()` (`void`): marca `concluida = true`.
---

### 3. Classe `Aventureiro`:
Crie uma classe `Aventureiro` com os atributos privados:
-   `nome` (`String`)
-   `nivel` (`int`) — começa no nível `1`
-   `ouro` (`int`) — começa com `0`
-   `missoesConcluidas` (`ArrayList<Missao>`) — começa como uma lista vazia (`new ArrayList<>()`)

O que a classe deve ter:
-   Construtor que recebe apenas `nome`.

-   Método `aceitarEExecutar(Missao missao)` (`void`) com as seguintes regras:
    1.  Se a missão **já estiver concluída**, avise no console que ela não está mais disponível e encerre (`return`).
    2.  Verifique se o aventureiro tem **nível suficiente** para o rank da missão:
        -   `FACIL`: exige nível `1` ou maior.
        -   `MEDIO`: exige nível `3` ou maior.
        -   `DIFICIL`: exige nível `5` ou maior.
        -   _Se não tiver nível suficiente:_ imprima uma mensagem avisando que o rank é alto demais para o nível atual dele e encerre (`return`).
    3.  **Se passar nas validações:**
        -   Chama `missao.concluir()`.
        -   Adiciona a `recompensaOuro` ao `ouro` do aventureiro.
        -   Adiciona a missão na lista `missoesConcluidas`.
        -   Sobe o `nivel` do aventureiro em `+1` a cada missão concluída.
        -   Imprime no console o sucesso da missão, o ouro ganho e o novo nível.
-   Método `exibirResumo()` (`void`):
    -   Imprime o nome, nível atual, total de ouro acumulado e o título de todas as missões que estão dentro de `missoesConcluidas`.
---

### 4. Teste no `Main.java`:
No `main`, faça o fluxo completo para validar todas as regras:

1.  Crie um `Aventureiro` (começa no nível 1).
2.  Crie 4 missões variadas (ex: duas `FACIL`, uma `MEDIO` e uma `DIFICIL`).
3.  Tente fazer o aventureiro pegar a missão `DIFICIL` logo de cara (deve ser bloqueado pelo nível!).
4.  Faça ele completar as duas missões `FACIL` (ele vai subir para o nível 3!).
5.  Tente fazer ele repetir uma das missões `FACIL` já concluídas (deve ser bloqueado!).
6.  Agora no nível 3, faça ele completar a missão `MEDIO` e depois chame `exibirResumo()`.

