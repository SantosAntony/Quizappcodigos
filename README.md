# Quizappcodigos

1. Modelos de Dados (A Informação)
•
Question.java:
◦
Geral: É a menor unidade. Define o que é uma "Pergunta".
◦
Código: Tem três variáveis: o texto da pergunta, uma lista de strings para as 4 opções e um número (int) que diz qual é a certa (0, 1, 2 ou 3).
•
Quiz.java:
◦
Geral: É um pacote de perguntas.
◦
Código: Guarda o título do Quiz e uma List<Question>. Quando você cria um quiz de "Matemática", essa classe agrupa todas as questões de matemática nele.
2. O Banco de Dados (Onde tudo fica guardado)
•
QuizCerebro.java:
◦
Geral: É a memória do app. Sem ela, as telas não conseguiriam "conversar".
◦
Código: Usa o padrão Singleton (getInstance). Isso garante que, se você adicionar um quiz na tela de criação, a tela de jogo consiga enxergar esse mesmo quiz.
◦
Funções: Tem o addQuiz (salvar), updateQuiz (editar) e deleteQuiz (apagar). Também tem um addSampleQuiz que cria perguntas iniciais para o app não começar vazio.
3. O Visual das Listas (O "Desenhista")
•
QuizArte.java (Adapter):
◦
Geral: O Android não sabe mostrar uma lista de objetos Quiz sozinho. Esta classe pega os dados e os "desenha" no layout item_quiz.xml.
◦
Código: No onBindViewHolder, ele decide: "Se for modo gerenciamento, mostre os botões de lixeira e lápis. Se for modo jogo, esconda-os". Ele também avisa ao app quando você clica em um item.
4. As Telas (Onde o usuário interage)
•
MenuActivity.java:
◦
Geral: O menu principal.
◦
Código: Usa Intent para abrir as outras telas. É o código mais simples: "Se clicar no botão A, vá para a tela B".
•
EditarQuizActivity.java:
◦
Geral: A tela de gerenciamento.
◦
Código: Configura um RecyclerView (lista rolável). Quando você clica na lixeira, ele chama o QuizCerebro.deleteQuiz() e manda a lista se atualizar na hora.
•
CriarQuizActivity.java:
◦
Geral: Um formulário de cadastro.
◦
Código: Captura o que você digita nos EditText. Ele guarda as perguntas numa lista temporária (tempQuestions) e só envia para o QuizCerebro quando você clica em "Finalizar". Se você veio da tela de edição, ele carrega os dados antigos nos campos para você mudar.
•
QuizListaActivity.java:
◦
Geral: Lista de seleção para o jogador.
◦
Código: Mostra os quizes disponíveis. Ao clicar em um, ele passa o "índice" (a posição) desse quiz para a tela de jogo.
•
JogoQuizActivity.java:
◦
Geral: A lógica do jogo em si.
◦
Código:
a.
Embaralha: Usa Collections.shuffle para as perguntas virem em ordem aleatória.
b.
Mostra: Coloca o texto da pergunta e das opções nos botões.
c.
Checa: Quando você clica em próxima, ele vê se o RadioButton marcado é o mesmo que o correctOptionIndex.
d.
Finaliza: Usa um AlertDialog (caixa de mensagem) para mostrar sua pontuação final.
Termos técnicos que você verá no código:
•
Intent: O "veículo" que leva o usuário de uma tela para outra.
•
findViewById: O comando que liga o componente visual (XML) ao código Java.
•
setOnClickListener: O "ouvido" do botão, que fica esperando o clique.
•
RecyclerView: O componente moderno do Android para mostrar listas que podem ter milhares de itens sem travar.
