# 🚗 Sistema de Locadora de Carros

💡 Este não é um projeto de produção, e sim um ambiente de estudo para:
>
> - Aprender e aplicar **testes automatizados** em aplicações Spring Boot  
> - Entender a diferença entre **testes de unidade** e **testes de integração**  
> - Medir a **cobertura de código** com o **JaCoCo**  
> - Praticar **boas práticas de testes**: isolamento, mock, assertivas e naming conventions

---
---

## 🧰 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.6**
  - spring-boot-starter-web
  - spring-boot-starter-data-jpa
  - spring-boot-starter-test
- **Banco de dados H2 (em memória)**
- **Maven**
- **JaCoCo** (para relatório de cobertura de testes)

## 🚀 Como Executar o Projeto

### Pré-requisitos

- **Java 21**
- **Maven 3.9+**

### Passos

1. Clone o repositório:
```
   git clone https://github.com/seu-usuario/locadora.git
   cd locadora
```
2. Rode o projeto
3. Acesse a aplicação em http://localhost:8080
4. Para verificar o relatório gerado do Jacoco
```
    Acesse o arquivo target/site/jacoco/index.html, abra esse arquivo no navegador para visualizar a cobertura de código detalhada.
```

