# 🩺 Flow Health 3 – Sistema Inteligente para Geração e Personalização de Casos Clínicos  

Uma solução inovadora para transformar o ensino na área da saúde através da **personalização de experiências de aprendizado**, promovendo raciocínio clínico avançado e avaliação mais justa do desempenho dos alunos.  

---

## 👥 Autores
- Nicolas Alexandrino  
- Ítalo Gabriel Oliveira Gomes  
- Guilherme Frazão  
- João William  
- Eduardo Aguiar  
- Carlos Arthur  

---

## 📌 Problema
- A formação em saúde exige **análise crítica e raciocínio clínico avançado**.  
- Os métodos tradicionais utilizam casos clínicos **estáticos**, limitados e pouco interativos.  
- As avaliações são frequentemente **subjetivas**, dificultando acompanhar a evolução real dos alunos.  

---

## 🎯 Objetivo Geral
Desenvolver um sistema para **gerar, personalizar e avaliar casos clínicos simulados**, promovendo aprendizagem ativa e adaptativa.  

### 🔹 Objetivos Específicos
- ✅ Gerar casos clínicos personalizados.  
- ✅ Monitorar desempenho por meio de gráficos.  
- ✅ Adaptar a complexidade ao progresso do aluno.  
- ✅ Avaliar respostas com **feedback imediato**.  
- ✅ Comparar eficácia com métodos tradicionais.  
- ✅ Personalizar conteúdos conforme parâmetros definidos.  

---

## ⚙️ Requisitos Funcionais
- **RF1**: Cadastro de casos clínicos (enunciado, especialidade, complexidade e data).  
- **RF2**: Cadastro e autenticação de professores e alunos.  
- **RF3**: Criação de perguntas associadas a casos clínicos.  
- **RF4**: Cadastro de turmas vinculadas a professores.  
- **RF5**: Alunos podem visualizar casos, responder e enviar respostas.  
- **RF6**: Cada resposta deve estar ligada ao caso e pergunta correspondente.  
- **RF7**: Geração automática de feedback com pontuação e comentários.  
- **RF8**: Alunos acessam relatórios com histórico de desempenho.  
- **RF9**: Registro da data de geração de respostas e relatórios.  
- **RF10**: Professores visualizam relatórios por turma.  

---

## 🛡️ Requisitos Não Funcionais
- Somente usuários autenticados podem acessar suas funções.  
- Feedback e relatórios gerados em até **3 segundos**.  
- Interface **simples e responsiva**, compatível com dispositivos móveis.  
- Armazenamento seguro dos dados.  
- Suporte a escalabilidade (turmas, alunos e professores).  

---

## 📏 Regras de Negócio
- Um professor pode coordenar várias turmas, mas cada turma tem apenas **1 responsável**.  
- Cada caso clínico pode conter **uma ou mais perguntas**.  
- Cada resposta está vinculada a um caso clínico e a uma pergunta.  
- Cada resposta recebe **apenas um feedback** (comentário + sugestão + pontuação).  
- Relatórios são gerados automaticamente a cada nova resposta.  
- Professores só podem acessar relatórios de suas turmas.  
- Alunos só podem visualizar seus próprios relatórios.  
- Reenvio de casos clínicos só pode ocorrer com autorização do professor.  

---

## 🖥️ Telas Implementadas
- Cadastro e autenticação de usuário.  
- CRUD de turmas e casos clínicos.  
- Geração de casos clínicos.  
- Feedback automático básico.  
- Navegação entre módulos.  
- Integração parcial com banco de dados.  

---

## 🗂️ Modelagem do Sistema
- **Modelo Conceitual**: [Visualizar aqui](https://app.brmodeloweb.com/#!/publicview/68353088776102a6f3fd2215)  
- **Modelo Lógico**: [Visualizar aqui](https://dbdesigner.page.link/exMwKiqhhbzLX2uK9)  
- **Modelo Físico**: Implementado no **pgAdmin4** com tabelas SQL.  

---

## 🔧 Tecnologias Utilizadas
- **Frontend**: HTML, CSS, JavaScript  
- **Backend**: JAVA 
- **Banco de Dados**: PostgreSQL (modelado no pgAdmin4)  
- **Ferramentas de Modelagem**: BRModelo Web, DB Designer  
- **Outros**: Docker, GitHub  




