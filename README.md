# Exercícios de Programação Orientada a Objetos em Java

## Sobre o projeto
Este projeto reúne exercícios desenvolvidos em Java com foco nos principais conceitos de Programação Orientada a Objetos (POO), incluindo:
- Herança
- Polimorfismo
- Sobrescrita de métodos
- Sobrecarga de métodos
- Sobrecarga de construtores
- Encapsulamento
- Interfaces

Os exercícios simulam situações práticas para demonstrar como esses conceitos funcionam na linguagem Java.

---

# Exercício 1 — Sobrescrita de métodos em veículos

## Descrição
Foi criada uma classe base chamada `Veiculo` contendo o método `mover()`.

As subclasses:
- `Carro`
- `Bicicleta`

sobrescrevem esse método com comportamentos específicos:
- Carro → “O carro está dirigindo”
- Bicicleta → “A bicicleta está pedalando”

## Conceitos aplicados
- Herança
- Sobrescrita de métodos
- Polimorfismo

---

# Exercício 2 — Sobrecarga de métodos

## Descrição
Foi criada a classe `Calculadora` contendo três versões do método `somar()`:
- soma de dois inteiros
- soma de três inteiros
- soma de dois valores double

O sistema testa diferentes combinações de parâmetros utilizando o mesmo nome de método.

## Conceitos aplicados
- Sobrecarga de métodos
- Polimorfismo em tempo de compilação

---

# Exercício 3 — Sobrecarga de construtores

## Descrição
Foi criada a classe `Produto` com três construtores:
- apenas nome
- nome e preço
- nome, preço e quantidade em estoque

Os objetos são instanciados utilizando diferentes conjuntos de informações.

## Conceitos aplicados
- Sobrecarga de construtores
- Flexibilidade na criação de objetos

---

# Exercício 4 — Sobrescrita em sistema de pagamentos

## Descrição
Foi criada a classe base `Pagamento` contendo o método:
- `processarPagamento()`

As subclasses:
- `PagamentoCartao`
- `PagamentoBoleto`

sobrescrevem o método com comportamentos específicos:
- Cartão → processamento via cartão de crédito
- Boleto → processamento via boleto bancário

## Conceitos aplicados
- Polimorfismo
- Herança
- Sobrescrita de métodos

---

# Exercício 5 — Sobrecarga em conversão

## Descrição
Foi criada a classe `Conversor` contendo versões sobrecarregadas do método `converter()` para:
- converter Celsius para Fahrenheit
- converter quilômetros para milhas
- converter texto para letras maiúsculas

## Conceitos aplicados
- Sobrecarga de métodos
- Reutilização de métodos
- Manipulação de diferentes tipos de dados

---

# Tecnologias utilizadas
- Java
- Eclipse IDE
---

# Autor
Desenvolvido para estudos e prática de Java e Programação Orientada a Objetos.
