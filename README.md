# API Restfull Lista de Tarefas

## Rotas

### GET http://localhost:8080/tarefas

Listar todas as tarefas

### GET http://localhost:8080/tarefas/{id}

Buscar tarefas pelo ID

### POST http://localhost:8080/tarefas

Cadastrar tarefa

#### Body

- **nome** `string`: Nome da tarefa.
- **responsavel** `string`: Nome do responsável pela tarefa.
- **dataEntrega** `string`: Data no formato ISO correspondente à data de entrega da tarefa.

### PUT http://localhost:8080/tarefas/{id}

Atualizar uma tarefa. Todos os campos são opcionais. Só serão atualizados os campos que forem informados.

#### Body

- **nome** `string`: Nome da tarefa.
- **responsavel** `string`: Nome do responsável pela tarefa.
- **dataEntrega** `string`: Data no formato ISO correspondente à data de entrega da tarefa.

### DELETE http://localhost:8080/tarefas/{id}

Remove uma tarefa