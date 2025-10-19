# Gestão na Palma da Mão 🖐️

Aplicativo Android para gestão de vendas e estoque de pequenos comércios. Desenvolvido como projeto de extensão para o curso de Análise e Desenvolvimento de Sistemas.

## 📝 Sobre o Projeto

Gestão na Palma da Mão é um projeto acadêmico desenvolvido para a disciplina de Programação Para Dispositivos Móveis em Android. O objetivo principal é aplicar os conhecimentos de desenvolvimento nativo para criar uma solução prática e de impacto social, ajudando microempreendedores (MEIs) e pequenos comerciantes a digitalizarem a gestão de seus negócios.

Muitos comerciantes locais ainda dependem de cadernos para controlar vendas e estoque, um método suscetível a erros e que dificulta a análise de desempenho. Este aplicativo oferece uma alternativa simples, gratuita e offline para automatizar esses processos, otimizando o tempo do comerciante e fornecendo dados claros para a tomada de decisões.

## ✨ Funcionalidades Principais

- **📦 Cadastro de Produtos**: Adicione e gerencie seus produtos, definindo nome, preço e quantidade inicial em estoque.
- **🛒 Registro de Vendas**: Uma interface rápida e intuitiva para registrar vendas, selecionando produtos e quantidades.
- **🔄 Controle de Estoque Automático**: Ao finalizar uma venda, o estoque dos produtos vendidos é atualizado automaticamente.

## 🛠️ Tecnologias Utilizadas

Este projeto foi construído utilizando as tecnologias e práticas mais modernas do ecossistema Android:

- **Linguagem**: Kotlin
- **Arquitetura**: MVVM (Model-View-ViewModel)
- **Banco de Dados Local**: SQlite.
- **Componentes de UI**: Material Design e Layouts em XML.
- **Navegação**: Android Jetpack Navigation Component para gerenciar o fluxo entre as telas.
- **Programação Assíncrona**: Coroutines e LiveData para uma UI reativa e sem travamentos.

## 🏗️ Estrutura do Projeto

O código está organizado seguindo os princípios de Clean Architecture para garantir separação de responsabilidades, escalabilidade e manutenibilidade.

├── data
│ ├── dao  (Data Access Objects) Interfaces para acesso ao banco de dados.
│ ├── database  Configuração do banco de dados Room.
│ └── model  Classes de dados (Entities).
└── ui
├── adapter  Adapters para os RecyclerViews.
├── dashboard  Fragment e ViewModel da tela de Dashboard.
├── product  Fragment e ViewModel da tela de Produtos.
└── sale  Fragment e ViewModel da tela de Vendas.

## 👨‍💻 Autor

Desenvolvido por **Gabriel Alves Pereira**.