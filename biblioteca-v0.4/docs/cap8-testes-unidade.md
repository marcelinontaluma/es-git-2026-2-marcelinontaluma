# Capitulo 8 - Testes de unidade

## Cobertura antes

![Cobertura antes](cobertura-1.png)

## Cobertura depois

![Cobertura depois](cobertura-2.png)

## Passo 3 do Exercicio 5

Ao comentar os assertEquals do teste do limite de emprestimos, a cobertura de Biblioteca nao mudou. A cobertura mostra o que foi executado pelos testes, nao o que foi verificado por eles.

## Extens?o

- Teste getLivrosDevolveListaNaoAlteravel: verifica que a lista devolvida por getLivros() n?o pode ser alterada.
- Teste contarEmprestimosIgnoraEmprestimoDeOutroUsuario: cobre o ramo falso do if em contarEmprestimos, com um segundo usurio com emprstimo.
- Teste uscarEmprestimoNaoEncontraOutroLivro: cobre o retorno 
ull em uscarEmprestimo.
- Teste existeUsuarioEGetUsuarios: cobre existeUsuario e getUsuarios.

### Resultado final

- 26 testes passando
- Classe Biblioteca: 100% de instru?es, 100% de ramos e 100% de linhas
