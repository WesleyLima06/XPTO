===== XPTO ======
 

A XPTO é uma empresa fictícia criada para desenvolver um sistema de controle bancário, onde cada cliente possui contas e movimentações financeiras.
Com base nessas movimentações, a XPTO obtém uma comissão, calculada pela quantidade de operações realizadas por cada cliente.

O projeto foi desenvolvido em Java utilizando Oracle Database, seguindo boas práticas de separação em camadas (DAO, Model, Util e Main).

1 - Criação do banco de dados com quatro tabelas, Conta, Movimentacao, Cliente e Endereco todas com o sistema de CRUD e foi feito com o Oracle e DBeaver para fazer as codificações. 


2 - E na parte da estrutura em JAVA, foi criado quatro package,


-> dao : Para fazer as movimentações no banco de dados com o CRUD e as List e ArrayList.


   |_ ClienteDAO.java

   
   |_ EnderecoDAO.java

   
   |_ ContaDAO.java

   
   |_ MovimentacaoDAO.java

   

   
-> model : Para fazer a estrutura com os Getters e Setters e toString.


   |_ Cliente.java

   
   |_ Endereco.java

   
   |_ Conta.java

   
   |_ Movimentacao.java

   
 
-> util : Para fazer a conexão com o banco de dados


   |_ Conexao.java

   
-> src : Para colocar o Main (A class principal do programa que vai executar todas as estrutura descritas anteriores.


   |_ Main.java
   
 
A parte de exclusão do cliente foi criado de forma logica para excluir, se tiver alguma movimentação ele apenas fica inativo,
senão ele realmente é excluido permanentimente.


 
Foi criada uma trigger que atualiza automaticamente o saldo da conta sempre que ocorre uma movimentação (crédito ou débito).*


Implementada uma procedure que calcula a receita da XPTO, com regras baseadas na quantidade de movimentações feitas pelos clientes.*

 
Os Getters e Setters é basicamente ele receber e retorna as informações recebida.


ArrayList ele faz uma pesquisa no banco.


List faz lista dos resultados coletados do ArrayList


-> Modo de execução programa <-


1 - Criar as tabelas, trigger e procedure no Oracle (tem o scripts sql na pasta database)


2 - Configurar a conexão em Conexao.java (de acordo com as suas informações corretas do banco, o meu foi feito apenas localhost)


3 - Adicionar o driver JDBC ao projeto


4 - Rodar Main.java


5 - Usar o menu do console para operar o sistema



  
