# Event Manager - Sistema de Gestão de Eventos e Bilheteria

Este é um mini-sistema de gerenciamento de vendas de ingressos para um centro de convenções, desenvolvido como um projeto prático e autoral em Java. O objetivo principal foi consolidar conceitos fundamentais da Orientação a Objetos, gerenciamento de listas dinâmicas e o uso estruturado de enumerações.

##  Conceitos Técnicos Aplicados

* **Composição de Objetos:** A entidade principal (`Event`) gerencia e se associa a instâncias de `Speaker` (Palestrante) e a uma lista dinâmica de `EventTicket` (Ingressos).
* **Enumerações Robustas (Enums):** Implementação do `EventStatus` utilizando atributos de código (`int`), construtores privados e encapsulamento de estado.
* **Manipulação de Coleções:** Uso do laço *for-each* e de listas (`List<EventTicket>`) para processamento e cálculo dinâmico da receita financeira total do evento.
* **Tratamento e Formatação de Dados:** Uso de `LocalDate` associado ao `DateTimeFormatter` para entrada e saída de dados temporais e uso do `StringBuilder` para otimização da geração do relatório final (cupom fiscal).

## Tecnologias Utilizadas

* **Linguagem:** Java (versão 17 ou superior)
* **IDE:** IntelliJ IDEA

## Saída no Console

```text
EVENT SUMMARY:
Event Title: Java Advanced Bootcamp
Event Date: 25/10/2026
Status: CONFIRMED
Speaker: Nelio Alves (15/06/1985) - nelio@gmail.com
Tickets Sold:
VIP, $150.00, Quantity: 10, Subtotal: $1500.00
Regular, $70.00, Quantity: 50, Subtotal: $3500.00
Total Revenue: $5000.00
