# Desafios Java JPA – Do Iniciante ao Nível Intermediario

Este repositório contém uma **trilha completa de aprendizado em Java JPA**, desenvolvida passo a passo através de **desafios por nível**, evoluindo desde os fundamentos até **boas práticas usadas no mercado**.

O objetivo é **aprender JPA de verdade**, entendendo **o porquê das coisas**, e não apenas copiar código.

---

## O que você vai encontrar aqui

	- JPA puro (sem Spring Boot)
	- EntityManager na prática
	- DAO, Service e separação de responsabilidades
	- JPQL, DTOs, Paginação
	- Relacionamentos JPA
	- Transações e rollback
	- Boas práticas de mercado
	- Código organizado por nível de dificuldade

---

## Nível 1 — Fundamentos do JPA

 **Objetivo:**  
Aprender a mapear entidades e persistir dados no banco.

### Conteúdos praticados:
- `@Entity`
- `@Id` / `@GeneratedValue`
- `EntityManager`
- `persist`
- Transações básicas
- DAO simples
- Estados da entidade (`transient`, `managed`, `detached`)
- `find` vs `merge`
- Atualização sem `merge`
- Remoção correta de entidades
- Erros comuns de iniciante

 Pacote: `desafio.nivel01`

---


## Nível 2 — JPQL e Mapeamento Avançado

 **Objetivo:**  
Escrever consultas JPQL corretas e melhorar o modelo.

### Conteúdos praticados:
- JPQL (`select u from Usuario u`)
- Parâmetros nomeados
- `getSingleResult` vs `getResultList`
- `@Column` (nullable, length, unique)
- `@Transient`
- Dados derivados (ex: domínio do email)

 Pacote: `desafio.nivel03`

---

## Nível 3 — Relacionamentos JPA

 **Objetivo:**  
Dominar relacionamentos entre entidades.

### Conteúdos praticados:
- `@OneToMany`
- `@ManyToOne`
- `mappedBy`
- Dono do relacionamento
- `CascadeType`
- `LAZY` vs `EAGER`
- Erros clássicos de relacionamento bidirecional

 Pacote: `desafio.nivel04 / nivel03 (relacionamentos)`

---

## Nível 4 — Transações e Boas Práticas

 **Objetivo:**  
Aplicar o padrão usado em projetos profissionais.

### Conteúdos praticados:
- `EntityManager` com escopo correto
- `try / catch / finally`
- `rollback`
- Separação: DAO fino / Service forte
- `JPAUtil`
- Prevenção de vazamento de recursos
- `LazyInitializationException`

 Pacote: `desafio.nivel05`

---

## Nível 5 — JPA Nível Mercado

 **Objetivo:**  
Escrever código performático e pronto para produção.

### Conteúdos praticados:
- Paginação (`setFirstResult`, `setMaxResults`)
- Ordenação (`ORDER BY`)
- DTO (projeções JPQL)
- `JOIN FETCH` e problema N+1
- `equals` e `hashCode` corretos em entidades
- Boas práticas finais de JPA

 Pacote: `desafio.nivel06 / nivel05`

---

## Tecnologias Utilizadas

- Java 17+
- JPA (Hibernate)
- JPQL
- Maven
- Banco relacional (H2 / MySQL / PostgreSQL)
- IDE: IntelliJ IDEA / Eclipse

---

## Diferenciais deste repositório

 JPA **sem Spring Boot** (para entender a base)  
 Evolução gradual e realista  
 Erros comuns explicados e corrigidos  
 Código organizado por nível  
 Foco em aprendizado para **mercado de trabalho**

---

## Observação Importante

Este projeto tem **finalidade educacional**, mas segue **padrões reais de mercado**, sendo uma excelente base para:
- Migrar para **Spring Data JPA**
- Projetos profissionais
- Entrevistas técnicas

---
